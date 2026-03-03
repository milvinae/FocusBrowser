# Quick Install Guide

## TL;DR - 5 Steps to Install

### 1. Download Android Studio
https://developer.android.com/studio

### 2. Enable USB Debugging on Your Phone
```
Settings → About Phone → Tap "Build Number" 7 times
Settings → Developer Options → USB Debugging → ON
```

### 3. Open Project in Android Studio
```
1. Launch Android Studio
2. Click "Open"
3. Select the NoSocial folder
4. Wait for Gradle sync
```

### 4. Connect Phone & Build
```
1. Connect phone via USB
2. Approve debugging prompt on phone
3. Click green "Run" button in Android Studio
4. App installs automatically
```

### 5. Lock Down Other Browsers with AppBlock

NoSocial blocks distracting sites, but you can still open Chrome or Firefox to bypass it. AppBlock prevents that.

#### Install AppBlock
```
1. Open Google Play Store
2. Search "AppBlock" (by MobileSpirit)
3. Install it
```

#### Block Other Browsers
```
1. Open AppBlock
2. Tap "+" to create a new profile (e.g. "Focus Mode")
3. Tap "Apps" → select these browsers to block:
   - Chrome
   - Firefox
   - Samsung Internet
   - Opera
   - Brave
   - Edge
   - Any other browsers you have installed
4. Do NOT add NoSocial to the block list
```

#### Set a Schedule (Optional)
```
1. In your AppBlock profile, tap "Schedule"
2. Set your focus hours (e.g. 9am-5pm for work, or 7pm-11pm for evenings)
3. Or leave it on "Always" for 24/7 blocking
```

#### Enable Strict Mode (Recommended)
```
1. Go to AppBlock Settings → Strict Mode
2. Turn it on — this prevents you from easily disabling AppBlock
3. Set an unlock delay (e.g. 5 minutes) so you can't impulsively turn it off
```

#### Prevent Uninstalling AppBlock
```
1. Go to AppBlock Settings → Device Admin (or "Uninstall Protection")
2. Enable it — this stops you from rage-uninstalling AppBlock
3. You'll need to disable Device Admin first before you can uninstall
```

## Done!

NoSocial is now your only browser, with distracting sites blocked. AppBlock prevents you from bypassing it by opening another browser.

---

## Customizing Blocked Sites

Edit this file:
```
app/src/main/java/com/focusbrowser/MainActivity.java
```

Find line ~35:
```java
private static final String[] BLOCKED_DOMAINS = {
    "reddit.com",
    "www.reddit.com",
    "old.reddit.com",
    "new.reddit.com",
    "linkedin.com",
    "www.linkedin.com"
};
```

Add/remove sites, then rebuild.

---

## Using Claude Code to Improve

```bash
cd NoSocial
claude-code

# Try these prompts:
"Add a settings screen to manage blocked sites"
"Add time-based blocking (7pm-11pm only)"
"Add dark mode"
"Track how many times I tried to visit blocked sites"
```

---

## Troubleshooting

**Build fails?**
→ Install Android SDK Platform 34 in Android Studio → Tools → SDK Manager

**Device not showing?**
→ Check USB debugging is enabled, try different cable

**App crashes?**
→ Android 7.0+ required, check logcat in Android Studio

---

## Security

✅ Build it yourself (don't download APKs)  
✅ Review the code first (only ~200 lines)  
✅ Check SECURITY.md for full details  

---

Full docs in README.md
