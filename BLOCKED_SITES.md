# Blocked Social Media Sites

## Complete List (60+ domains blocked)

NoSocial blocks ALL major social media platforms by default:

### 📱 **Social Networks**
- ✅ Facebook (facebook.com, fb.com, messenger.com)
- ✅ Instagram (instagram.com)
- ✅ Twitter/X (twitter.com, x.com)
- ✅ LinkedIn (linkedin.com)
- ✅ Threads (threads.net)
- ✅ Mastodon (mastodon.social, mastodon.online)
- ✅ Bluesky (bsky.app)

### 🎥 **Video/Streaming Social**
- ✅ TikTok (tiktok.com)
- ✅ YouTube (youtube.com, youtu.be)
- ✅ Twitch (twitch.tv)
- ✅ Snapchat (snapchat.com)

### 💬 **Messaging/Community**
- ✅ Discord (discord.com, discord.gg)
- ⚠️ **WhatsApp/Telegram/Signal APPS work normally** (only blocking happens in browser if you try to use web versions)
- ✅ WhatsApp Web - **NOT BLOCKED** (you can use web.whatsapp.com)
- ✅ Telegram Web - **NOT BLOCKED** (you can use web.telegram.org)
- ✅ Signal has no web version, app works perfectly

### 📝 **Content Platforms**
- ✅ Reddit (reddit.com, old.reddit.com, new.reddit.com)
- ✅ Tumblr (tumblr.com)
- ✅ Medium (medium.com)
- ✅ Quora (quora.com)

### 🖼️ **Image/Visual**
- ✅ Pinterest (pinterest.com, pin.it)
- ✅ Imgur (imgur.com)
- ✅ 9GAG (9gag.com)

### 🆕 **Newer Platforms**
- ✅ BeReal (bereal.com, bere.al)

---

## 🎯 **What Gets Through?**

✅ **Work/Productivity Sites:**
- Google (search, docs, drive, calendar)
- Email (Gmail, Outlook, etc.)
- Slack (desktop/web for work)
- Zoom, Microsoft Teams
- GitHub, GitLab
- News sites
- Wikipedia
- Stack Overflow

✅ **Essential Services:**
- Banking
- Shopping
- Government sites
- Healthcare portals
- Educational platforms

---

## ✏️ **Customizing the Block List**

### **To Allow Specific Sites (e.g., YouTube for work)**

Edit `MainActivity.java` and comment out the lines:

```java
// YouTube (comment out if you need it for work/learning)
// "youtube.com",        // ← Add // at start
// "www.youtube.com",    // ← Add // at start
// "m.youtube.com",      // ← Add // at start
// "youtu.be",           // ← Add // at start
```

### **To Block Additional Sites**

Add new lines to the array:

```java
// Your custom blocks
"newsite.com",
"www.newsite.com",
```

### **Common Customizations**

**For Students:**
```java
// Keep YouTube for lectures, block others
// "youtube.com",  // ← Commented out = allowed
```

**For Professionals:**
```java
// Keep LinkedIn for networking
// "linkedin.com",  // ← Commented out = allowed
```

**For Content Creators:**
```java
// Keep Instagram/TikTok for posting only
// Use AppBlock's time restrictions instead
```

---

## 🕐 **Time-Based Blocking Alternative**

Instead of blocking sites 24/7, you can:

1. **Allow sites in the browser** (comment them out)
2. **Use AppBlock to block the browser entirely** during certain hours
3. **Or enhance with Claude Code** to add time-based rules

Example prompt for Claude Code:
```
"Add time-based blocking: allow YouTube 9am-5pm (work hours), 
block it 6pm-11pm (doomscroll hours)"
```

---

## 📊 **Why Block Each Category?**

### **Social Networks (Facebook, Instagram, Twitter)**
- Infinite scroll design
- Algorithmic feeds optimized for engagement
- FOMO-inducing content
- Average time lost: 2-4 hours/day

### **Video Platforms (TikTok, YouTube, Twitch)**
- Autoplay next video
- Designed for "just one more"
- Average time lost: 1-3 hours/day

### **Messaging (Discord, WhatsApp Web)**
- Constant notifications
- Group chat rabbit holes
- FOMO from missing conversations

### **Content Platforms (Reddit, Quora)**
- Endless threads
- "Research" that turns into 2-hour reading sessions
- Link rabbit holes

---

## 🚀 **The Nuclear Option**

If you want MAXIMUM focus:

**Block EVERYTHING except a whitelist:**

Use Claude Code to modify the browser:
```
"Change blocking logic to whitelist mode: 
block ALL sites except google.com, github.com, and docs.google.com"
```

This creates a productivity-only browser.

---

## 💡 **Pro Tips**

**1. Start Strict, Loosen Later**
- Use full block list for 1 week
- Notice what you actually miss
- Selectively unblock only what's essential

**2. Separate Work/Personal**
- Work hours: Allow LinkedIn, YouTube
- Evening hours: Block everything

**3. Use App Versions for Intentional Use**
- Keep Instagram app for posting photos
- Block web version to prevent mindless browsing
- AppBlock can time-restrict the app

**4. Combine with Digital Wellbeing**
- Android Digital Wellbeing for usage stats
- NoSocial for blocking
- AppBlock for enforcement

---

## ⚠️ **IMPORTANT: Apps vs Web Versions**

**NoSocial only blocks WEBSITES, not APPS.**

### **What This Means:**

✅ **Your Apps Work Normally:**
- WhatsApp app - ✅ Works perfectly
- Signal app - ✅ Works perfectly  
- Telegram app - ✅ Works perfectly
- Instagram app - ✅ Works perfectly
- ALL apps work normally

❌ **Web Versions Get Blocked:**
- instagram.com in browser - ❌ Blocked
- facebook.com in browser - ❌ Blocked
- twitter.com in browser - ❌ Blocked

### **Why This Matters:**

**Use Case 1: You want to message friends**
→ Use WhatsApp/Signal/Telegram **apps** ✅ They work!

**Use Case 2: You try to doomscroll Instagram in the browser**
→ Browser blocks instagram.com ❌ Can't access

**Use Case 3: You need to post on Instagram**
→ Use the Instagram **app** ✅ Works fine!

### **The Strategy:**

1. **Keep apps installed** for intentional use (posting, messaging)
2. **Block web versions** to prevent mindless browsing
3. **Use AppBlock** to time-restrict the apps themselves if needed

**Example:**
- Instagram app: Use AppBlock to allow only 30 min/day
- Instagram web: Blocked completely in NoSocial
- Result: Can post photos intentionally, can't doomscroll

---

## 📱 **Messaging Apps Status**

| Service | App Status | Web Version | Notes |
|---------|-----------|-------------|-------|
| **WhatsApp** | ✅ Works | ✅ Allowed | web.whatsapp.com is NOT blocked |
| **Signal** | ✅ Works | N/A | No web version exists |
| **Telegram** | ✅ Works | ✅ Allowed | web.telegram.org is NOT blocked |
| **Discord** | ✅ Works | ❌ Blocked | Use the app, web version blocked |

**Why Discord web is blocked but WhatsApp/Telegram aren't:**
- WhatsApp/Signal/Telegram = Essential communication
- Discord = Often used for gaming communities and can become a doomscroll trap
- You can still use Discord app, just not web version

**Want to block Discord completely?**
→ Use AppBlock to block the Discord app during focus hours

**Want to unblock Discord web?**
→ Comment out these lines in MainActivity.java:
```java
// "discord.com",
// "discord.gg",
// "discordapp.com",
```

---

## 📝 **Quick Reference: Edit This File**

**To customize blocking:**
```
app/src/main/java/com/focusbrowser/MainActivity.java
```

**Find this section (around line 35):**
```java
private static final String[] BLOCKED_DOMAINS = {
    // Your block list here
};
```

**After editing:**
1. Save file
2. Rebuild in Android Studio
3. Reinstall on phone

---

## ❓ **Common Questions**

**"Will this block WhatsApp messages?"**
- No, only WhatsApp Web (web.whatsapp.com)
- WhatsApp app works normally

**"Can I access YouTube on desktop?"**
- Yes, this only affects your Android phone
- Desktop browsers unaffected

**"What if I need Instagram for work?"**
- Comment out Instagram in the code
- Use AppBlock to time-restrict it instead
- Or keep it blocked and use desktop version

**"Too restrictive, can I start smaller?"**
- Yes! Comment out most sites
- Start with just Reddit and LinkedIn
- Add more as needed

---

## 🎯 **Recommended Starting Point**

**Week 1: Block the worst offenders**
```java
"reddit.com",
"twitter.com",
"x.com",
"tiktok.com",
"instagram.com",
```

**Week 2: Add more if needed**
```java
"facebook.com",
"youtube.com",  // If it's a problem
"discord.com",  // If it's a problem
```

**Week 3: Full nuclear option**
- Enable all blocks
- See what you actually need
- Unblock selectively

---

The complete list is designed to block everything that can become a doomscroll trap. Start with the full list, then customize based on your actual needs!
