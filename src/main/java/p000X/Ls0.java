package p000X;

import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class Ls0 extends C1H4 {
    public final C1GB A00;
    public final OYG A01;
    public final String A02;
    public final List A03;

    public Ls0(C1GB c1gb, OYG oyg, String str, List list) {
        AbstractC22363AkO.A1U(c1gb, str, oyg, list);
        this.A00 = c1gb;
        this.A02 = str;
        this.A01 = oyg;
        this.A03 = list;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            c2h4A00.A00((C1GB) it.next());
        }
        C41681s6 c41681s62 = c2h4A00.A00;
        C46130Lrk c46130LrkA05 = C46151LsM.A05(c41681s62);
        String str = this.A02;
        C46151LsM c46151LsM = c46130LrkA05.A01;
        c46151LsM.A02 = str;
        BitSet bitSet = c46130LrkA05.A02;
        bitSet.set(1);
        c46151LsM.A01 = C0RG.A00;
        bitSet.set(2);
        OYG oyg = this.A01;
        c46151LsM.A00 = oyg;
        bitSet.set(0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c46130LrkA05.A1t(anonymousClass277, 20.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        c46130LrkA05.A1t(anonymousClass2772, 12.0f);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.BOTTOM;
        c46130LrkA05.A1t(anonymousClass2773, 7.0f);
        c46130LrkA05.A0R();
        c46130LrkA05.A1v(anonymousClass277, -20.0f);
        c46130LrkA05.A1v(anonymousClass2772, -12.0f);
        c46130LrkA05.A1v(anonymousClass2773, -7.0f);
        AbstractC88894Cm.A03(c46130LrkA05.A02, c46130LrkA05.A03);
        c46130LrkA05.A0D();
        c2h4A00.A00(c46130LrkA05.A01);
        c2h4A00.A00(this.A00);
        C46130Lrk c46130LrkA052 = C46151LsM.A05(c41681s62);
        C46151LsM c46151LsM2 = c46130LrkA052.A01;
        c46151LsM2.A02 = str;
        BitSet bitSet2 = c46130LrkA052.A02;
        bitSet2.set(1);
        c46151LsM2.A01 = C0RG.A01;
        bitSet2.set(2);
        c46151LsM2.A00 = oyg;
        bitSet2.set(0);
        c46130LrkA052.A1t(anonymousClass277, 20.0f);
        c46130LrkA052.A1t(anonymousClass2772, 12.0f);
        c46130LrkA052.A1t(anonymousClass2773, 7.0f);
        c46130LrkA052.A0R();
        c46130LrkA052.A1v(anonymousClass277, -20.0f);
        c46130LrkA052.A1v(anonymousClass2772, -12.0f);
        c46130LrkA052.A1v(anonymousClass2773, -7.0f);
        AbstractC88894Cm.A03(c46130LrkA052.A02, c46130LrkA052.A03);
        c46130LrkA052.A0D();
        c2h4A00.A00(c46130LrkA052.A01);
        return C2H5.A03(c41681s6, c2h4A00);
    }
}
