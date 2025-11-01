package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BW4 extends C0JW implements E8O {

    /* renamed from: $t */
    public final int f1125$t = 0;
    public final Object A00;

    public BW4(C22685Apl c22685Apl) {
        this.A00 = c22685Apl;
    }

    public static BW4 A00(EnumC25966CLm enumC25966CLm, InterfaceC36401HRb interfaceC36401HRb) {
        return new BW4(new C22685Apl(enumC25966CLm, interfaceC36401HRb, null, 60));
    }

    @Override // p000X.E8O
    public C1GB AJi(C41681s6 c41681s6, MigColorScheme migColorScheme) {
        if (this.f1125$t == 0) {
            C24750yX.A0I(c41681s6, migColorScheme);
            C26u c26uA00 = C26D.A00(c41681s6);
            C22685Apl c22685Apl = (C22685Apl) this.A00;
            EnumC25966CLm enumC25966CLm = (EnumC25966CLm) c22685Apl.A01;
            InterfaceC36401HRb interfaceC36401HRb = (InterfaceC36401HRb) c22685Apl.A02;
            CharSequence charSequence = (CharSequence) c22685Apl.A04;
            CharSequence charSequence2 = (CharSequence) c22685Apl.A03;
            boolean z = c22685Apl.A05;
            List list = (List) c22685Apl.A00;
            C24702Bk3 c24702Bk3 = new C24702Bk3();
            c24702Bk3.A00 = migColorScheme;
            c24702Bk3.A01 = enumC25966CLm;
            c24702Bk3.A02 = interfaceC36401HRb;
            c24702Bk3.A04 = charSequence;
            c24702Bk3.A03 = charSequence2;
            c24702Bk3.A06 = z;
            c24702Bk3.A05 = list;
            return AbstractC165617oR.A0G(c26uA00, c24702Bk3);
        }
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, migColorScheme);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        Bu2 bu2 = new Bu2();
        BY9 by9 = new BY9(bu2, c41681s6, 0, 0);
        String[] strArr = {"colorScheme", "fbUserSession", "title"};
        by9.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        by9.A02 = bitSetA1D;
        by9.A01 = bu2;
        by9.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bu2.A00 = fbUserSessionA09;
        bitSetA1D.set(zA0Q ? 1 : 0);
        bu2.A01 = migColorScheme;
        bitSetA1D.set(0);
        bu2.A02 = (CharSequence) this.A00;
        AbstractC93744aC.A1G(by9, bitSetA1D, strArr, 2, 3);
        Bu2 bu22 = by9.A01;
        C24750yX.A0C(bu22);
        return bu22;
    }

    public BW4(CharSequence charSequence) {
        C24750yX.A0G(charSequence, 1);
        this.A00 = charSequence;
    }
}
