package p000X;

/* renamed from: X.RRt */
/* loaded from: classes10.dex */
public final class RunnableC54894RRt implements Runnable {
    public static final String __redex_internal_original_name = "CompositeHeroPlayer$transitionToNextPlayer$2";
    public final /* synthetic */ C54037Qmk A00;
    public final /* synthetic */ C51383Os8 A01;

    public RunnableC54894RRt(C54037Qmk c54037Qmk, C51383Os8 c51383Os8) {
        this.A01 = c51383Os8;
        this.A00 = c54037Qmk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C51383Os8 c51383Os8 = this.A01;
        C118835ih c118835ih = c51383Os8.A08;
        C118835ih.A0A(c118835ih, "stop", new Object[0]);
        C118835ih.A02(c118835ih.A0F.obtainMessage(37), c118835ih);
        c51383Os8.setAlpha(0.0f);
        C54037Qmk c54037Qmk = this.A00;
        c54037Qmk.A00++;
        c54037Qmk.A06 = false;
        c54037Qmk.A05 = false;
        c54037Qmk.A03 = null;
        c54037Qmk.A04 = null;
        BTS bts = c54037Qmk.A02;
        if (bts != null) {
            c54037Qmk.A06(bts);
            c54037Qmk.A02 = null;
        }
    }
}
