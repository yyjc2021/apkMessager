package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class ANZ implements InterfaceC165467o1 {
    public final InterfaceC21901AcL A00;
    public final InterfaceC22051Aen A01;
    public final InterfaceC22290AjA A02;
    public final C168167tm A03;
    public final InterfaceC165467o1 A04;
    public final List A05;
    public final List A06;
    public final boolean A07;

    public /* synthetic */ ANZ(InterfaceC22290AjA interfaceC22290AjA, InterfaceC165467o1 interfaceC165467o1, List list, List list2, int i, boolean z) {
        list2 = (i & 8) != 0 ? C17700kr.A00 : list2;
        C169277vg c169277vg = new C169277vg();
        z = (i & 32) != 0 ? false : z;
        C18O.A1M(interfaceC22290AjA, 1, list2);
        this.A02 = interfaceC22290AjA;
        this.A04 = interfaceC165467o1;
        this.A05 = list;
        this.A06 = list2;
        this.A01 = c169277vg;
        this.A07 = z;
        this.A00 = EnumC149266xR.A0C;
        this.A03 = new C168167tm();
    }

    @Override // p000X.InterfaceC165467o1
    public C1GB ANG(C1GB c1gb, C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) {
        InterfaceC164647mX interfaceC164647mX;
        C186288pk c186288pkA0U;
        CharSequence charSequence;
        List list2 = list;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(c6ba, c1gb, interfaceC21908AcS);
        C24750yX.A0G(list2, 5);
        if (!this.A03.BZY(interfaceC21908AcS, i) || (c186288pkA0U = AbstractC165607oQ.A0U((interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00), C1298569k.A00)) == null || (charSequence = (CharSequence) c186288pkA0U.A00) == null || charSequence.length() <= 0) {
            return c1gb;
        }
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c44101wk);
        if (C18N.A1X(C1CO.A08(), 36323715243528781L)) {
            list2 = C17700kr.A00;
        }
        int iAzN = this.A01.AzN(interfaceC164647mX);
        InterfaceC22290AjA interfaceC22290AjA = this.A02;
        List list3 = this.A05;
        InterfaceC165467o1 interfaceC165467o1 = this.A04;
        List list4 = this.A06;
        boolean z = this.A07;
        C169337vm c169337vm = new C169337vm();
        AbstractC165617oR.A1W(fbUserSessionA09, 1, interfaceC165467o1);
        C9MW c9mw = new C9MW();
        c9mw.A02 = fbUserSessionA09;
        c9mw.A04 = c44101wk;
        c9mw.A05 = c6ba;
        c9mw.A03 = c1gb;
        c9mw.A07 = interfaceC21908AcS;
        c9mw.A00 = i;
        c9mw.A0C = list2;
        c9mw.A0B = charSequence;
        c9mw.A01 = iAzN;
        c9mw.A08 = interfaceC22290AjA;
        c9mw.A0D = list3;
        c9mw.A09 = interfaceC165467o1;
        c9mw.A0E = list4;
        c9mw.A06 = interfaceC164647mX;
        c9mw.A0A = c169337vm;
        c9mw.A0F = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9mw;
    }

    @Override // p000X.InterfaceC163077jr
    public /* bridge */ /* synthetic */ Object AoT() {
        return this.A00;
    }
}
