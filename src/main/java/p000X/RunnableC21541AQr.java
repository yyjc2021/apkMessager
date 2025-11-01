package p000X;

/* renamed from: X.AQr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21541AQr implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$onCaptureError$1";
    public final /* synthetic */ C8BY A00;

    public RunnableC21541AQr(C8BY c8by) {
        this.A00 = c8by;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8BY c8by = this.A00;
        ((C8GQ) c8by.A0R.get()).A02(AbstractC10760Rg.A0Z("MessengerWebrtcUiHandler", "_capture_error"));
        c8by.A1W.A0C(true);
        C4GG c4ggA0e = C18N.A0e(C8BY.A06(c8by));
        while (c4ggA0e.hasNext()) {
            C24750yX.A0C(c4ggA0e.next());
        }
    }
}
