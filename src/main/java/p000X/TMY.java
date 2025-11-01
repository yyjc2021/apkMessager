package p000X;

import com.facebook.neko.directinstall.installer.DirectInstallDownloadEvent;
import com.google.common.collect.HashBiMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMY {
    public final /* synthetic */ TN5 A00;

    public TMY(TN5 tn5) {
        this.A00 = tn5;
    }

    public static void A00(SUS sus, TMY tmy, double d) {
        Double dValueOf = Double.valueOf(d);
        DirectInstallDownloadEvent directInstallDownloadEvent = new DirectInstallDownloadEvent();
        directInstallDownloadEvent.A01 = sus;
        directInstallDownloadEvent.A02 = dValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        tmy.A02(directInstallDownloadEvent);
    }

    public /* synthetic */ void A01(SUS sus) {
        DirectInstallDownloadEvent directInstallDownloadEvent = new DirectInstallDownloadEvent();
        directInstallDownloadEvent.A01 = sus;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A02(directInstallDownloadEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A02(DirectInstallDownloadEvent directInstallDownloadEvent) {
        int iIntValue;
        double dDoubleValue;
        int iIntValue2;
        TN5 tn5 = this.A00;
        HashBiMap hashBiMap = TN5.A08;
        synchronized (tn5.A03) {
            SHV shv = tn5.A02;
            iIntValue = shv.A02;
            dDoubleValue = shv.A00;
            iIntValue2 = shv.A01;
            Integer num = (Integer) TN5.A08.get(directInstallDownloadEvent.A01);
            if (num != null) {
                iIntValue = num.intValue();
            }
            Double d = directInstallDownloadEvent.A02;
            if (d != null) {
                dDoubleValue = d.doubleValue();
            }
            SUG sug = directInstallDownloadEvent.A00;
            if (sug != null) {
                Integer num2 = (Integer) TN5.A07.get(sug);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                    dDoubleValue = 0.0d;
                }
            } else {
                iIntValue2 = 0;
            }
        }
        TN5.A00(tn5, dDoubleValue, iIntValue, iIntValue2);
    }
}
