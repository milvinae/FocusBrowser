# Security & Privacy Guide

## Security Review Checklist

Before building and using this browser, you should review the code to ensure it's safe. Here's what to check:

### ✅ 1. Check Permissions (AndroidManifest.xml)

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

**What to verify:**
- Only INTERNET and ACCESS_NETWORK_STATE permissions
- No location, camera, contacts, or other invasive permissions
- No accessibility services
- No device admin permissions (unless you add them for extra protection)

### ✅ 2. Check Network Activity (MainActivity.java)

**What to verify:**
- WebView only loads URLs you navigate to
- No external API calls
- No analytics tracking
- No data being sent to third-party servers
- No Firebase, Google Analytics, or ad networks

**Key lines to review:**
```java
webView.loadUrl(url);  // Only loads user-requested URLs
```

### ✅ 3. Check Data Collection

**What to verify:**
- No SharedPreferences storing browsing history
- No database storing visited sites
- No logging of URLs or user activity
- No data being written to external storage

**Search for:**
- `SharedPreferences` - Should not exist
- `SQLiteDatabase` - Should not exist
- `Log.d()` or `Log.i()` - Okay for debugging, but no sensitive data
- File I/O operations - Should not exist

### ✅ 4. Check External Dependencies (build.gradle)

```gradle
dependencies {
    // No external dependencies needed - uses built-in Android WebView
}
```

**What to verify:**
- Zero external libraries
- Only uses Android's built-in components
- Smaller attack surface
- No supply chain risks

### ✅ 5. Review the Blocking Logic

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

**What to verify:**
- Simple string matching, no complex logic
- No network calls to check blocking
- All blocking happens locally
- No "phone home" to check block lists

## Privacy Properties

### What This Browser Does NOT Collect

- ❌ Browsing history
- ❌ Search queries
- ❌ Cookies (they stay in WebView, never transmitted)
- ❌ Your location
- ❌ Device information
- ❌ Analytics data
- ❌ Crash reports

### What This Browser CAN See

Like any browser, the WebView can access:
- Pages you visit (but doesn't store or transmit them)
- Cookies from websites (standard browser behavior)
- Local storage from websites (standard browser behavior)

**But:** None of this data leaves your device except through normal web browsing.

## Building Securely

### 1. Verify Source Code

Before building, review all files:
```bash
# Count total lines of code (should be ~200-300)
find app/src -name "*.java" -o -name "*.xml" | xargs wc -l

# Read the main logic
cat app/src/main/java/com/focusbrowser/MainActivity.java

# Check manifest
cat app/src/main/AndroidManifest.xml
```

### 2. Build in Android Studio

**Never download pre-built APKs from untrusted sources.**

Build it yourself:
1. Open Android Studio
2. Build → Generate Signed Bundle / APK
3. Create your own keystore
4. You control the entire build process

### 3. Verify APK Contents (Advanced)

After building, you can inspect the APK:
```bash
# Unzip APK
unzip app-release.apk -d apk_contents

# Check AndroidManifest.xml
aapt dump xmltree apk_contents/AndroidManifest.xml

# List all files
find apk_contents -type f
```

## Threat Model

### What This Browser Protects Against

✅ **Accidental browsing** - Can't accidentally visit blocked sites  
✅ **Weak-moment impulses** - Physical friction to bypass  
✅ **Privacy invasion** - No tracking or data collection  
✅ **Permission abuse** - Minimal permissions  

### What This Browser Does NOT Protect Against

❌ **Determined bypass attempts** - You can uninstall it  
❌ **Other apps** - Can't control other browsers  
❌ **Network-level tracking** - Use ProtonVPN for that  
❌ **Malicious websites** - Not an antivirus  

## ProtonVPN Compatibility

This browser works perfectly with ProtonVPN:
- WebView respects system-wide VPN settings
- No DNS leaks
- No VPN conflicts
- All traffic goes through VPN tunnel

**Test it:**
1. Connect to ProtonVPN
2. Open NoSocial
3. Visit: https://ipleak.net
4. Verify your VPN IP is shown

## Comparison with Other Solutions

### vs. Brick Device

| Aspect | NoSocial | Brick |
|--------|--------------|-------|
| Screen access | ❌ None | ✅ Full (accessibility) |
| Message reading | ❌ No | ✅ Yes |
| Privacy | ✅ Excellent | ❌ Poor |
| Bypass difficulty | ⚠️ Medium | ✅ Hard |

### vs. Root + Hosts File

| Aspect | NoSocial | Root + Hosts |
|--------|--------------|--------------|
| System security | ✅ Intact | ❌ Compromised |
| Banking apps | ✅ Work | ❌ May break |
| Malware risk | ✅ Low | ❌ High |
| Setup difficulty | ⚠️ Medium | ❌ Hard |

### vs. DNS Filtering (NextDNS)

| Aspect | NoSocial | NextDNS |
|--------|--------------|---------|
| VPN compatible | ✅ Yes | ❌ Conflicts |
| DNS queries visible | ❌ No | ✅ Yes |
| Privacy | ✅ Perfect | ⚠️ Queries logged |
| Setup difficulty | ⚠️ Medium | ✅ Easy |

## Code Review Tips

If you're not a developer, here's how to get the code reviewed:

1. **Ask a technical friend** to review the MainActivity.java file
2. **Use Claude** to explain what the code does
3. **Compare line counts** - if it's much longer than ~200 lines, something was added
4. **Check git history** - if you fork this, verify no changes were made

## Red Flags to Watch For

When reviewing ANY browser code (including this one):

🚩 **Permissions you don't understand** - Reject  
🚩 **Network calls to unknown servers** - Reject  
🚩 **Obfuscated or encrypted code** - Reject  
🚩 **External dependencies from unknown sources** - Reject  
🚩 **Requests for accessibility services** - Reject  
🚩 **Requests for device admin** - Question why  

## Regular Security Checks

After building and installing:

### Weekly Checks
- Verify blocked sites are still blocked
- Check no new permissions were added
- Test VPN compatibility still works

### Monthly Checks
- Review app permissions in Android settings
- Check battery usage (should be minimal)
- Verify app size hasn't grown significantly

### Before Updates
- Review all code changes
- Check changelog
- Rebuild from source yourself

## Emergency: If Compromised

If you suspect the browser has been compromised:

1. **Immediately uninstall** the app
2. **Scan your device** for malware
3. **Change passwords** for any accounts accessed through it
4. **Review the source code** to find what changed
5. **Rebuild from trusted source**

## Questions?

**"How do I know this code is safe?"**
- Review it yourself (it's only ~200 lines)
- Have someone technical review it
- Build it yourself in Android Studio

**"Can I trust you?"**
- No! Don't trust anyone on the internet
- That's why you build it yourself from reviewable source

**"What if there's a backdoor?"**
- Review the code before building
- The code is simple enough to understand
- No external dependencies to hide malicious code

**"Is this more secure than other browsers?"**
- Not more secure for browsing (uses same WebView)
- More secure for privacy (no tracking)
- More secure than downloading random APKs

## Final Security Advice

**The most important security practice:**

Build it yourself. Review the code. Don't trust pre-built APKs - even from me.

This is why the code is intentionally simple and well-commented. You should be able to understand exactly what it does before using it.

Stay safe and focused! 🔒
