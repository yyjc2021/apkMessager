package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6tL */
/* loaded from: classes4.dex */
public final class C146906tL {
    public volatile Object A00 = null;

    @NeverInline
    public static C60X A00(C146906tL c146906tL, Object obj) {
        C60X c60x = (C60X) c146906tL.A00;
        C24750yX.A0G(obj, 0);
        return c60x;
    }

    @NeverInline
    public static void A01(C146906tL c146906tL, boolean z) {
        c146906tL.A00 = Boolean.valueOf(z);
    }

    public final Object A02() {
        Object obj = this.A00;
        if (obj != null) {
            return obj;
        }
        throw AnonymousClass001.A0R("value should not be null");
    }
}
