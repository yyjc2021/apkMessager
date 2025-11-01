package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;

/* renamed from: X.8tR, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8tR extends C1H4 {
    public static final CallerContext A08 = CallerContext.A0B("HotLikePreviewWrapperComponent");
    public final int A00;
    public final int A01;
    public final int A02;
    public final Drawable A03;
    public final FbUserSession A04;
    public final C7ZR A05;
    public final String A06;
    public final boolean A07;

    public C8tR(Drawable drawable, FbUserSession fbUserSession, C7ZR c7zr, int i, boolean z) {
        C24750yX.A0G(c7zr, 2);
        this.A04 = fbUserSession;
        this.A05 = c7zr;
        this.A06 = "1414612162018855";
        this.A03 = drawable;
        this.A00 = i;
        this.A02 = 1;
        this.A01 = 1;
        this.A07 = z;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C187248rS(this, 5));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C187248rS(this, 4));
        C2JG c2jgA003 = C2JB.A00(c479229a, new C187248rS(this, 6));
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(C61682qx.A00(C61682qx.A00(null, C0RG.A0Y, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043)), C0RG.A0u, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043)), C0RG.A0A, 0, AbstractC480029j.A04(c479229a)), C0RG.A02, 0, AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f19009a));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C8tP c8tP = new C8tP(c2h4A0V.A00, new C8tD());
        FbUserSession fbUserSession = this.A04;
        C8tD c8tD = c8tP.A01;
        c8tD.A02 = fbUserSession;
        BitSet bitSet = c8tP.A02;
        bitSet.set(0);
        c8tD.A01 = this.A03;
        c8tD.A00 = this.A00;
        c8tD.A05 = (C82W) c2jgA003.A00();
        c8tD.A06 = this.A05;
        c8tD.A04 = AbstractC165607oQ.A0b(new C22428AlS(24, c2jgA002, c2jgA00, c2h4A0V, this));
        c8tP.A1J(AbstractC165627oS.A08(c2jgA00));
        c8tP.A19(AbstractC165627oS.A08(c2jgA002));
        AbstractC165627oS.A1F(c8tP, bitSet, c8tP.A03, 1);
        c2h4A0V.A00(c8tD);
        return new C2YA(C2H5.A0e(c41681s6, c2h4A0V, c29xA00), null, c03rArrA1R);
    }
}
