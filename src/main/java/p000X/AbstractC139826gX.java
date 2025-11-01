package p000X;

import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.6gX */
/* loaded from: classes4.dex */
public abstract class AbstractC139826gX {
    public static final String A00;
    public static final String A01;
    public static final HashSet A02;
    public static final Set A03;

    static {
        String str = C33651cP.A19;
        A01 = AbstractC10760Rg.A0Z(str, "/story");
        A00 = AbstractC10760Rg.A0Z(str, "/injectedSection");
        A03 = new HashSet(AbstractC16250gj.A1E("m.facebook.com", "www.facebook.com"));
        A02 = new HashSet(AbstractC16250gj.A1E("/login", "/login/", "/login.php", "/login.php/"));
    }

    public static final String A00(Uri uri) {
        if (uri == null) {
            return null;
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments != null && pathSegments.size() >= 3 && "videos".equals(pathSegments.get(1))) {
            String strA0w = C18N.A0w(pathSegments, pathSegments.size() - 1);
            if (AbstractC18130li.A04((CharSequence) AbstractC93744aC.A0g(pathSegments, 0), '/', 0) == -1) {
                C24750yX.A0F(strA0w);
                if (new C03L("^\\d+$").A08(strA0w)) {
                    return strA0w;
                }
            }
        }
        return A01(uri);
    }

    public static final String A01(Uri uri) {
        if (uri.isHierarchical()) {
            List<String> pathSegments = uri.getPathSegments();
            String queryParameter = uri.getQueryParameter("v");
            if (queryParameter != null && pathSegments != null && !pathSegments.isEmpty() && C24750yX.areEqual(C18N.A0p(pathSegments), "watch") && new C03L("^\\d+$").A08(queryParameter)) {
                return queryParameter;
            }
        }
        return null;
    }

    @NeverInline
    public static final boolean A02(Uri uri) {
        List<String> pathSegments;
        return uri != null && (pathSegments = uri.getPathSegments()) != null && pathSegments.size() == 2 && "reel".equals(pathSegments.get(0));
    }

    @NeverInline
    public static final boolean A03(Uri uri) {
        return uri != null && C53A.A01(uri) && "e".equals(uri.getQueryParameter("fs")) && A00(uri) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A04(Uri uri) {
        String host;
        String scheme = uri.getScheme();
        if (scheme != null && ((scheme.equals("http") || scheme.equals("https")) && (host = uri.getHost()) != null)) {
            if (!host.equalsIgnoreCase("fbwat.ch")) {
                Locale locale = Locale.ROOT;
                String lowerCase = host.toLowerCase(locale);
                C24750yX.A0C(lowerCase);
                if (lowerCase.endsWith(".fbwat.ch") || host.equalsIgnoreCase("fb.watch")) {
                    String path = uri.getPath();
                    if (path != null && C24750yX.A0W("/", 1, path)) {
                        return true;
                    }
                } else {
                    String lowerCase2 = host.toLowerCase(locale);
                    C24750yX.A0C(lowerCase2);
                    if (lowerCase2.endsWith(".fb.watch")) {
                    }
                }
            }
        }
        return false;
    }

    public static final boolean A05(Uri uri) {
        List<String> pathSegments;
        String queryParameter;
        String queryParameter2;
        if (uri != null) {
            if (!A04(uri)) {
                String string = uri.toString();
                C24750yX.A0C(string);
                String str = A01;
                C24750yX.A0G(str, 1);
                if (!string.startsWith(str) || uri.getQueryParameter("id") == null) {
                    String string2 = uri.toString();
                    C24750yX.A0C(string2);
                    String str2 = A00;
                    C24750yX.A0G(str2, 1);
                    if (string2.startsWith(str2) && uri.getQueryParameter("id") != null) {
                        return true;
                    }
                    if (C53A.A01(uri) && (("e".equals(uri.getQueryParameter("vh")) && (((pathSegments = uri.getPathSegments()) != null && pathSegments.size() == 3 && "posts".equals(pathSegments.get(1))) || A00(uri) != null || ("/story.php".equals(uri.getPath()) && (queryParameter = uri.getQueryParameter("story_fbid")) != null && !AbstractC18130li.A0Q(queryParameter) && (queryParameter2 = uri.getQueryParameter("id")) != null && !AbstractC18130li.A0Q(queryParameter2)))) || A01(uri) != null)) {
                        return true;
                    }
                }
            }
            return true;
        }
        return false;
    }
}
