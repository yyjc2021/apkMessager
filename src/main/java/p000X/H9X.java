package p000X;

/* loaded from: classes7.dex */
public final class H9X implements Runnable {
    public static final String __redex_internal_original_name = "UnifiedLoggingDwellEndTrigger$2";
    public final /* synthetic */ EFF A00;

    public H9X(EFF eff) {
        this.A00 = eff;
    }

    @Override // java.lang.Runnable
    public void run() {
        C5TY c5ty = this.A00.A02;
        if (c5ty != null) {
            C5TV c5tv = c5ty.A00;
            C0M4 c0m4 = c5tv.A0E;
            if (((C5UK) c0m4.get()).A0I != null) {
                ((C5UK) c0m4.get()).A0A();
                EFF eff = (EFF) c5tv.A0F.get();
                AbstractC93734aB.A0I(eff.A08).removeCallbacks(eff.A09);
            }
        }
    }
}
