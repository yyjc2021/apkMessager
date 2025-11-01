package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.91i */
/* loaded from: classes5.dex */
public final class C1916791i extends AnonymousClass937 {

    /* renamed from: $t */
    public final int f625$t;
    public final Object A00;

    @NeverInline
    public C1916791i(Object obj, int i) {
        this.f625$t = i;
        this.A00 = obj;
    }

    public final void A00() {
        float fMax;
        C8GH c8gh = (C8GH) this.A00;
        if (C8GH.A00(c8gh).A0B) {
            float f = C8GH.A00(c8gh).A00;
            fMax = f != 0.0f ? Math.max(0.0f, f) : 0.0f;
            if (C8GH.A00(c8gh).A9Q()) {
                fMax = 1.0f - fMax;
            }
        } else {
            fMax = 0.0f;
        }
        C175818Im c175818ImA01 = C8GH.A01(c8gh);
        C0M4 c0m4 = c8gh.A0S.A00;
        c175818ImA01.A01 = (((C8HQ) c0m4.get()).A02 == 4 || ((C8HQ) c0m4.get()).A02 == 3) ? Math.min(1.0f, fMax) : 0.0f;
        C175828In.A00(c175818ImA01, c8gh);
    }
}
