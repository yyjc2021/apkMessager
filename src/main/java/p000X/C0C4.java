package p000X;

import android.net.Uri;
import android.util.LruCache;
import java.net.URI;
import java.net.URISyntaxException;

/* renamed from: X.0C4 */
/* loaded from: classes.dex */
public abstract class C0C4 {
    public static final InterfaceC09820Mv A01 = new C0C7();
    public static final LruCache A00 = new LruCache(20);

    public static Uri A01(AnonymousClass119 anonymousClass119, String str) {
        return A03(anonymousClass119, str, false);
    }

    public static Uri A02(AnonymousClass119 anonymousClass119, String str) {
        return A03(anonymousClass119, str, true);
    }

    public static Uri A03(AnonymousClass119 anonymousClass119, String str, boolean z) {
        if (str == null) {
            throw AnonymousClass001.A0L("Url string is null");
        }
        if (anonymousClass119 == null) {
            throw AnonymousClass001.A0L("reporter is null");
        }
        try {
            return A04(str);
        } catch (SecurityException e) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Parse uri <sanitized \"");
            sbA0k.append(A01.CtX(str));
            sbA0k.append("\"> failed. Fail open: ");
            sbA0k.append(z);
            anonymousClass119.CqP("UriParser", sbA0k.toString(), e);
            if (z) {
                return Uri.parse(str);
            }
            return null;
        }
    }

    public static boolean A09(String str, String str2) {
        return (str == null || str.equals("")) ? str2 == null || str2.equals("") : str.equals(str2);
    }

    public static Uri A00(Uri.Builder builder, String str, URI uri) {
        Uri uriBuild = builder.scheme(str).encodedAuthority(uri.getRawAuthority()).encodedPath(uri.getRawPath()).encodedQuery(uri.getRawQuery()).encodedFragment(uri.getRawFragment()).build();
        A07(uriBuild, uri, false);
        return uriBuild;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x00df, code lost:
    
        if (r1.contains("_") != false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x002b A[PHI: r4
      0x002b: PHI (r4v3 boolean) = (r4v0 boolean), (r4v4 boolean) binds: [B:59:0x0017, B:61:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri A04(String str) {
        boolean zMatches;
        URI uri;
        boolean z;
        Uri uri2 = Uri.parse(str);
        String scheme = uri2.getScheme();
        boolean z2 = true;
        if (scheme == null || scheme.isEmpty()) {
            zMatches = true;
        } else if (scheme.length() <= 30) {
            z2 = false;
            Boolean bool = (Boolean) A00.get(scheme);
            if (bool != null) {
                zMatches = bool.booleanValue();
            } else {
                zMatches = scheme.matches("([a-zA-Z][a-zA-Z0-9+.-]*)?");
                if (!z2) {
                    A00.put(scheme, Boolean.valueOf(zMatches));
                }
            }
        }
        try {
            if (!zMatches) {
                URI uri3 = new URI(str);
                boolean zIsOpaque = uri3.isOpaque();
                Uri.Builder builder = new Uri.Builder();
                String scheme2 = uri3.getScheme();
                if (!zIsOpaque) {
                    return A00(builder, scheme2, uri3);
                }
                Uri uriBuild = builder.scheme(scheme2).encodedOpaquePart(uri3.getRawSchemeSpecificPart()).encodedFragment(uri3.getRawFragment()).build();
                A06(uriBuild, str, uri3);
                return uriBuild;
            }
            if (uri2.isOpaque()) {
                A06(uri2, str, new URI(uri2.getScheme(), uri2.getSchemeSpecificPart(), uri2.getFragment()));
                return uri2;
            }
            try {
                try {
                    uri = new URI(uri2.getScheme(), uri2.getUserInfo(), uri2.getHost(), uri2.getPort(), uri2.getPath(), uri2.getQuery(), uri2.getFragment());
                } catch (URISyntaxException unused) {
                    uri = new URI(uri2.toString());
                    String host = uri2.getHost();
                    if (uri.getHost() == null && host != null) {
                    }
                    throw AnonymousClass001.A0V(AbstractC10760Rg.A0k("Parsing url <sanitized \"", A01.CtX(str), "\"> caused exception"));
                }
                String host2 = uri2.getHost();
                if (uri.getHost() != null || host2 == null) {
                    z = false;
                } else {
                    z = true;
                    if (!host2.contains("_")) {
                    }
                }
                A07(uri2, uri, z);
                return uri2;
            } catch (URISyntaxException unused2) {
                throw AnonymousClass001.A0V(AbstractC10760Rg.A0k("Parsing url <sanitized \"", A01.CtX(str), "\"> caused exception"));
            }
        } catch (URISyntaxException unused3) {
            throw AnonymousClass001.A0V(AbstractC10760Rg.A0k("Parsing url <sanitized \"", A01.CtX(str), "\"> caused exception"));
        }
    }

    @Deprecated
    public static Uri A05(String str) {
        URI uriCreate = URI.create(str);
        return A00(new Uri.Builder(), uriCreate.getScheme(), uriCreate);
    }

    public static void A06(Uri uri, String str, URI uri2) {
        boolean zA09 = A09(uri2.getScheme(), uri.getScheme());
        boolean zA092 = A09(uri2.getSchemeSpecificPart(), uri.getSchemeSpecificPart());
        if (zA09 && zA092) {
            return;
        }
        String string = uri2.toString();
        InterfaceC09820Mv interfaceC09820Mv = A01;
        throw AnonymousClass001.A0V(AbstractC10760Rg.A15("java uri <sanitized \"", interfaceC09820Mv.CtX(string), "\"> not equal to android uri <sanitized \"", interfaceC09820Mv.CtX(uri.toString()), "\"> from original <sanitized \"", interfaceC09820Mv.CtX(str), "\">"));
    }

    public static void A07(Uri uri, URI uri2, boolean z) {
        boolean zA09 = A09(uri2.getScheme(), uri.getScheme());
        boolean zA092 = A09(uri2.getAuthority(), uri.getAuthority());
        boolean zA093 = A09(uri2.getPath(), uri.getPath());
        if (zA09 && zA092 && zA093) {
            return;
        }
        String strA13 = zA09 ? "" : AbstractC10760Rg.A13("", "javaUri scheme: \"", uri2.getScheme(), "\". androidUri scheme: \"", uri.getScheme(), "\".");
        if (!z && !zA092) {
            strA13 = AbstractC10760Rg.A13(strA13, "javaUri authority: \"", uri2.getAuthority(), "\". androidUri authority: \"", uri.getAuthority(), "\".");
        }
        if (!zA093) {
            strA13 = AbstractC10760Rg.A13(strA13, "javaUri path: \"", uri2.getPath(), "\". androidUri path: \"", uri.getPath(), "\".");
        }
        String string = uri2.toString();
        InterfaceC09820Mv interfaceC09820Mv = A01;
        throw AnonymousClass001.A0V(AbstractC10760Rg.A15("java uri <sanitized \"", interfaceC09820Mv.CtX(string), "\"> not equal to android uri <sanitized \"", interfaceC09820Mv.CtX(uri.toString()), "\">. Debug info ", strA13, "."));
    }

    public static boolean A08(Uri uri, String str) {
        String host = uri.getHost();
        if (host != null) {
            return host.equalsIgnoreCase(str) || host.endsWith(AbstractC10760Rg.A0Z(".", str));
        }
        return false;
    }
}
