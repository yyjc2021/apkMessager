package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CYC {
    public C26083CRb A00;
    public C26129CTa A01;

    public final C46107LqW A00(String str) {
        C46107LqW c46107LqW;
        C24750yX.A0G(str, 0);
        C26129CTa c26129CTa = this.A01;
        if (!c26129CTa.A01.Ba9()) {
            return new C46107LqW(false, AbstractC44809L6o.A00(261), BRY.A02);
        }
        C5GU c5gu = new C5GU(c26129CTa.A02, 470550497);
        c5gu.A00();
        try {
            C26083CRb c26083CRb = this.A00;
            if (c26083CRb == null) {
                A01();
                c26083CRb = this.A00;
                if (c26083CRb == null) {
                    return new C46107LqW(false, "Predictor is null", BRY.A02);
                }
            }
            C46107LqW c46107LqWA00 = c26083CRb.A00.A00(c5gu, str);
            if (c46107LqWA00.A02) {
                Object obj = c46107LqWA00.A00;
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                C0BU c0bu = (C0BU) obj;
                AnonymousClass395[] anonymousClass395ArrValues = AnonymousClass395.values();
                int i = c0bu.A00;
                AnonymousClass395 anonymousClass395 = (i < 0 || i >= anonymousClass395ArrValues.length) ? AnonymousClass395.A1g : anonymousClass395ArrValues[i];
                float fA00 = C18N.A00(c0bu.A01);
                C24750yX.A0G(anonymousClass395, 1);
                BRY bry = new BRY();
                bry.A01 = anonymousClass395;
                bry.A00 = fA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46107LqW = new C46107LqW(true, null, bry);
            } else {
                c46107LqW = new C46107LqW(false, c46107LqWA00.A01, BRY.A02);
            }
            c5gu.A04(c46107LqW.A02, c46107LqW.A01);
            return c46107LqW;
        } catch (Throwable th) {
            c5gu.A04(false, th.getMessage());
            return new C46107LqW(false, th.getMessage(), BRY.A02);
        }
    }

    public final synchronized void A01() {
        C46107LqW c46107LqW;
        C26129CTa c26129CTa = this.A01;
        if (c26129CTa.A01.Ba9() && this.A00 == null) {
            C5GU c5gu = new C5GU(c26129CTa.A02, 1028142044);
            c5gu.A00();
            C46107LqW c46107LqWA00 = Mf4.A00(c26129CTa.A00, C29978E3t.A00(c5gu, c26129CTa, 3));
            if (c46107LqWA00.A02) {
                Object obj = c46107LqWA00.A00;
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                C46948MXp c46948MXp = (C46948MXp) obj;
                C24750yX.A0G(c46948MXp, 1);
                C26083CRb c26083CRb = new C26083CRb();
                c26083CRb.A00 = c46948MXp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c46107LqW = new C46107LqW(true, null, c26083CRb);
            } else {
                c46107LqW = new C46107LqW(false, c46107LqWA00.A01, null);
            }
            boolean z = c46107LqW.A02;
            if (z) {
                Object obj2 = c46107LqW.A00;
                if (obj2 == null) {
                    throw AnonymousClass001.A0O();
                }
                this.A00 = (C26083CRb) obj2;
            }
            c5gu.A04(z, c46107LqW.A01);
        }
    }
}
