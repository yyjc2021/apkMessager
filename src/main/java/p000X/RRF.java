package p000X;

/* loaded from: classes10.dex */
public final class RRF implements Runnable {
    public static final String __redex_internal_original_name = "FaceTrackerWrapper$notifyLoadingStateChanged$1";
    public final /* synthetic */ QQD A00;
    public final /* synthetic */ Integer A01;

    public RRF(QQD qqd, Integer num) {
        this.A00 = qqd;
        this.A01 = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QQD qqd = this.A00;
        InterfaceC55915RsI interfaceC55915RsI = (InterfaceC55915RsI) qqd.A07.get();
        if (interfaceC55915RsI != null) {
            try {
                interfaceC55915RsI.CFf(this.A01);
            } catch (Exception e) {
                qqd.A05.logError(AbstractC10760Rg.A0R("Error while notifying selfie capture view of model load state change (ord: ", ')', this.A01.intValue()), e);
            }
        }
        Integer num = this.A01;
        if (num == C0RG.A0N || num == C0RG.A0C) {
            qqd.A0B = false;
        }
    }
}
