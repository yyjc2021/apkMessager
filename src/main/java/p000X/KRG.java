package p000X;

/* loaded from: classes8.dex */
public final class KRG implements Runnable {
    public static final String __redex_internal_original_name = "GooglePlayServicesLocationUpsellDialogController$1$1";
    public final /* synthetic */ C37808Hxq A00;

    public KRG(C37808Hxq c37808Hxq) {
        this.A00 = c37808Hxq;
    }

    @Override // java.lang.Runnable
    public void run() {
        JXP jxp = this.A00.A00;
        Integer num = jxp.A0A;
        if (num == null || jxp.A09 == null) {
            return;
        }
        JXP.A00(jxp, num);
        jxp.A0A = null;
    }
}
