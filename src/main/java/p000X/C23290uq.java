package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.Map;

/* renamed from: X.0uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C23290uq {
    public final Map A02 = AnonymousClass001.A0w();
    public int A00 = 5;
    public int A01 = 30;

    @NeverInline
    public C23290uq() {
    }

    public static String A00(File file, String str) {
        String str2;
        StringBuilder sbA0k;
        String name = file.getName();
        if (name.contains("_anr")) {
            sbA0k = AnonymousClass001.A0k();
            str2 = "anr_";
        } else {
            str2 = "soft_error";
            if (!name.contains("soft_error")) {
                return str;
            }
            sbA0k = AnonymousClass001.A0k();
        }
        sbA0k.append(str2);
        return AnonymousClass001.A0e(str, sbA0k);
    }
}
