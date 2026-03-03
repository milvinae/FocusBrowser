# NoSocial

A simple, privacy-focused Android browser that blocks distracting websites.

## What It Does

- **Normal web browsing** - Works like any standard browser
- **Blocks ALL social media** - 60+ domains blocked by default (Facebook, Instagram, Twitter, TikTok, Reddit, LinkedIn, YouTube, Discord, and more)
- **Customizable** - Easily comment out sites you need (like YouTube for work)
- **No permissions abuse** - Only uses INTERNET permission
- **No tracking** - Completely private, no data collection
- **Works with VPN** - Compatible with ProtonVPN and other VPNs
- **Simple code** - ~250 lines, easy to review and modify

## Features

✅ Clean, simple interface  
✅ Address bar with URL and search support  
✅ Back/forward navigation  
✅ Refresh button  
✅ Loading progress indicator  
✅ Beautiful blocked page when accessing restricted sites  
✅ Customizable blocklist  

## Security & Privacy

- **Open source** - All code is visible and reviewable
- **Minimal permissions** - Only requires INTERNET access
- **No analytics** - Zero tracking or data collection
- **No external dependencies** - Uses only Android's built-in WebView
- **Local blocking** - All filtering happens on-device

## Quick Start

### Prerequisites

1. **Android Studio** (latest version recommended)
   - Download from: https://developer.android.com/studio
2. **Android device** running Android 7.0 (API 24) or higher
3. **USB cable** to connect your device

### Build Instructions

**Step 1: Install Android Studio**
- Download and install Android Studio
- Launch it and let it download necessary SDK components

**Step 2: Open the Project**
```
1. Open Android Studio
2. Click "Open" (not "New Project")
3. Navigate to the NoSocial folder
4. Click "OK"
5. Wait for Gradle sync to complete (this may take a few minutes first time)
```

**Step 3: Connect Your Device**
```
1. Enable Developer Options on your Android device:
   - Settings → About Phone → Tap "Build Number" 7 times
2. Enable USB Debugging:
   - Settings → Developer Options → USB Debugging → ON
3. Connect your device via USB
4. Approve the debugging connection on your device
```

**Step 4: Build and Install**
```
1. In Android Studio, select your device from the dropdown at the top
2. Click the green "Run" button (or press Shift+F10)
3. Wait for the build to complete
4. The app will install and launch on your device
```

**Step 5: Set as Default Browser (Optional)**
```
1. On your device: Settings → Apps → Default apps → Browser app
2. Select "NoSocial"
3. Now all links open in NoSocial
```

**Step 6: Block Other Browsers**
```
1. Install AppBlock from Play Store
2. Block Chrome, Firefox, and any other browsers
3. Enable Strict Mode during high-risk hours (e.g., 7pm-11pm)
4. NoSocial is now your only browser option
```

## Customizing Blocked Sites

**NoSocial blocks ALL major social media by default** - over 60 domains including:
- Facebook, Instagram, Twitter/X, LinkedIn
- TikTok, YouTube, Twitch, Snapchat
- Reddit, Discord, WhatsApp Web, Telegram Web
- Pinterest, Tumblr, Medium, Quora
- And many more...

**See BLOCKED_SITES.md for the complete list.**

**To customize what's blocked:**

1. Open `app/src/main/java/com/focusbrowser/MainActivity.java`
2. Find the `BLOCKED_DOMAINS` array (around line 35)

**To allow a site (e.g., YouTube for work):**

```java
// YouTube (comment out if you need it for work/learning)
// "youtube.com",        // ← Add // to allow
// "www.youtube.com",    // ← Add // to allow
// "m.youtube.com",      // ← Add // to allow
// "youtu.be",           // ← Add // to allow
```

**To block additional sites:**

```java
private static final String[] BLOCKED_DOMAINS = {
    // ... existing sites ...
    "newsite.com",        // ← Add new site
    "www.newsite.com"     // ← Add www version
};
```

**After editing, rebuild and reinstall the app.**

## How It Works

The browser uses Android's built-in WebView component to display web pages. When you try to load a URL:

1. The browser checks if the URL contains any blocked domain
2. If blocked → Shows a beautiful "Site Blocked" page
3. If not blocked → Loads the page normally

**The blocking code:**
```java
private boolean isBlocked(String url) {
    if (url == null) return false;
    String lowercaseUrl = url.toLowerCase();
    for (String domain : BLOCKED_DOMAINS) {
        if (lowercaseUrl.contains(domain)) {
            return true;
        }
    }
    return false;
}
```

## Enhancing with Claude Code

This browser is designed to be simple and easy to modify. Use Claude Code to:

### Suggested Improvements

1. **Add a whitelist mode**
   - Block everything EXCEPT certain sites
   
2. **Add time-based blocking**
   - Block sites only during certain hours
   
3. **Add usage statistics**
   - Track how often you try to access blocked sites
   
4. **Add customizable block page**
   - Motivational quotes, to-do list, etc.
   
5. **Add settings page**
   - GUI to add/remove blocked sites without editing code
   
6. **Add bookmarks**
   - Save frequently visited sites
   
7. **Add tabs**
   - Multiple tabs like a full browser
   
8. **Add dark mode**
   - Automatic dark theme support

### Using Claude Code

```bash
# Navigate to the project
cd NoSocial

# Start Claude Code
claude-code

# Example prompts:
"Add a settings page where I can add/remove blocked sites"
"Add time-based blocking - block sites only from 7pm-11pm"
"Add dark mode support"
"Add a counter showing how many times I tried to visit blocked sites"
```

## Project Structure

```
NoSocial/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/focusbrowser/
│   │       │   └── MainActivity.java        # Main browser logic
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   │   └── activity_main.xml    # UI layout
│   │       │   └── values/
│   │       │       └── strings.xml          # String resources
│   │       └── AndroidManifest.xml          # App configuration
│   └── build.gradle                         # App build configuration
├── build.gradle                             # Project build configuration
├── settings.gradle                          # Gradle settings
└── README.md                                # This file
```

## Troubleshooting

**Build fails with "SDK not found"**
- Open Android Studio → Tools → SDK Manager
- Install Android SDK Platform 34

**Can't see my device in Android Studio**
- Check USB debugging is enabled
- Try a different USB cable
- Install device drivers (Windows only)

**App crashes on launch**
- Check Android version is 7.0 or higher
- Clear app data and reinstall
- Check logcat in Android Studio for error messages

**Blocked sites still accessible**
- Verify you added all variations (www., old., etc.)
- Rebuild and reinstall the app
- Check other browsers aren't installed

## Permissions Explained

**INTERNET** - Required to load web pages  
**ACCESS_NETWORK_STATE** - Optional, to check if internet is available

That's it! No location, camera, contacts, or any invasive permissions.

## Comparison with Alternatives

| Solution | Privacy | Blocks URLs | Works with VPN | Bypass-proof |
|----------|---------|-------------|----------------|--------------|
| **NoSocial** | ✅ Excellent | ✅ Yes | ✅ Yes | ✅ With AppBlock |
| Brick | ❌ Accessibility | ✅ Yes | ✅ Yes | ✅ Physical device |
| NextDNS | ⚠️ DNS queries | ✅ Yes | ❌ Conflicts | ⚠️ Can disable |
| Root + hosts | ❌ Security risk | ✅ Yes | ✅ Yes | ✅ System-level |
| Balance Phone | ✅ Good | ✅ Yes | ✅ Yes | ✅ OS-level |
| Browser extensions | ✅ Good | ✅ Yes | ✅ Yes | ❌ Easily disabled |

## Disclaimer

NoSocial is a focus/distraction-blocking browser built on Android's WebView. **It is not a security-hardened browser.** It includes basic phishing domain detection (lookalike domains, suspicious TLDs, Punycode abuse, etc.) as a convenience, but this is heuristic-based and can be bypassed by a determined attacker. It is not a substitute for a full browser's security stack.

- **No password manager integration** — autofill is intentionally disabled
- **No HTTPS-only mode or certificate pinning**
- **No per-site process isolation** — WebView runs all sites in a single process
- **No extension support**

For banking, payments, crypto, or anything involving credentials or personal data, **use your main browser** (Chrome, Firefox, etc.) with a proper password manager and 2FA. NoSocial explicitly warns you when you try to access sensitive sites for this reason.

This software is provided as-is with no warranty. The authors are not responsible for any security incidents, data loss, or other damages resulting from its use.

## License

This code is provided as-is for personal use. Feel free to modify and improve it!

## Contributing

Since this is a personal project for your own use, you can modify it however you like. Consider sharing improvements with the community if you make something cool!

## Support

If you encounter issues:
1. Check the Troubleshooting section above
2. Review the code - it's only ~200 lines and well-commented
3. Use Claude Code to help debug and improve
4. Check Android Studio's logcat for error messages

## Final Notes

**This browser is intentionally simple.** It does one thing well: blocks distracting sites while respecting your privacy. You can enhance it with Claude Code to add whatever features you need.

**Security reminder:** You built this yourself from reviewable source code. This is more secure than installing random APKs from the internet.

**Privacy reminder:** This browser has zero tracking, zero analytics, and zero network requests except for the pages you explicitly visit.

Enjoy your focused browsing! 🎯
