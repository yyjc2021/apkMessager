package p000X;

import android.app.job.JobParameters;
import com.facebook.smartcapture.download.FbVoltronAndNmlModulesDownloader;
import com.facebook.voltron.download.scheduledinstaller.OxygenScheduledInstallerJobService;
import java.util.Iterator;

/* renamed from: X.O0n */
/* loaded from: classes9.dex */
public final class C49835O0n implements InterfaceC75983eJ {

    /* renamed from: $t */
    public final int f2967$t;
    public final Object A00;
    public final Object A01;

    public C49835O0n(Object obj, Object obj2, int i) {
        this.f2967$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x00b8  */
    @Override // p000X.InterfaceC75983eJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Bwb(C60942pY c60942pY) {
        boolean z;
        C60962pa c60962paA0U;
        Object obj;
        C0NX c0nx;
        int i;
        String str;
        C60962pa c60962paA0U2;
        String str2;
        C60962pa c60962paA0U3;
        switch (this.f2967$t) {
            case 0:
                C24750yX.A0G(c60942pY, 0);
                if (!c60942pY.A09() || (c60962paA0U = AbstractC44810L6p.A0U(c60942pY)) == null) {
                    z = false;
                } else {
                    boolean z2 = c60962paA0U.A04;
                    z = true;
                    if (!z2) {
                    }
                }
                if (z) {
                    try {
                        C20050pB.loadLibrary("torch-code-gen", 16);
                        C20050pB.loadLibrary("pytorch_jni_lite", 16);
                        Iterator itA10 = AbstractC22353AkE.A10(this.A00);
                        while (itA10.hasNext()) {
                            C20050pB.loadLibraryUnsafe(AnonymousClass001.A0h(itA10), 16);
                        }
                    } catch (Throwable th) {
                        C18960nH.A0I("PytorchVoltronModuleLoader", "Loading PyTorch voltron module failed", th);
                        ECF.A1Z(this.A01, false);
                    }
                } else {
                    ECF.A1Z(this.A01, false);
                }
                ECG.A1S((AbstractC62992t9) this.A01, true);
                return;
            case 1:
                C24750yX.A0G(c60942pY, 0);
                obj = null;
                if (!c60942pY.A09() || (c60962paA0U2 = AbstractC44810L6p.A0U(c60942pY)) == null || !c60962paA0U2.A04) {
                    C18960nH.A0E("FbVoltronAndNmlModulesDownloader", "Failed to download CreditCardScanner via Voltron");
                    c0nx = ((FbVoltronAndNmlModulesDownloader) this.A01).A01;
                    if (c0nx != null) {
                        i = 33888356;
                        str = "download_cc_detector_binary";
                        c0nx.ACl(str, i).report();
                        ((InterfaceC55811Rq6) this.A00).C1b();
                        return;
                    }
                    str2 = "unexpectedEventReporter";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                ((InterfaceC55811Rq6) this.A00).C1m(obj);
                return;
            case 2:
                C24750yX.A0G(c60942pY, 0);
                obj = null;
                if (!c60942pY.A09() || (c60962paA0U3 = AbstractC44810L6p.A0U(c60942pY)) == null || !c60962paA0U3.A04) {
                    C18960nH.A0E("FbVoltronAndNmlModulesDownloader", "Failed to download ID Detector via Voltron");
                    c0nx = ((FbVoltronAndNmlModulesDownloader) this.A01).A01;
                    if (c0nx != null) {
                        i = 33888356;
                        str = "download_id_detector_binary";
                        c0nx.ACl(str, i).report();
                        ((InterfaceC55811Rq6) this.A00).C1b();
                        return;
                    }
                    str2 = "unexpectedEventReporter";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                ((InterfaceC55811Rq6) this.A00).C1m(obj);
                return;
            default:
                OxygenScheduledInstallerJobService oxygenScheduledInstallerJobService = (OxygenScheduledInstallerJobService) this.A01;
                JobParameters jobParameters = (JobParameters) this.A00;
                C056302e c056302e = oxygenScheduledInstallerJobService.A01;
                if (c056302e != null) {
                    oxygenScheduledInstallerJobService.jobFinished(jobParameters, OxygenScheduledInstallerJobService.A00(c056302e, oxygenScheduledInstallerJobService).isEmpty() ? false : true);
                    return;
                } else {
                    str2 = "lightSharedPreferencesFactory";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
        }
    }
}
