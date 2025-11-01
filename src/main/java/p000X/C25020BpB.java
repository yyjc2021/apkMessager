package p000X;

import android.graphics.RectF;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.BpB */
/* loaded from: classes6.dex */
public final class C25020BpB extends C1H4 {
    public final FbUserSession A00;
    public final C25686C4b A01;
    public final EnumC143056mU A02;
    public final InterfaceC36408HRi A03;
    public final IFB A04;
    public final C27501CwE A05;

    public C25020BpB(FbUserSession fbUserSession, C25686C4b c25686C4b, C27501CwE c27501CwE, EnumC143056mU enumC143056mU, InterfaceC36408HRi interfaceC36408HRi, IFB ifb) {
        C24750yX.A0G(c25686C4b, 4);
        this.A00 = fbUserSession;
        this.A03 = interfaceC36408HRi;
        this.A05 = c27501CwE;
        this.A01 = c25686C4b;
        this.A02 = enumC143056mU;
        this.A04 = ifb;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA00 = C273318u.A00(82928);
        C25686C4b c25686C4b = this.A01;
        IFB ifb = (IFB) AbstractC51082Nu.A00(c479229a, c25686C4b.A02);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, AbstractC22355AkG.A0o());
        String str = ((EIG) this.A03).A01.A0G;
        C2JI.A00(c479229a, C29691Dwk.A01(this, c479229a, 46), new Object[]{str, c25686C4b});
        IFB ifb2 = this.A04;
        EKZ ekz = ifb2.A01;
        if (ekz == null) {
            return null;
        }
        C23889BPq c23889BPqA00 = AbstractC26472Ce7.A00(ifb2);
        C64X c64x = new C64X(AbstractC22358AkJ.A01(c479229a, c23889BPqA00.A06), c23889BPqA00.A00);
        float f = (float) ekz.A00;
        C2JI.A00(c479229a, new C29107DnG(c273418wA00, c45441zCA01, this, f), new Object[]{str});
        int iA02 = AbstractC165617oR.A02(c479229a, AbstractC480029j.A05(c479229a, c23889BPqA00.A02));
        RectF rectF = ekz.A01;
        float f2 = iA02;
        float fWidth = ((int) rectF.width()) / f2;
        float fWidth2 = (((2.0f * rectF.left) + ((int) rectF.width())) - f2) / 2.0f;
        float fHeight = (((2.0f * rectF.top) + ((int) rectF.height())) - (((int) rectF.height()) / fWidth)) / 2.0f;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61682qx.A00(C61692qy.A01(null, num, c64x, 2), num, 0, iA02 | 9221401712017801216L);
        long j = ((int) r12) | 9221401712017801216L;
        Integer num2 = C0RG.A0C;
        C29X c29xA002 = C61682qx.A00(c29xA00, num2, 0, j);
        Integer num3 = C0RG.A01;
        C29X c29xA003 = C61672qw.A00(c29xA002, num3, f, 2);
        Integer num4 = C0RG.A0Y;
        C29X c29xA004 = C61682qx.A00(C61682qx.A00(C61672qw.A00(c29xA003, num4, fWidth, 2), num2, 1, ((int) fWidth2) | 9221401712017801216L), C0RG.A0N, 1, ((int) fHeight) | 9221401712017801216L);
        if (ifb == null || !C24750yX.areEqual(ifb.A03, str)) {
            return null;
        }
        C29X c29xA0Q = AbstractC165647oU.A0Q(C61692qy.A01(null, num2, false, 2), num, num3, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA01 = C61692qy.A01(AbstractC120875mq.A00(AbstractC165637oT.A0N(c29xA004, new C120675mV(c45441zCA01, C0RG.A0j), num3, false, 2), 0.9f), num4, C2GD.ABSOLUTE, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC22362AkN.A1O(c41681s62, c2h4A0V, c29xA01);
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        FbUserSession fbUserSession = this.A00;
        C27501CwE c27501CwE = this.A05;
        C24750yX.A0G(fbUserSession, 1);
        C24397Bf8 c24397Bf8 = new C24397Bf8();
        c24397Bf8.A00 = fbUserSession;
        c24397Bf8.A01 = null;
        c24397Bf8.A02 = c27501CwE;
        c24397Bf8.A03 = ifb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC165627oS.A1I(c24397Bf8, c41681s62, c2h4A0V2, c2h4A0V, c29xA004);
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0Q);
    }
}
