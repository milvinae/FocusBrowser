package com.nosocial;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import android.content.SharedPreferences;
import android.webkit.JavascriptInterface;

import java.net.URI;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * NoSocial - A simple browser that blocks distracting websites
 *
 * Blocks 60+ social media and distraction domains.
 * Modify the BLOCKED_DOMAINS array to customize.
 */
public class MainActivity extends Activity {

    private WebView webView;
    private EditText urlBar;
    private ProgressBar progressBar;
    private ImageButton backButton;
    private ImageButton forwardButton;
    private ImageButton refreshButton;
    private SharedPreferences prefs;
    private final Set<String> phishingWhitelist = new HashSet<>();
    private String pendingPhishingUrl = null;

    private static final String PREF_SEARCH_ENGINE = "search_engine";

    // {Name, Search URL, Homepage URL}
    private static final String[][] SEARCH_ENGINES = {
        {"DuckDuckGo", "https://duckduckgo.com/?q=", "https://duckduckgo.com"},
        {"Google", "https://www.google.com/search?q=", "https://www.google.com"},
        {"Bing", "https://www.bing.com/search?q=", "https://www.bing.com"},
        {"Brave", "https://search.brave.com/search?q=", "https://search.brave.com"},
        {"Startpage", "https://www.startpage.com/do/search?q=", "https://www.startpage.com"},
    };

    // ============================================
    // BLOCKED SITES - Edit this array to customize
    // ============================================
    // Comment out (add //) any sites you want to allow
    private static final String[] BLOCKED_DOMAINS = {
        // Reddit
        "reddit.com",
        "www.reddit.com",
        "old.reddit.com",
        "new.reddit.com",

        // LinkedIn
        "linkedin.com",
        "www.linkedin.com",

        // Facebook / Meta
        "facebook.com",
        "www.facebook.com",
        "m.facebook.com",
        "fb.com",
        "fb.me",
        "messenger.com",

        // Instagram
        "instagram.com",
        "www.instagram.com",

        // Twitter / X
        "twitter.com",
        "www.twitter.com",
        "mobile.twitter.com",
        "x.com",
        "www.x.com",

        // TikTok
        "tiktok.com",
        "www.tiktok.com",
        "m.tiktok.com",

        // Snapchat
        "snapchat.com",
        "www.snapchat.com",

        // YouTube (comment out if you need it for work/learning)
        "youtube.com",
        "www.youtube.com",
        "m.youtube.com",
        "youtu.be",

        // Pinterest
        "pinterest.com",
        "www.pinterest.com",
        "pin.it",

        // Tumblr
        "tumblr.com",
        "www.tumblr.com",

        // Discord
        "discord.com",
        "discord.gg",
        "discordapp.com",

        // Twitch
        "twitch.tv",
        "www.twitch.tv",
        "m.twitch.tv",

        // NOTE: WhatsApp Web and Telegram Web are NOT blocked
        // so you can use them in the browser if needed.
        // The apps work normally regardless.

        // Mastodon (common instances - add your instance if needed)
        "mastodon.social",
        "mastodon.online",

        // Threads
        "threads.net",
        "www.threads.net",

        // BeReal
        "bereal.com",
        "bere.al",

        // Bluesky
        "bsky.app",

        // Quora
        "quora.com",
        "www.quora.com",

        // Medium (if you find it distracting)
        "medium.com",

        // 9GAG
        "9gag.com",
        "www.9gag.com",

        // Imgur (if used for procrastination)
        "imgur.com",
        "i.imgur.com"
    };

    // ============================================
    // SENSITIVE SITES - Warn but don't fully block
    // ============================================
    private static final String[] SENSITIVE_DOMAINS = {
        // Global banks
        "hsbc.com", "barclays.co.uk", "natwest.com", "lloydsbank.com",
        "santander.co.uk", "nationwide.co.uk", "chase.com", "bankofamerica.com",
        "wellsfargo.com", "citibank.com", "capitalone.com", "commbank.com.au",
        "anz.com.au", "westpac.com.au", "td.com", "rbc.com", "scotiabank.com",
        "db.com", "ing.com", "bnpparibas.com",

        // Payments
        "paypal.com", "venmo.com", "zelle.com", "wise.com", "revolut.com",
        "monzo.com", "starlingbank.com", "stripe.com", "klarna.com",
        "afterpay.com", "clearpay.co.uk",

        // Crypto
        "coinbase.com", "binance.com", "kraken.com", "crypto.com",
        "gemini.com", "blockchain.com"
    };

    // ============================================
    // PHISHING DETECTION
    // ============================================
    private static final Map<String, String[]> KNOWN_BRANDS = new HashMap<>();
    static {
        // Only brands NOT already covered by BLOCKED_DOMAINS or SENSITIVE_DOMAINS
        KNOWN_BRANDS.put("google", new String[]{"google.com", "google.co.uk", "google.ca", "google.com.au", "google.de", "google.fr", "google.co.jp", "google.co.in", "google.com.br", "google.es", "google.it", "google.nl", "google.pl", "google.co.nz", "google.co.za"});
        KNOWN_BRANDS.put("apple", new String[]{"apple.com"});
        KNOWN_BRANDS.put("microsoft", new String[]{"microsoft.com", "microsoft.co.uk"});
        KNOWN_BRANDS.put("amazon", new String[]{"amazon.com", "amazon.co.uk", "amazon.ca", "amazon.com.au", "amazon.de", "amazon.fr", "amazon.es", "amazon.it", "amazon.nl", "amazon.co.jp", "amazon.in", "amazon.com.br", "amazon.sg", "amazon.com.mx", "amazon.pl", "amazon.se"});
        KNOWN_BRANDS.put("netflix", new String[]{"netflix.com"});
        KNOWN_BRANDS.put("dropbox", new String[]{"dropbox.com"});
        KNOWN_BRANDS.put("adobe", new String[]{"adobe.com"});
    }

    private static final String[] PHISHY_TLDS = {
        ".tk", ".ml", ".ga", ".cf", ".gq", ".top", ".xyz",
        ".click", ".link", ".buzz", ".rest"
    };

    private static final Pattern IP_HOST_PATTERN = Pattern.compile(
        "^\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}$"
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        prefs = getSharedPreferences("nosocial", MODE_PRIVATE);

        initializeViews();
        setupWebView();
        setupUrlBar();
        setupNavigationButtons();

        // Load homepage
        loadHomePage();
    }

    private void initializeViews() {
        webView = findViewById(R.id.webView);
        urlBar = findViewById(R.id.urlBar);
        progressBar = findViewById(R.id.progressBar);
        backButton = findViewById(R.id.backButton);
        forwardButton = findViewById(R.id.forwardButton);
        refreshButton = findViewById(R.id.refreshButton);
    }

    @SuppressWarnings("AddJavascriptInterface")
    private void setupWebView() {
        // Enable JavaScript
        webView.getSettings().setJavaScriptEnabled(true);

        // Register JS interface for homepage search engine picker
        // Validates inputs against known engines to prevent abuse from arbitrary pages
        webView.addJavascriptInterface(new Object() {
            @JavascriptInterface
            public void selectEngine(String name, String homeUrl) {
                for (String[] engine : SEARCH_ENGINES) {
                    if (engine[0].equals(name) && engine[2].equals(homeUrl)) {
                        prefs.edit().putString(PREF_SEARCH_ENGINE, name).apply();
                        webView.post(() -> loadHomePage());
                        return;
                    }
                }
            }

            @JavascriptInterface
            public void allowPhishingSite() {
                if (pendingPhishingUrl == null) return;
                final String url = pendingPhishingUrl;
                try {
                    String host = new URI(url).getHost();
                    if (host != null) {
                        phishingWhitelist.add(host.toLowerCase());
                    }
                } catch (Exception e) {
                    // ignore parse errors
                }
                pendingPhishingUrl = null;
                webView.post(() -> webView.loadUrl(url));
            }
        }, "NoSocial");

        // Enable zoom controls
        webView.getSettings().setBuiltInZoomControls(true);
        webView.getSettings().setDisplayZoomControls(false);

        // Support multiple windows
        webView.getSettings().setSupportMultipleWindows(false);

        // Enable DOM storage
        webView.getSettings().setDomStorageEnabled(true);

        // Disable autofill and form data saving
        webView.getSettings().setSaveFormData(false);
        webView.getSettings().setSavePassword(false);

        // Set WebViewClient to intercept URLs
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                String url = request.getUrl().toString();
                if (isBlocked(url)) {
                    loadBlockedPage(url);
                    return true;
                }
                if (isSensitiveSite(url)) {
                    loadSensitiveSitePage(url);
                    return true;
                }
                String phishReason = isPhishingSite(url);
                if (phishReason != null) {
                    loadPhishingWarningPage(url, phishReason);
                    return true;
                }
                return false;
            }

            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                if (isBlocked(url)) {
                    view.stopLoading();
                    loadBlockedPage(url);
                    return;
                }
                if (isSensitiveSite(url)) {
                    view.stopLoading();
                    loadSensitiveSitePage(url);
                    return;
                }
                String phishReason = isPhishingSite(url);
                if (phishReason != null) {
                    view.stopLoading();
                    loadPhishingWarningPage(url, phishReason);
                    return;
                }
                super.onPageStarted(view, url, favicon);
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                if (url == null || url.equals("about:blank") || url.startsWith("data:")) {
                    urlBar.setText("");
                } else {
                    urlBar.setText(url);
                }
                updateNavigationButtons();
            }
        });

        // Set WebChromeClient to show loading progress
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                progressBar.setProgress(newProgress);
                if (newProgress == 100) {
                    progressBar.setVisibility(View.GONE);
                } else {
                    progressBar.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    private void setupUrlBar() {
        urlBar.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if (actionId == EditorInfo.IME_ACTION_GO ||
                    actionId == EditorInfo.IME_ACTION_SEARCH ||
                    (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER
                        && event.getAction() == KeyEvent.ACTION_DOWN)) {
                    String url = urlBar.getText().toString();
                    loadUrl(url);
                    return true;
                }
                return false;
            }
        });
    }

    private void setupNavigationButtons() {
        backButton.setOnClickListener(v -> {
            if (webView.canGoBack()) {
                webView.goBack();
            }
        });

        forwardButton.setOnClickListener(v -> {
            if (webView.canGoForward()) {
                webView.goForward();
            }
        });

        refreshButton.setOnClickListener(v -> webView.reload());

        updateNavigationButtons();
    }

    private void updateNavigationButtons() {
        backButton.setEnabled(webView.canGoBack());
        forwardButton.setEnabled(webView.canGoForward());
    }

    /**
     * Check if a URL's host matches any blocked domain.
     * Uses proper host parsing to avoid false positives
     * (e.g., "not-reddit.com" or "google.com/search?q=reddit.com").
     */
    private boolean isBlocked(String url) {
        if (url == null) return false;

        try {
            String host = new URI(url).getHost();
            if (host == null) return false;
            host = host.toLowerCase();
            for (String domain : BLOCKED_DOMAINS) {
                if (host.equals(domain) || host.endsWith("." + domain)) {
                    return true;
                }
            }
        } catch (Exception e) {
            // If URL can't be parsed, don't block
        }
        return false;
    }

    /**
     * Check if a URL's host matches any sensitive domain (banking, payments, crypto).
     */
    private boolean isSensitiveSite(String url) {
        if (url == null) return false;

        try {
            String host = new URI(url).getHost();
            if (host == null) return false;
            host = host.toLowerCase();
            for (String domain : SENSITIVE_DOMAINS) {
                if (host.equals(domain) || host.endsWith("." + domain)) {
                    return true;
                }
            }
        } catch (Exception e) {
            // If URL can't be parsed, don't flag
        }
        return false;
    }

    /**
     * Load the blocked page when user tries to access a blocked site.
     * The attempted URL is HTML-encoded to prevent XSS.
     */
    private void loadBlockedPage(String attemptedUrl) {
        String safeUrl = TextUtils.htmlEncode(attemptedUrl);
        String blockedHtml =
            "<!DOCTYPE html>" +
            "<html>" +
            "<head>" +
            "    <meta http-equiv='Content-Security-Policy' content=\"default-src 'none'; style-src 'unsafe-inline';\">" +
            "    <meta name='viewport' content='width=device-width, initial-scale=1'>" +
            "    <style>" +
            "        body {" +
            "            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;" +
            "            display: flex;" +
            "            justify-content: center;" +
            "            align-items: center;" +
            "            height: 100vh;" +
            "            margin: 0;" +
            "            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);" +
            "            color: white;" +
            "            text-align: center;" +
            "            padding: 20px;" +
            "        }" +
            "        .container {" +
            "            max-width: 500px;" +
            "        }" +
            "        h1 {" +
            "            font-size: 3em;" +
            "            margin: 0 0 20px 0;" +
            "        }" +
            "        p {" +
            "            font-size: 1.2em;" +
            "            margin: 10px 0;" +
            "            opacity: 0.9;" +
            "        }" +
            "        .url {" +
            "            background: rgba(255,255,255,0.2);" +
            "            padding: 10px;" +
            "            border-radius: 5px;" +
            "            margin: 20px 0;" +
            "            word-break: break-all;" +
            "            font-family: monospace;" +
            "        }" +
            "    </style>" +
            "</head>" +
            "<body>" +
            "    <div class='container'>" +
            "        <h1>&#x1f6ab; Site Blocked</h1>" +
            "        <p>This site is blocked to help you stay focused.</p>" +
            "        <div class='url'>" + safeUrl + "</div>" +
            "        <p>Take a deep breath and get back to what matters.</p>" +
            "    </div>" +
            "</body>" +
            "</html>";

        webView.loadDataWithBaseURL(null, blockedHtml, "text/html", "UTF-8", null);
    }

    /**
     * Load a warning page when user tries to access a sensitive site (banking, payments, crypto).
     * No proceed button — user must use their main browser.
     */
    private void loadSensitiveSitePage(String attemptedUrl) {
        String safeUrl = TextUtils.htmlEncode(attemptedUrl);
        String warningHtml =
            "<!DOCTYPE html>" +
            "<html>" +
            "<head>" +
            "    <meta http-equiv='Content-Security-Policy' content=\"default-src 'none'; style-src 'unsafe-inline';\">" +
            "    <meta name='viewport' content='width=device-width, initial-scale=1'>" +
            "    <style>" +
            "        body {" +
            "            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;" +
            "            display: flex;" +
            "            justify-content: center;" +
            "            align-items: center;" +
            "            height: 100vh;" +
            "            margin: 0;" +
            "            background: linear-gradient(135deg, #e65100 0%, #bf360c 100%);" +
            "            color: white;" +
            "            text-align: center;" +
            "            padding: 20px;" +
            "        }" +
            "        .container {" +
            "            max-width: 500px;" +
            "        }" +
            "        h1 {" +
            "            font-size: 3em;" +
            "            margin: 0 0 20px 0;" +
            "        }" +
            "        p {" +
            "            font-size: 1.2em;" +
            "            margin: 10px 0;" +
            "            opacity: 0.9;" +
            "        }" +
            "        .url {" +
            "            background: rgba(255,255,255,0.2);" +
            "            padding: 10px;" +
            "            border-radius: 5px;" +
            "            margin: 20px 0;" +
            "            word-break: break-all;" +
            "            font-family: monospace;" +
            "        }" +
            "        .detail {" +
            "            font-size: 1em;" +
            "            opacity: 0.75;" +
            "            margin-top: 20px;" +
            "            line-height: 1.6;" +
            "        }" +
            "    </style>" +
            "</head>" +
            "<body>" +
            "    <div class='container'>" +
            "        <h1>&#x1f512; Sensitive Site</h1>" +
            "        <p>This is a sensitive site.</p>" +
            "        <div class='url'>" + safeUrl + "</div>" +
            "        <p>NoSocial is not designed for banking, payments, or entering personal data.</p>" +
            "        <p class='detail'>Use your main browser with proper security features<br>" +
            "        (password manager, 2FA, certificate pinning).</p>" +
            "    </div>" +
            "</body>" +
            "</html>";

        webView.loadDataWithBaseURL(null, warningHtml, "text/html", "UTF-8", null);
    }

    /**
     * Check if a hostname matches or is a subdomain of any legitimate domain for a brand.
     */
    private boolean isLegitDomain(String host, String[] legitDomains) {
        for (String legit : legitDomains) {
            if (host.equals(legit) || host.endsWith("." + legit)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if a URL looks like a phishing site.
     * Returns a human-readable reason string, or null if the site looks legitimate.
     */
    private String isPhishingSite(String url) {
        if (url == null) return null;

        try {
            String host = new URI(url).getHost();
            if (host == null) return null;
            host = host.toLowerCase();

            // Skip if user already approved this host
            if (phishingWhitelist.contains(host)) return null;

            // 1. Punycode/IDN detection
            if (host.startsWith("xn--") || host.contains(".xn--")) {
                return "This domain uses Punycode (internationalized characters) which can disguise malicious sites";
            }

            // 2. IP address as hostname
            if (IP_HOST_PATTERN.matcher(host).matches()) {
                return "This site uses an IP address instead of a domain name, which is unusual for legitimate sites";
            }

            // 3. Brand impersonation (direct match)
            for (Map.Entry<String, String[]> entry : KNOWN_BRANDS.entrySet()) {
                String brand = entry.getKey();
                String[] legitDomains = entry.getValue();
                if (host.contains(brand) && !isLegitDomain(host, legitDomains)) {
                    return "This domain contains '" + brand + "' but is not " + legitDomains[0];
                }
            }

            // 4. Lookalike substitution: normalize and re-check
            String normalized = host.replace("0", "o").replace("1", "l").replace("5", "s")
                .replace("rn", "m").replace("vv", "w");
            if (!normalized.equals(host)) {
                for (Map.Entry<String, String[]> entry : KNOWN_BRANDS.entrySet()) {
                    String brand = entry.getKey();
                    String[] legitDomains = entry.getValue();
                    if (normalized.contains(brand) && !isLegitDomain(host, legitDomains)) {
                        return "This domain uses lookalike characters to impersonate " + legitDomains[0];
                    }
                }
            }

            // 5. Subdomain abuse (4+ dots)
            int dotCount = 0;
            for (int i = 0; i < host.length(); i++) {
                if (host.charAt(i) == '.') dotCount++;
            }
            if (dotCount >= 4) {
                return "This domain has an unusually deep subdomain structure (" + dotCount + " levels)";
            }

            // 6. Suspicious TLDs
            for (String tld : PHISHY_TLDS) {
                if (host.endsWith(tld)) {
                    return "This domain uses a suspicious top-level domain (" + tld + ")";
                }
            }

            // 7. Long hostname
            if (host.length() > 50) {
                return "This domain name is unusually long (" + host.length() + " characters)";
            }

            // 8. Excessive hyphens in a single label
            String[] labels = host.split("\\.");
            for (String label : labels) {
                int hyphenCount = 0;
                for (int i = 0; i < label.length(); i++) {
                    if (label.charAt(i) == '-') hyphenCount++;
                }
                if (hyphenCount >= 3) {
                    return "This domain contains excessive hyphens, a common phishing technique";
                }
            }
        } catch (Exception e) {
            // If URL can't be parsed, don't flag
        }
        return null;
    }

    /**
     * Load a phishing warning page with a "Proceed Anyway" button.
     * Yellow/amber gradient — visually distinct from purple (blocked) and orange (sensitive).
     */
    private void loadPhishingWarningPage(String url, String reason) {
        pendingPhishingUrl = url;
        String safeUrl = TextUtils.htmlEncode(url);
        String safeReason = TextUtils.htmlEncode(reason);
        String warningHtml =
            "<!DOCTYPE html>" +
            "<html>" +
            "<head>" +
            "    <meta http-equiv='Content-Security-Policy' content=\"default-src 'none'; style-src 'unsafe-inline'; script-src 'unsafe-inline';\">" +
            "    <meta name='viewport' content='width=device-width, initial-scale=1'>" +
            "    <style>" +
            "        body {" +
            "            font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;" +
            "            display: flex;" +
            "            justify-content: center;" +
            "            align-items: center;" +
            "            height: 100vh;" +
            "            margin: 0;" +
            "            background: linear-gradient(135deg, #f9a825 0%, #e65100 100%);" +
            "            color: white;" +
            "            text-align: center;" +
            "            padding: 20px;" +
            "        }" +
            "        .container {" +
            "            max-width: 500px;" +
            "        }" +
            "        h1 {" +
            "            font-size: 3em;" +
            "            margin: 0 0 20px 0;" +
            "        }" +
            "        p {" +
            "            font-size: 1.2em;" +
            "            margin: 10px 0;" +
            "            opacity: 0.9;" +
            "        }" +
            "        .url {" +
            "            background: rgba(255,255,255,0.2);" +
            "            padding: 10px;" +
            "            border-radius: 5px;" +
            "            margin: 20px 0;" +
            "            word-break: break-all;" +
            "            font-family: monospace;" +
            "        }" +
            "        .reason {" +
            "            background: rgba(0,0,0,0.2);" +
            "            padding: 12px;" +
            "            border-radius: 5px;" +
            "            margin: 15px 0;" +
            "            font-size: 1em;" +
            "        }" +
            "        .proceed-btn {" +
            "            background: rgba(255,255,255,0.2);" +
            "            border: 2px solid rgba(255,255,255,0.5);" +
            "            color: white;" +
            "            padding: 12px 32px;" +
            "            border-radius: 8px;" +
            "            font-size: 1em;" +
            "            cursor: pointer;" +
            "            margin-top: 20px;" +
            "        }" +
            "        .caution {" +
            "            font-size: 0.85em;" +
            "            opacity: 0.6;" +
            "            margin-top: 12px;" +
            "        }" +
            "    </style>" +
            "</head>" +
            "<body>" +
            "    <div class='container'>" +
            "        <h1>&#x26a0; Suspicious Website</h1>" +
            "        <p>This website may be a phishing attempt.</p>" +
            "        <div class='url'>" + safeUrl + "</div>" +
            "        <div class='reason'>" + safeReason + "</div>" +
            "        <button class='proceed-btn' onclick='NoSocial.allowPhishingSite()'>Proceed Anyway</button>" +
            "        <p class='caution'>Only proceed if you are certain this site is safe.</p>" +
            "    </div>" +
            "</body>" +
            "</html>";

        webView.loadDataWithBaseURL("about:blank", warningHtml, "text/html", "UTF-8", null);
    }

    private String getSearchUrl() {
        String saved = prefs.getString(PREF_SEARCH_ENGINE, null);
        if (saved != null) {
            for (String[] engine : SEARCH_ENGINES) {
                if (engine[0].equals(saved)) return engine[1];
            }
        }
        return SEARCH_ENGINES[0][1]; // Default to DuckDuckGo
    }

    private String getSearchEngineName() {
        String saved = prefs.getString(PREF_SEARCH_ENGINE, null);
        return saved != null ? saved : SEARCH_ENGINES[0][0];
    }

    private void loadHomePage() {
        String selectedEngine = getSearchEngineName();

        StringBuilder engineButtons = new StringBuilder();
        for (String[] engine : SEARCH_ENGINES) {
            String activeClass = engine[0].equals(selectedEngine) ? " active" : "";
            engineButtons.append("<button class='engine-btn")
                .append(activeClass)
                .append("' onclick='selectEngine(\"")
                .append(engine[0]).append("\",\"").append(engine[2])
                .append("\")'>")
                .append(engine[0])
                .append("</button>");
        }

        String homeHtml =
            "<!DOCTYPE html>" +
            "<html><head>" +
            "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
            "<style>" +
            "  * { box-sizing: border-box; margin: 0; padding: 0; }" +
            "  body {" +
            "    font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;" +
            "    background: #1a1a2e; color: #eee;" +
            "    display: flex; justify-content: center; align-items: center;" +
            "    min-height: 100vh; padding: 24px; text-align: center;" +
            "  }" +
            "  .container { max-width: 480px; width: 100%; }" +
            "  h1 { font-size: 2.2em; margin-bottom: 8px; color: #fff; }" +
            "  .tagline { font-size: 1.1em; opacity: 0.7; margin-bottom: 32px; }" +
            "  .section-label { font-size: 0.85em; text-transform: uppercase; letter-spacing: 1px;" +
            "    opacity: 0.5; margin-bottom: 12px; }" +
            "  .engines { display: flex; flex-wrap: wrap; gap: 10px; justify-content: center; margin-bottom: 32px; }" +
            "  .engine-btn {" +
            "    background: rgba(255,255,255,0.08); border: 2px solid rgba(255,255,255,0.15);" +
            "    color: #ccc; padding: 10px 20px; border-radius: 8px; font-size: 1em;" +
            "    cursor: pointer; transition: all 0.2s;" +
            "  }" +
            "  .engine-btn:hover { background: rgba(255,255,255,0.15); color: #fff; }" +
            "  .engine-btn.active {" +
            "    background: #4361ee; border-color: #4361ee; color: #fff; font-weight: 600;" +
            "  }" +
            "  .info { background: rgba(255,255,255,0.05); border-radius: 12px; padding: 20px;" +
            "    margin-top: 8px; font-size: 0.9em; line-height: 1.6; opacity: 0.7; }" +
            "</style></head><body><div class='container'>" +
            "  <h1>NoSocial</h1>" +
            "  <p class='tagline'>Browse without distractions.</p>" +
            "  <p class='section-label'>Search engine</p>" +
            "  <div class='engines'>" + engineButtons.toString() + "</div>" +
            "  <div class='info'>" +
            "    Social media and distraction sites are blocked.<br>" +
            "    Use the address bar above to search or enter a URL." +
            "  </div>" +
            "  <a href='https://github.com/milvinae' style='display:inline-block;margin-top:20px;color:#4361ee;text-decoration:none;font-size:0.9em;opacity:0.7;'>github.com/milvinae</a>" +
            "</div>" +
            "<script>" +
            "function selectEngine(name, url) {" +
            "  NoSocial.selectEngine(name, url);" +
            "}" +
            "</script></body></html>";

        webView.loadDataWithBaseURL("about:blank", homeHtml, "text/html", "UTF-8", null);
        urlBar.setText("");
    }

    /**
     * Load a URL, adding https:// if needed.
     * Search queries are properly URL-encoded.
     */
    private void loadUrl(String input) {
        String url = input.trim();

        // If it looks like a search query (no dots), use selected search engine
        if (!url.contains(".") && !url.startsWith("http")) {
            try {
                url = getSearchUrl() + URLEncoder.encode(url, "UTF-8");
            } catch (Exception e) {
                url = getSearchUrl() + url.replace(" ", "+");
            }
        }
        // Add https:// if no protocol specified
        else if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "https://" + url;
        }

        // Check if blocked, sensitive, or phishing before loading
        if (isBlocked(url)) {
            loadBlockedPage(url);
        } else if (isSensitiveSite(url)) {
            loadSensitiveSitePage(url);
        } else {
            String phishReason = isPhishingSite(url);
            if (phishReason != null) {
                loadPhishingWarningPage(url, phishReason);
            } else {
                webView.loadUrl(url);
            }
        }
    }

    @SuppressWarnings("deprecation")
    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
