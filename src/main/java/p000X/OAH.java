package p000X;

/* loaded from: classes9.dex */
public final class OAH implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteJSBridgeProxy$evaluateJS$3";
    public final /* synthetic */ MXV A00;
    public final /* synthetic */ LVK A01;

    public OAH(MXV mxv, LVK lvk) {
        this.A01 = lvk;
        this.A00 = mxv;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LVK lvk = this.A01;
        String strA00 = this.A00.A00();
        AbstractC93754aD.A1J(strA00);
        LVK.A02(null, lvk, strA00);
    }
}
