package p000X;

import android.net.Uri;
import android.text.TextUtils;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: X.0CU, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0CU {
    public static final C17340kF A00;
    public static final ThreadLocal A01;
    public static final Set A02;
    public static final Pattern A03 = Pattern.compile("^(z-.*)?(origincache.*|cdn).fbsbx.com$");

    public static boolean A03(Uri uri) {
        String host;
        if (uri == null || (host = uri.getHost()) == null || !A05(uri)) {
            return false;
        }
        return (host.endsWith(".facebook.com") || host.equals("facebook.com") || host.equals("fb.me")) && !host.startsWith("our.intern.");
    }

    static {
        HashSet hashSet = new HashSet(6);
        Collections.addAll(hashSet, "__gda__", "oh", "oe", "hdnea", "logcdn", "efg");
        A02 = Collections.unmodifiableSet(hashSet);
        A00 = new C17340kF(100);
        A01 = new ThreadLocal();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri A00(Uri uri) {
        String[] strArr;
        int i;
        C0CT.A01(68719476736L, "FacebookUriUtil#getNormalizedUriForCache", -11678734);
        C17340kF c17340kF = A00;
        Uri uriBuild = (Uri) c17340kF.A03(uri);
        if (uriBuild != null) {
            i = -1705242903;
        } else {
            uriBuild = uri;
            C0CT.A01(68719476736L, "FacebookUriUtil#normalizeUriForCache", 1441745691);
            if (A07(uri)) {
                C0CT.A00(68719476736L, 374264106);
                C0CT.A01(68719476736L, "FacebookUriUtil#doNormalize", -472146355);
                String encodedQuery = uri.getEncodedQuery();
                String string = null;
                if (encodedQuery != null) {
                    ArrayList arrayList = new ArrayList();
                    int length = encodedQuery.length();
                    int i2 = 0;
                    do {
                        int iIndexOf = encodedQuery.indexOf(38, i2);
                        if (iIndexOf == -1) {
                            iIndexOf = length;
                        }
                        int iIndexOf2 = encodedQuery.indexOf(61, i2);
                        if (iIndexOf2 > iIndexOf || iIndexOf2 == -1) {
                            iIndexOf2 = iIndexOf;
                        }
                        String strSubstring = encodedQuery.substring(i2, iIndexOf2);
                        if (!strSubstring.startsWith("_nc_") && !A02.contains(strSubstring)) {
                            arrayList.add(Uri.decode(strSubstring));
                        }
                        i2 = iIndexOf + 1;
                    } while (i2 < length);
                    if (arrayList.isEmpty()) {
                        strArr = null;
                    } else {
                        strArr = (String[]) arrayList.toArray(new String[0]);
                        Arrays.sort(strArr);
                    }
                    String encodedUserInfo = uri.getEncodedUserInfo();
                    int port = uri.getPort();
                    String string2 = "fbcdn.net";
                    if (encodedUserInfo != null || port != -1) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        if (encodedUserInfo != null) {
                            sbA0k.append(encodedUserInfo);
                            sbA0k.append('@');
                        }
                        sbA0k.append("fbcdn.net");
                        if (port != -1) {
                            sbA0k.append(':');
                            sbA0k.append(port);
                        }
                        string2 = sbA0k.toString();
                    }
                    String encodedPath = uri.getEncodedPath();
                    if (encodedPath != null && !encodedPath.isEmpty()) {
                        int iIndexOf3 = encodedPath.indexOf("/h");
                        if (iIndexOf3 == -1) {
                            string = encodedPath.substring(1);
                        } else {
                            int iIndexOf4 = iIndexOf3 == 0 ? 1 + encodedPath.indexOf(47, 2) : 1;
                            ThreadLocal threadLocal = A01;
                            StringBuilder sb = (StringBuilder) threadLocal.get();
                            if (sb == null) {
                                sb = new StringBuilder();
                                threadLocal.set(sb);
                            }
                            sb.setLength(0);
                            while (true) {
                                if (iIndexOf4 < 0) {
                                    break;
                                }
                                int iIndexOf5 = encodedPath.indexOf("/h", iIndexOf4);
                                if (iIndexOf5 == -1) {
                                    sb.append((CharSequence) encodedPath, iIndexOf4, encodedPath.length());
                                    break;
                                }
                                sb.append((CharSequence) encodedPath, iIndexOf4, iIndexOf5);
                                iIndexOf4 = encodedPath.indexOf(47, iIndexOf5 + 1);
                            }
                            string = sb.toString();
                        }
                    }
                    Uri.Builder builderEncodedAuthority = new Uri.Builder().scheme(uri.getScheme()).encodedAuthority(string2);
                    if (string != null) {
                        builderEncodedAuthority.appendEncodedPath(string);
                    }
                    if (strArr != null) {
                        for (String str : strArr) {
                            builderEncodedAuthority.appendQueryParameter(str, uri.getQueryParameter(str));
                        }
                    }
                    builderEncodedAuthority.fragment(uri.getFragment());
                    C0CT.A00(68719476736L, -303687933);
                    uriBuild = builderEncodedAuthority.build();
                }
            } else {
                C0CT.A00(68719476736L, 1570166487);
            }
            c17340kF.A05(uri, uriBuild);
            i = -163899663;
        }
        C0CT.A00(68719476736L, i);
        return uriBuild;
    }

    public static boolean A02(Uri uri) {
        String queryParameter;
        String host;
        long j = (uri == null || !(A04(uri) || (A05(uri) && (host = uri.getHost()) != null && A03.matcher(host).matches())) || (queryParameter = uri.getQueryParameter("oe")) == null) ? -1L : Long.parseLong(queryParameter, 16) * 1000;
        return j != -1 && j < System.currentTimeMillis();
    }

    public static boolean A05(Uri uri) {
        if (uri != null) {
            return "http".equalsIgnoreCase(uri.getScheme()) || "https".equalsIgnoreCase(uri.getScheme());
        }
        return false;
    }

    public static Uri A01(Uri uri) {
        while (A06(uri)) {
            String queryParameter = uri.getQueryParameter("u");
            if (TextUtils.isEmpty(queryParameter)) {
                break;
            }
            uri = C0C4.A03(new AnonymousClass154(), queryParameter, true);
        }
        return uri;
    }

    public static boolean A04(Uri uri) {
        String host;
        return A05(uri) && (host = uri.getHost()) != null && (host.endsWith(".fbcdn.net") || host.endsWith(".cdninstagram.com") || (host.endsWith(".akamaihd.net") && (host.startsWith("fbcdn-") || host.startsWith("fbstatic-") || host.startsWith("fbexternal-") || host.startsWith("fb-"))));
    }

    @NeverInline
    public static boolean A06(Uri uri) {
        return A03(uri) && uri.getPath().equals("/l.php");
    }

    public static boolean A07(Uri uri) {
        if (!A05(uri)) {
            return false;
        }
        String host = uri.getHost();
        return (host.endsWith(".net") && (!host.contains(".fbcdn.") ? !(host.endsWith(".akamaihd.net") && (host.startsWith("fbcdn-") || host.startsWith("fb-"))) : !(host.contains("sonar.") ^ true))) || host.endsWith(".cdninstagram.com");
    }
}
