package p000X;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.0a8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC12480a8 {
    public Integer A00;
    public boolean A01;

    public abstract Boolean A02(Context context);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025 A[PHI: r5
      0x0025: PHI (r5v4 android.net.Uri) = (r5v7 android.net.Uri), (r5v8 android.net.Uri), (r5v9 android.net.Uri), (r5v10 android.net.Uri) binds: [B:3:0x0006, B:10:0x001e, B:5:0x000c, B:7:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Number] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC12480a8 A00(Uri uri) throws NumberFormatException {
        int i;
        String str;
        String queryParameter = uri.getQueryParameter(MDp.__redex_internal_original_name);
        Uri uri2 = uri;
        if (queryParameter != null) {
            try {
                i = Integer.parseInt(queryParameter);
                uri2 = uri;
            } catch (NumberFormatException e) {
                C18960nH.A0H("SecureFileProviderScope", "Invalid scope for direct file access", e);
                uri2 = uri;
            }
            if (i > 0) {
                uri2 = uri;
                if (i < C0RG.A00(3).length) {
                    uri = C0RG.A00(3)[i];
                } else {
                    List<String> pathSegments = uri2.getPathSegments();
                    if (pathSegments.size() >= 2) {
                        String str2 = pathSegments.get(pathSegments.size() - 2);
                        ?? A00 = C0RG.A00(3);
                        int length = A00.length;
                        for (int i2 = 0; i2 < length; i2++) {
                            uri = A00[i2];
                            switch (uri.intValue()) {
                                case 1:
                                    str = "third_party";
                                    break;
                                case 2:
                                    str = "family";
                                    break;
                                default:
                                    str = "any_app";
                                    break;
                            }
                            if (!str.equals(str2)) {
                            }
                        }
                        uri = C0RG.A00;
                    } else {
                        uri = C0RG.A00;
                    }
                }
            }
        }
        int iIntValue = uri.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1) {
                return new C12400Yy();
            }
            if (iIntValue == 2) {
                return new C12410Yz();
            }
        }
        return new C0Zy();
    }

    public File A01(Context context, C0XS c0xs, String str, String str2) {
        String str3;
        C12190Xj c12190XjA01 = C12190Xj.A01(context);
        if (c0xs == null) {
            c0xs = C0XS.A03;
        }
        C0QH c0qhA03 = C12190Xj.A03(c12190XjA01, c0xs, 0, 0);
        switch (this.A00.intValue()) {
            case 1:
                str3 = "third_party";
                break;
            case 2:
                str3 = "family";
                break;
            default:
                str3 = "any_app";
                break;
        }
        String strA0Z = AbstractC10760Rg.A0Z("__SFP_SCOPE__/", str3);
        if (strA0Z != null && !strA0Z.isEmpty()) {
            HashMap map = c0qhA03.A02;
            if (map.containsKey(strA0Z)) {
                c0qhA03 = (C0QH) map.get(strA0Z);
            } else {
                File fileA0F = AnonymousClass001.A0F(c0qhA03.A01, strA0Z);
                AnonymousClass119 anonymousClass119 = c0qhA03.A00;
                c0qhA03 = new C0QH();
                c0qhA03.A02 = AnonymousClass001.A0w();
                c0qhA03.A01 = fileA0F.getCanonicalFile();
                c0qhA03.A00 = anonymousClass119;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                map.put(strA0Z, c0qhA03);
            }
        }
        if (str2 != null && !str2.startsWith(".")) {
            str2 = AbstractC10760Rg.A0Z(".", str2);
        }
        return File.createTempFile(str, str2, c0qhA03.A00());
    }
}
