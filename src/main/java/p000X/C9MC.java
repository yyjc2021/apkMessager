package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9MC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MC extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C29X A03;
    public C6BA A04;
    public InterfaceC21908AcS A05;
    public boolean A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C57162hE c57162hE = (C57162hE) C2J4.A00(c479229a, AZJ.A00, new Object[0]);
        int i = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        int iA01 = AnonymousClass001.A01(C187728sQ.A00(c479229a, this, new Object[]{numValueOf}, 1));
        int iA012 = AnonymousClass001.A01(C187728sQ.A00(c479229a, this, new Object[]{numValueOf}, 2));
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C41681s6 c41681s6 = c479229a.A06;
        C196969Pp c196969Pp = new C196969Pp();
        C9JK c9jk = new C9JK(c196969Pp, c41681s6, 0, 0);
        c9jk.A03 = new String[]{"fbUserSession", "isPrefetchEnabled", "renderableMessage"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c9jk.A02 = bitSetA1D;
        c9jk.A01 = c196969Pp;
        c9jk.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c196969Pp.A04 = this.A02;
        bitSetA1D.set(0);
        c196969Pp.A00 = i;
        c196969Pp.A01 = iA01;
        c196969Pp.A02 = this.A01;
        c9jk.A1f(AbstractC165607oQ.A0b(new C22394Aku(36, c57162hE, this, c479229a)));
        boolean z = this.A06;
        C196969Pp c196969Pp2 = c9jk.A01;
        c196969Pp2.A08 = z;
        c9jk.A1m(c57162hE);
        c196969Pp2.A07 = this.A05;
        BitSet bitSet = c9jk.A02;
        bitSet.set(2);
        c196969Pp2.A09 = this.A07;
        bitSet.set(1);
        c196969Pp2.A03 = iA012;
        c196969Pp2.A06 = this.A04;
        AbstractC49322Fi.A00(c9jk, this.A03);
        AbstractC88894Cm.A03(c9jk.A02, c9jk.A03);
        C196969Pp c196969Pp3 = c9jk.A01;
        C52052Sj c52052SjNewEventTrigger = c196969Pp3.A05;
        if (c52052SjNewEventTrigger == null) {
            c52052SjNewEventTrigger = C1GB.newEventTrigger(c9jk.A00, c196969Pp3, -162684467);
        }
        c9jk.A01.A05 = c52052SjNewEventTrigger;
        c9jk.A0D();
        C196969Pp c196969Pp4 = c9jk.A01;
        C24750yX.A0C(c196969Pp4);
        return new C2YA(c196969Pp4, null, c03rArrA1R);
    }
}
