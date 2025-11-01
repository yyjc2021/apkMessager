package p000X;

import android.text.TextUtils;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38450ILv extends C1H4 {
    public AnonymousClass473 A00;
    public KOb A01;
    public C08Q A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int iA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22363AkO.A0Q(C61682qx.A00(null, C0RG.A06, iA1b, AbstractC42038JuL.A06(c479229a, EnumC40030Iyu.A1I)), C0RG.A00, 100.0f, iA1b);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        CharSequence charSequenceExpandTemplate = TextUtils.expandTemplate((String) C2J4.A00(c479229a, C43744KkS.A00(c2h4A0V, 9), new Object[iA1b]), JGP.A00(c2h4A0V, new HK9(C43986Kod.A00(c2h4A0V, 28), this, c2h4A0V, "https://www.meta.com/help/artificial-intelligence/948583263661526/", 21)));
        C24750yX.A0F(charSequenceExpandTemplate);
        EnumC40028Iys enumC40028Iys = EnumC40028Iys.A06;
        EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
        long jA06 = AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A1H);
        long jA062 = AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A1G);
        Integer num = C0RG.A1O;
        C29X c29xA00 = C61682qx.A00(null, num, iA1b, jA06);
        Integer num2 = C0RG.A03;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, iA1b, jA062);
        EnumC65342xb enumC65342xb = EnumC65342xb.TEXT_START;
        C39687ItF c39687ItF = C39687ItF.A00;
        c2h4A0V.A00(new IQY(null, c29xA002, enumC65342xb, null, enumC40033Iyx, enumC40028Iys, c39687ItF, charSequenceExpandTemplate, null, null, null, iA1b, iA1b, iA1b));
        for (C40322J9r c40322J9r : this.A01.A02) {
            String str = c40322J9r.A00;
            if (str.length() > 0) {
                EnumC40028Iys enumC40028Iys2 = EnumC40028Iys.A04;
                long jA063 = AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A1K);
                c2h4A0V.A00(new IQY(null, C61682qx.A00(C61682qx.A00(null, num, iA1b, jA063), num2, iA1b, AbstractC42038JuL.A06(c2h4A0V, EnumC40030Iyu.A1J)), enumC65342xb, null, enumC40033Iyx, enumC40028Iys2, c39687ItF, str, null, null, null, iA1b, iA1b, iA1b));
            }
            for (J9Y j9y : c40322J9r.A01) {
                long j = C38511IOe.A02;
                C22608AoS c22608AoS = new C22608AoS(43, c2h4A0V, this, c40322J9r);
                C24750yX.A0G(j9y, 1);
                C38511IOe c38511IOe = new C38511IOe();
                c38511IOe.A00 = j9y;
                c38511IOe.A01 = c22608AoS;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2h4A0V.A00(c38511IOe);
            }
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q);
    }
}
