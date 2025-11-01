package p000X;

import com.facebook.oxygen.sdk.app.installapi.contract.OxInstallSdkException;

/* renamed from: X.DeX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class RunnableC28648DeX implements Runnable {
    public static final String __redex_internal_original_name = "OxInstallApiWrapper$$ExternalSyntheticLambda0";
    public final /* synthetic */ CVB A00;

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        CVB cvb = this.A00;
        while (true) {
            try {
                CUK cuk = cvb.A03.A02;
                if (cuk.A01 == null) {
                    cuk.A01 = cvb.A00.A02(cuk.A02.A00());
                    return;
                }
                return;
            } catch (OxInstallSdkException unused) {
                if (cvb.A05.A01.isShutdown()) {
                    return;
                }
                try {
                    Thread.sleep(cvb.A01.Atm());
                } catch (InterruptedException unused2) {
                    return;
                }
            }
        }
    }
}
