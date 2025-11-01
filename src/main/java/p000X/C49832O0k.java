package p000X;

import com.facebook.mantle.messenger.voltronmanager.MantleVoltronManager;
import com.facebook.rtc.fbwebrtc.pytorchmodelloader.MLowDnnConfigVoltronManager;
import com.facebook.voltron.p117ui.impl.AppModuleDownloadActivity2;

/* renamed from: X.O0k */
/* loaded from: classes9.dex */
public final class C49832O0k implements InterfaceC75983eJ {

    /* renamed from: $t */
    public final int f2966$t;
    public final Object A00;

    public C49832O0k(Object obj, int i) {
        this.f2966$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC75983eJ
    public final void Bwb(C60942pY c60942pY) {
        C60962pa c60962paA0U;
        C60962pa c60962paA0U2;
        AppModuleDownloadActivity2 appModuleDownloadActivity2;
        String string;
        String strA00;
        short s;
        C60962pa c60962paA0U3;
        switch (this.f2966$t) {
            case 0:
                C24750yX.A0G(c60942pY, 0);
                MantleVoltronManager mantleVoltronManager = (MantleVoltronManager) this.A00;
                boolean z = false;
                if (c60942pY.A09() && c60942pY.A04() != null && (c60962paA0U = AbstractC44810L6p.A0U(c60942pY)) != null && c60962paA0U.A04) {
                    try {
                        C20050pB.loadLibrary("dynamic_executorch", 16);
                        z = true;
                    } catch (Throwable unused) {
                    }
                }
                mantleVoltronManager.isAvailable = z;
                break;
            case 1:
                if (c60942pY.A09() && c60942pY.A04() != null && AbstractC44810L6p.A0U(c60942pY).A04) {
                    ((C48352Mzq) this.A00).A00 = true;
                    break;
                }
                break;
            case 2:
                C24750yX.A0G(c60942pY, 0);
                MLowDnnConfigVoltronManager mLowDnnConfigVoltronManager = (MLowDnnConfigVoltronManager) this.A00;
                boolean z2 = false;
                if (!c60942pY.A09() || c60942pY.A04() == null || (c60962paA0U2 = AbstractC44810L6p.A0U(c60942pY)) == null || !c60962paA0U2.A04) {
                    AbstractC103564sq.A02(MLowDnnConfigVoltronManager.TAG, "Voltron module MLowDnnConfig load failed", new Object[0]);
                } else {
                    try {
                        C20050pB.loadLibrary("mlow_dnn_config", 16);
                        AbstractC103564sq.A02(MLowDnnConfigVoltronManager.TAG, "Voltron module MLowDnnConfig load success", new Object[0]);
                        z2 = true;
                    } catch (UnsatisfiedLinkError e) {
                        AbstractC103564sq.A02(MLowDnnConfigVoltronManager.TAG, AbstractC10760Rg.A1C("MLowDnnConfig load failed: ", e), new Object[0]);
                    }
                }
                mLowDnnConfigVoltronManager._isAvailable = z2;
                break;
            default:
                C24750yX.A0G(c60942pY, 0);
                if (c60942pY.A09() && (c60962paA0U3 = AbstractC44810L6p.A0U(c60942pY)) != null && c60962paA0U3.A04) {
                    appModuleDownloadActivity2 = (AppModuleDownloadActivity2) this.A00;
                    strA00 = null;
                    s = 2;
                } else {
                    Exception excA03 = c60942pY.A03();
                    String strA002 = AbstractC76793hO.A00(262);
                    if (excA03 != null) {
                        C18960nH.A0Q(strA002, excA03, "Failure to download");
                        appModuleDownloadActivity2 = (AppModuleDownloadActivity2) this.A00;
                        string = excA03.toString();
                    } else {
                        C18960nH.A0E(strA002, "Failure to download");
                        appModuleDownloadActivity2 = (AppModuleDownloadActivity2) this.A00;
                        string = "Failed, no exception";
                    }
                    appModuleDownloadActivity2.A03 = string;
                    strA00 = AbstractC76793hO.A00(372);
                    s = 3;
                }
                AppModuleDownloadActivity2.A1A(appModuleDownloadActivity2, strA00, s);
                break;
        }
    }
}
