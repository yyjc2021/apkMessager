package p000X;

/* loaded from: classes6.dex */
public final class DQK implements InterfaceC36308HNj {

    /* renamed from: $t */
    public final int f1273$t;
    public final Object A00;

    public DQK(Object obj, int i) {
        this.f1273$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36308HNj
    public final void DJE() {
        if (2 - this.f1273$t != 0) {
            ((AbstractC25831CFz) this.A00).A1d();
        } else {
            final C30605EVv c30605EVv = (C30605EVv) this.A00;
            c30605EVv.A03.A06(new Runnable() { // from class: X.DeN
                public static final String __redex_internal_original_name = "MessengerMeLithoPreferenceFragment$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C30605EVv.A03(c30605EVv);
                }
            });
        }
    }
}
