package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CAf extends AbstractC93944aY {
    public int A00;
    public int A01;
    public EBK A02;
    public String A03;
    public String A04;

    @Override // p000X.AbstractC93944aY
    public C1GB A03(C41681s6 c41681s6, int i, int i2) {
        C24750yX.A0G(c41681s6, 0);
        String str = this.A03;
        int i3 = this.A01;
        int i4 = this.A00;
        String str2 = this.A04;
        EBK ebk = this.A02;
        C18O.A1M(str, 0, str2);
        EnumC22631Aot enumC22631Aot = i4 == -1 ? EnumC22631Aot.GREEN : EnumC22631Aot.WHITE;
        CVT cvt = new CVT();
        cvt.A04 = str;
        cvt.A06 = true;
        cvt.A01 = i3;
        cvt.A00 = i4;
        cvt.A03 = enumC22631Aot;
        cvt.A05 = str2;
        if (ebk == null) {
            ebk = EBK.A01;
        }
        cvt.A02 = ebk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2R(C28u.FLEX_END);
        c26uA00.A2V();
        C25301BuP c25301BuP = new C25301BuP();
        C24025BXy c24025BXy = new C24025BXy(c25301BuP, c41681s6, 0, 0);
        c24025BXy.A03 = AbstractC93744aC.A1b();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24025BXy.A02 = bitSetA1D;
        c24025BXy.A01 = c25301BuP;
        c24025BXy.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25301BuP.A00 = fbUserSessionA09;
        bitSetA1D.set(0);
        c25301BuP.A01 = cvt;
        bitSetA1D.set(1);
        c26uA00.A2O(c24025BXy);
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC93944aY
    public String A04() {
        return "TitleBarCombinedActionButton";
    }
}
