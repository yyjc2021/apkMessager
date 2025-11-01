package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HgL */
/* loaded from: classes8.dex */
public abstract class AbstractC36971HgL {
    public static volatile C36972HgM A00;

    @NeverInline
    public static void A00(C118825ig c118825ig, String str, String str2, Throwable th) {
        A01(c118825ig, str, str2, th, 0, false);
    }

    @NeverInline
    public static void A01(C118825ig c118825ig, String str, String str2, Throwable th, int i, boolean z) {
        if (A00 == null) {
            C28901Gt.A00().CqR(C1HA.A03, str, str2, th, i);
        } else {
            A00.A00(c118825ig, str, str2, th, z);
        }
    }

    public static void A02(String str, String str2) {
        A00(null, str, str2, null);
    }

    @NeverInline
    public static void A03(String str, Throwable th) {
        A00(null, str, "", th);
    }
}
