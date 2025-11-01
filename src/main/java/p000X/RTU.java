package p000X;

import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RTU implements Runnable {
    public static final String __redex_internal_original_name = "IgluDynamicMediaGraph$addTrack$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ P31 A01;
    public final /* synthetic */ String A02;

    public RTU(P31 p31, String str, int i) {
        this.A01 = p31;
        this.A02 = str;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QPm qPm = this.A01.A05;
        String str = this.A02;
        int i = this.A00;
        C53912QiU c53912QiU = qPm.A01;
        C52869Pup c52869PupA00 = C53912QiU.A00(c53912QiU, str);
        int i2 = c52869PupA00 != null ? c52869PupA00.A01 : i + 1;
        R71 r71 = new R71(false, true);
        QFQ qfq = new QFQ();
        qfq.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r71.A01 = qfq;
        r71.A05.A04 = c53912QiU.A09;
        HashMap map = c53912QiU.A07;
        C52869Pup c52869Pup = (C52869Pup) map.get(str);
        if (c52869Pup != null) {
            c52869Pup.A03 = r71;
            c52869Pup.A00 = 1;
        } else {
            QFP qfp = c53912QiU.A04;
            C24750yX.A0G(qfp, 1);
            C54356R2d c54356R2d = new C54356R2d();
            c54356R2d.A00 = qfp;
            c54356R2d.A01 = AnonymousClass001.A0w();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52869Pup = new C52869Pup();
            c52869Pup.A04 = str;
            c52869Pup.A03 = r71;
            c52869Pup.A00 = 1;
            c52869Pup.A01 = i2;
            c52869Pup.A02 = c54356R2d;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        c53912QiU.A06.A01(c52869Pup.A02);
        String str2 = c52869Pup.A04;
        map.put(str2, c52869Pup);
        String str3 = (String) c53912QiU.A08.get(str2);
        if (str3 != null) {
            R71 r71A04 = c53912QiU.A04(str3);
            if (r71A04 != null) {
                r71A04.A03(c52869Pup.A03, c52869Pup.A01);
            }
        } else {
            C53912QiU.A02(c52869Pup, c53912QiU);
        }
        c53912QiU.A05.A00();
    }
}
