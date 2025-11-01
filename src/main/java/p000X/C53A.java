package p000X;

import android.net.Uri;
import com.mapbox.mapboxsdk.BuildConfig;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.53A, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C53A {
    public static final Set A00;
    public static final Set A01;
    public static final Set A02;

    static {
        HashSet hashSet = new HashSet();
        A01 = hashSet;
        hashSet.add("dev");
        hashSet.add("intern");
        hashSet.add("alpha");
        hashSet.add("beta");
        hashSet.add("latest");
        hashSet.add(BuildConfig.KEYSTORE_TYPE);
        HashSet hashSet2 = new HashSet();
        A00 = hashSet2;
        hashSet2.add("app");
        hashSet2.add("developers");
        hashSet2.add("partners");
        HashSet hashSet3 = new HashSet();
        A02 = hashSet3;
        hashSet3.add("our");
        hashSet3.add("tools");
        hashSet3.add("fiddle");
        hashSet3.add("interngraph");
    }

    public C53A(int i) {
    }

    public static boolean A00(Uri uri) {
        boolean z;
        String lowerCase = null;
        if (uri != null && A03(uri) && uri.getHost() != null) {
            String host = uri.getHost();
            if (host != null) {
                lowerCase = host.toLowerCase(Locale.ENGLISH);
                String scheme = uri.getScheme();
                if (scheme != null) {
                    z = true;
                } else {
                    C0OO.A00(scheme);
                }
            } else {
                C0OO.A00(host);
            }
            throw C0RU.createAndThrow();
        }
        z = false;
        if (z) {
            return ((!lowerCase.equals("fbcdn.net") && !lowerCase.endsWith(AbstractC10760Rg.A0Z(".", "fbcdn.net"))) || lowerCase.startsWith("sbx.") || lowerCase.startsWith("s-sbx.") || lowerCase.startsWith("attachments.")) ? false : true;
        }
        return false;
    }

    public static boolean A01(Uri uri) {
        if (uri == null || !A03(uri) || uri.getHost() == null) {
            return false;
        }
        String host = uri.getHost();
        if (host != null) {
            String lowerCase = host.toLowerCase(Locale.ENGLISH);
            String scheme = uri.getScheme();
            if (scheme != null) {
                return lowerCase.equals("facebook.com") || lowerCase.endsWith(AbstractC10760Rg.A0Z(".", "facebook.com"));
            }
            C0OO.A00(scheme);
        } else {
            C0OO.A00(host);
        }
        throw C0RU.createAndThrow();
    }

    public static boolean A02(Uri uri) {
        boolean z;
        String fragment;
        Uri uriBuild;
        String lowerCase = null;
        String lowerCase2 = null;
        Uri uri2 = uri;
        if (uri == null || !A03(uri) || uri.getHost() == null) {
            uri2 = null;
            z = false;
        } else {
            String host = uri.getHost();
            C0OO.A00(host);
            Locale locale = Locale.ENGLISH;
            lowerCase = host.toLowerCase(locale);
            String scheme = uri.getScheme();
            C0OO.A00(scheme);
            lowerCase2 = scheme.toLowerCase(locale);
            z = true;
        }
        if (!z || (!(lowerCase.equals("facebook.com") || lowerCase.endsWith(AbstractC10760Rg.A0Z(".", "facebook.com"))) || !lowerCase2.equals("https") || lowerCase.startsWith("apps") || (!uri2.getPathSegments().isEmpty() && C18N.A0w(uri2.getPathSegments(), 0).equalsIgnoreCase("apps")))) {
            return false;
        }
        if (uri == null || !A01(uri) || (fragment = uri.getFragment()) == null || !fragment.startsWith("!/") || (uriBuild = new Uri.Builder().scheme(uri.getScheme()).authority(uri.getHost()).path(fragment.substring(1)).build()) == null || uriBuild.equals(uri)) {
            return true;
        }
        return A02(uriBuild);
    }

    public static boolean A03(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null) {
            return scheme.equalsIgnoreCase("http") || scheme.equalsIgnoreCase("https");
        }
        return false;
    }

    public static boolean A04(Uri uri) {
        return uri != null && A01(uri) && GST.A04(uri);
    }

    public C53A() {
    }
}
