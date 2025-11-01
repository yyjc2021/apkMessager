package p000X;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.0Ha, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Ha implements InterfaceC09820Mv {
    public static AnonymousClass089 A00(Uri uri, C0HY c0hy) {
        return new AnonymousClass089(uri.getScheme(), c0hy.A05 ? uri.getEncodedAuthority() : uri.getAuthority(), A01(uri, c0hy), A02(uri, c0hy));
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnonymousClass089 A03(Uri uri, C0HY c0hy) {
        boolean z;
        if (c0hy != null) {
            z = c0hy.A05;
        }
        return new AnonymousClass089(uri.getScheme(), z ? uri.getEncodedAuthority() : uri.getAuthority(), A01(uri, c0hy), A02(uri, c0hy));
    }

    @Override // p000X.InterfaceC09820Mv
    public String CtX(String str) {
        C0HY c0hy = AnonymousClass089.A04;
        try {
            new URI(str);
            return AnonymousClass089.A00(A03(Uri.parse(str), c0hy));
        } catch (NullPointerException | URISyntaxException unused) {
            return AnonymousClass089.A00(A03(Uri.parse(str), c0hy));
        }
    }

    public static String A01(Uri uri, C0HY c0hy) {
        String strGroup;
        if (!TextUtils.isEmpty(uri.getPath())) {
            if (uri.getPath().equals("/")) {
                return "/";
            }
            if (c0hy != null && c0hy.A03) {
                List list = c0hy.A01;
                if (!Collections.unmodifiableList(list).isEmpty()) {
                    String encodedPath = c0hy.A05 ? uri.getEncodedPath() : uri.getPath();
                    if (!TextUtils.isEmpty(encodedPath)) {
                        for (List list2 : Collections.unmodifiableList(list)) {
                            String scheme = uri.getScheme();
                            String authority = uri.getAuthority();
                            if (scheme != null && authority != null) {
                                Matcher matcher = ((Pattern) list2.get(2)).matcher(encodedPath);
                                if (matcher.matches() && ((Pattern) list2.get(0)).matcher(scheme).matches()) {
                                    if (((Pattern) list2.get(1)).matcher(authority).matches()) {
                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                        int iGroupCount = matcher.groupCount();
                                        if (iGroupCount <= 0) {
                                            strGroup = matcher.group(0);
                                        } else {
                                            for (int i = 1; i < iGroupCount; i++) {
                                                sbA0k.append(matcher.group(i));
                                                sbA0k.append(';');
                                            }
                                            strGroup = matcher.group(iGroupCount);
                                        }
                                        return AnonymousClass001.A0e(strGroup, sbA0k);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return "/--sanitized--";
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A02(Uri uri, C0HY c0hy) {
        Set<String> queryParameterNames;
        boolean z;
        String queryParameter;
        String query = uri.getQuery();
        if (TextUtils.isEmpty(query)) {
            return null;
        }
        if (c0hy != null && c0hy.A02) {
            return query;
        }
        try {
            queryParameterNames = uri.getQueryParameterNames();
        } catch (UnsupportedOperationException unused) {
            queryParameterNames = null;
        }
        if (queryParameterNames == null || queryParameterNames.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (c0hy == null || !c0hy.A04) {
            z = false;
        } else {
            z = true;
            if (Collections.unmodifiableList(c0hy.A00).isEmpty()) {
            }
        }
        List listUnmodifiableList = c0hy != null ? Collections.unmodifiableList(c0hy.A00) : Collections.emptyList();
        for (String str : queryParameterNames) {
            if (sb.length() > 0) {
                sb.append('&');
            }
            sb.append(str);
            String strGroup = "=--sanitized--";
            if (z) {
                int i = 0;
                while (true) {
                    if (i < listUnmodifiableList.size()) {
                        List list = (List) listUnmodifiableList.get(i);
                        if (((Pattern) list.get(0)).matcher(str).matches() && (queryParameter = uri.getQueryParameter(str)) != null) {
                            Matcher matcher = ((Pattern) list.get(1)).matcher(queryParameter);
                            if (matcher.matches()) {
                                sb.append('=');
                                int iGroupCount = matcher.groupCount();
                                if (iGroupCount > 0) {
                                    for (int i2 = 1; i2 < iGroupCount; i2++) {
                                        sb.append(matcher.group(i2));
                                        sb.append(';');
                                    }
                                    strGroup = matcher.group(iGroupCount);
                                } else {
                                    strGroup = matcher.group(0);
                                }
                            }
                        }
                        i++;
                    }
                }
            }
            sb.append(strGroup);
        }
        return sb.toString();
    }
}
