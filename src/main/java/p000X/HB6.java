package p000X;

import android.content.Context;

/* loaded from: classes7.dex */
public final class HB6 implements Runnable {
    public static final String __redex_internal_original_name = "SendButtonStateEnvironmentImpl$scheduleMessageSend$1";
    public final /* synthetic */ C35496GtL A00;

    public HB6(C35496GtL c35496GtL) {
        this.A00 = c35496GtL;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C35496GtL c35496GtL = this.A00;
        Context context = c35496GtL.A0G.getContext();
        if (context != null) {
            C273418w.A0G(c35496GtL.A02);
            C23061AwO c23061AwOA0U = AbstractC22361AkM.A0U(context, c35496GtL.A09);
            c23061AwOA0U.A0M(2132019781);
            c23061AwOA0U.A05(2132019778);
            c23061AwOA0U.A09(null);
            c23061AwOA0U.A0K(false);
            c23061AwOA0U.A03();
        }
    }
}
