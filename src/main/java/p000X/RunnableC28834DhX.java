package p000X;

import android.os.Bundle;
import com.facebook.oxygen.sdk.app.installapi.contract.OxInstallSdkException;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;

/* renamed from: X.DhX */
/* loaded from: classes6.dex */
public final /* synthetic */ class RunnableC28834DhX implements Runnable {
    public static final String __redex_internal_original_name = "OxInstallApiWrapper$$ExternalSyntheticLambda3";
    public final /* synthetic */ C34415GQg A00;
    public final /* synthetic */ CVB A01;
    public final /* synthetic */ boolean A02;

    public /* synthetic */ RunnableC28834DhX(C34415GQg c34415GQg, CVB cvb, boolean z) {
        this.A01 = cvb;
        this.A02 = z;
        this.A00 = c34415GQg;
    }

    @Override // java.lang.Runnable
    public final void run() throws OxInstallSdkException {
        CVB cvb = this.A01;
        boolean z = this.A02;
        C34415GQg c34415GQg = this.A00;
        D9l d9l = cvb.A03.A03;
        if (InterfaceC30054E6r.class.isInstance(d9l.A02.A00)) {
            if (d9l.A02.A00 instanceof EC6) {
                d9l.A04.A01(!r2.A01.isEmpty());
            }
            try {
                D4v d4v = cvb.A00;
                String strA00 = cvb.A03.A02.A02.A00();
                try {
                    try {
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putString("package_name", strA00);
                        bundleA0G.putBoolean("allow_download_over_metered_network", z);
                        bundleA0G.putBundle("utm", c34415GQg.A02());
                        D4v.A00(bundleA0G, d4v, "install");
                    } catch (IllegalArgumentException | UnsupportedOperationException e) {
                    } catch (Exception e2) {
                    }
                } catch (OxInstallSdkException e3) {
                    throw e3;
                } catch (IllegalStateException e4) {
                    throw new OxInstallSdkException(ErrorType.UNKNOWN, e4);
                }
            } catch (OxInstallSdkException e5) {
                cvb.A02.softReport("OxygenInstallSDK_UNEXPECTED_INSTALL_EXCEPTION", e5);
                D9l.A02(d9l, D9l.A00(e5, d9l));
            }
        }
    }
}
