package p000X;

import com.facebook.common.callercontext.CallerContext;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IOS extends C1H4 {
    public float A00;
    public EnumC41571rt A01;

    public IOS() {
        EnumC41571rt enumC41571rt = EnumC41571rt.A22;
        this.A00 = 80.0f;
        this.A01 = enumC41571rt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(AbstractC165637oT.A0V(num, c28u, 1), num, this.A00, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        I14 i14A08 = AbstractC42040JuP.A08(c2h4A0V.A00, 0);
        i14A08.A06 = AbstractC480029j.A08(c2h4A0V, 2132023780);
        C41921Jrm c41921JrmA09 = AbstractC42040JuP.A09(i14A08, EnumC40022Iym.A0O);
        c41921JrmA09.A06(this.A01);
        c41921JrmA09.A03();
        c41921JrmA09.A0F = true;
        AbstractC42040JuP.A0O(i14A08, c41921JrmA09);
        i14A08.A89(c28u);
        i14A08.A0s(AnonymousClass277.TOP, 8.0f);
        i14A08.A0s(AnonymousClass277.BOTTOM, 16.0f);
        i14A08.A0X(44.0f);
        i14A08.A0n("native_call_clickable_privacy_text");
        AbstractC42040JuP.A0C(CallerContext.A08, i14A08, c2h4A0V);
        return C2H5.A0i(c41681s6, c2h4A0V, c29xA00, c28u);
    }
}
