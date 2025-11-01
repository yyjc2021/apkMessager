package p000X;

import android.os.Bundle;
import com.facebook.oxygen.sdk.app.installapi.contract.OxInstallSdkException;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;

/* renamed from: X.CDm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC25800CDm extends DU2 implements EC2 {
    @Override // p000X.E8U
    public void DG2() {
        final CVB cvb = this.A00.A04;
        cvb.A04.A01(new Runnable() { // from class: X.DeY
            public static final String __redex_internal_original_name = "OxInstallApiWrapper$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() throws OxInstallSdkException {
                CVB cvb2 = cvb;
                D9l d9l = cvb2.A03.A03;
                if (E8U.class.isInstance(d9l.A02.A00)) {
                    try {
                        D4v d4v = cvb2.A00;
                        String strA00 = cvb2.A03.A02.A02.A00();
                        try {
                            try {
                                Bundle bundleA0G = C18N.A0G();
                                bundleA0G.putString("package_name", strA00);
                                D4v.A00(bundleA0G, d4v, "cancel");
                            } catch (IllegalArgumentException | UnsupportedOperationException e) {
                            } catch (Exception e2) {
                            }
                        } catch (OxInstallSdkException e3) {
                            throw e3;
                        } catch (IllegalStateException e4) {
                            throw new OxInstallSdkException(ErrorType.UNKNOWN, e4);
                        }
                    } catch (OxInstallSdkException e5) {
                        cvb2.A02.softReport("OxygenInstallSDK_UNEXPECTED_CANCEL_EXCEPTION", e5);
                        D9l.A02(d9l, D9l.A00(e5, d9l));
                    }
                }
            }
        });
    }
}
