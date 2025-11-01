package p000X;

import android.net.Uri;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public abstract class NQ1 {
    public static final C0HY A00;
    public static final Set A04 = AbstractC23750vr.A07("https", "http");
    public static final Set A03 = AbstractC23750vr.A07("www.facebook.com", "m.facebook.com", "facebook.com", "fb.watch", "m.alpha.facebook.com", "www.alpha.facebook.com");
    public static final Set A05 = AbstractC23750vr.A07("www.whatsapp.com", "wa.me", "whatsapp.com");
    public static final List A02 = AbstractC16250gj.A1H("dialog/share", "share.php", "dialog/share_open_graph", "dialog/feed", "sharer.php");
    public static final List A01 = AbstractC165617oR.A0y("/home.php", "/login.php");
    public static final Pattern A06 = Pattern.compile("(?:w{2,3}[0-9]*?\\.)?(([a-z0-9-]+\\.)+([a-z]{2,}))");

    static {
        C0HX c0hx = new C0HX();
        c0hx.A02 = true;
        c0hx.A01(".*", ".*", ".*");
        c0hx.A02(new String[]{"fbclid"});
        A00 = c0hx.A00();
    }

    public static final Uri A00(Uri uri, AnonymousClass154 anonymousClass154) {
        String queryParameter;
        Uri uriA02;
        return (!A07(uri) || (queryParameter = uri.getQueryParameter("u")) == null || (uriA02 = C0C4.A02(anonymousClass154, queryParameter)) == null) ? uri : uriA02;
    }

    public static final Uri A01(String str) {
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        if (uriA04 == null) {
            return null;
        }
        if (!A04(uriA04) && !"data".equals(uriA04.getScheme())) {
            return null;
        }
        String host = uriA04.getHost();
        String scheme = uriA04.getScheme();
        if (host != null && scheme != null) {
            Locale locale = Locale.US;
            String strA0u = AbstractC93754aD.A0u(locale, host);
            String strA1B = AbstractC93734aB.A1B(locale, scheme);
            if ((AbstractC44810L6p.A1a(".facebook.com", strA0u) || strA0u.equals("facebook.com")) && !C24750yX.A0W("h.", 1, strA0u) && !C24750yX.A0W("l.", 1, strA0u) && strA1B.equals("http")) {
                return ECG.A06(uriA04.buildUpon().scheme("https"));
            }
        }
        return uriA04;
    }

    public static final String A02(Uri uri) {
        String host = uri.getHost();
        if (host == null) {
            return null;
        }
        List listA0w = C18O.A0w(host, ".", 0);
        if (listA0w.size() >= 2) {
            return AbstractC10760Rg.A0b(C18N.A0w(listA0w, listA0w.size() - 2), C18N.A0w(listA0w, listA0w.size() - 1), '.');
        }
        return null;
    }

    public static final String A03(String str) {
        String strA0r;
        if (str != null && (strA0r = AbstractC93744aC.A0r(str)) != null) {
            Matcher matcher = A06.matcher(AbstractC93754aD.A0u(Locale.US, strA0r));
            if (matcher.find()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static final boolean A04(Uri uri) {
        String scheme;
        if (uri == null || (scheme = uri.getScheme()) == null) {
            return false;
        }
        return A04.contains(C24750yX.A04(scheme));
    }

    public static final boolean A05(Uri uri) {
        C24750yX.A0G(uri, 0);
        String host = uri.getHost();
        return (host == null || host.length() == 0 || !A03.contains(host)) ? false : true;
    }

    public static final boolean A06(Uri uri) {
        String host;
        return (uri == null || (host = uri.getHost()) == null || C24750yX.A0W("our.intern.", 1, host) || !AbstractC44810L6p.A1a(".facebook.com", host) || !A04(uri)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A07(Uri uri) {
        boolean z;
        boolean z2;
        String path;
        boolean zA1U = AbstractC44811L6q.A1U(uri, "l.instagram.com");
        boolean zA1U2 = AbstractC44811L6q.A1U(uri, "l.threads.com");
        if (!C53A.A03(uri) || uri.getHost() == null) {
            z = false;
        } else {
            String host = uri.getHost();
            C0OO.A00(host);
            Locale locale = Locale.ENGLISH;
            String lowerCase = host.toLowerCase(locale);
            String scheme = uri.getScheme();
            C0OO.A00(scheme);
            String lowerCase2 = scheme.toLowerCase(locale);
            if (lowerCase.equals("instagram.com") || lowerCase.endsWith(AbstractC10760Rg.A0Z(".", "instagram.com"))) {
                z = true;
                if (!lowerCase2.equals("https")) {
                }
            }
        }
        if (!z || (path = uri.getPath()) == null) {
            z2 = false;
        } else {
            boolean zA0W = C24750yX.A0W("/linkshim", 1, path);
            z2 = true;
            if (!zA0W) {
            }
        }
        return zA1U || z2 || C0CU.A06(uri) || zA1U2;
    }

    public static final boolean A08(Uri uri, List list) {
        String encodedPath;
        if (uri == null || !AbstractC12100Xa.A15(A03, uri.getHost()) || (encodedPath = uri.getEncodedPath()) == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (AbstractC18130li.A0V(encodedPath, AnonymousClass001.A0h(it), false)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean A09(String str, String str2) {
        C24750yX.A0G(str, 0);
        int length = str.length() - str2.length();
        return str.endsWith(str2) && (length == 0 || str.codePointAt(length - 1) == 46);
    }
}
