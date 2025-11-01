package p000X;

/* renamed from: X.HBa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36006HBa implements Runnable {
    public static final String __redex_internal_original_name = "ZeroEasyDogfoodConfigStarter$refreshTokenIfNeeded$1";
    public final /* synthetic */ GBK A00;

    public RunnableC36006HBa(GBK gbk) {
        this.A00 = gbk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GBK gbk = this.A00;
        if (C24750yX.areEqual(gbk.A06, ((C36881iW) C273418w.A0D(gbk.A05)).A06())) {
            return;
        }
        gbk.A02.Cur(AnonymousClass001.A08(C18M.A00(21)).putExtra(AbstractC36434HSp.A00(10), "dogfooding_config_changed"));
    }
}
