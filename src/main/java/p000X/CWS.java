package p000X;

import android.content.Context;

/* loaded from: classes6.dex */
public final class CWS {
    public Object A00;
    public boolean A01;

    public final void A00(CTI cti) {
        if (this.A01) {
            return;
        }
        this.A01 = true;
        CSQ csq = (CSQ) this.A00;
        C24750yX.A0G(csq, 0);
        Context context = cti.A00;
        C93784aG c93784aG = (C93784aG) C273318u.A05(context, 68401);
        C27229Cqy c27229Cqy = cti.A01;
        if (!c27229Cqy.A02 && cti.A02 != null) {
            throw AnonymousClass001.A0O();
        }
        C23061AwO c23061AwOA04 = c93784aG.A04(context);
        c23061AwOA04.A0P(csq.A01);
        c23061AwOA04.A0J(csq.A00);
        c23061AwOA04.A0K(false);
        c23061AwOA04.A0B(new DDE(csq, cti, 11), c27229Cqy.A00);
        Integer num = c27229Cqy.A01;
        if (num != null) {
            DDE.A01(c23061AwOA04, csq, cti, 12, num.intValue());
        }
        c23061AwOA04.A03();
    }
}
