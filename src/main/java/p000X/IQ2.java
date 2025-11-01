package p000X;

import android.content.Context;
import android.graphics.Color;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* loaded from: classes8.dex */
public final class IQ2 extends C1H4 {
    public static final CallerContext A07 = CallerContext.A0B("CTCConfirmationBottomSheetFragmentComponentSpec");
    public static final C273418w A08;
    public static final InterfaceC89594Fw A09;
    public Context A00;
    public FbUserSession A01;
    public C89744Gn A02;
    public C89744Gn A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    static {
        EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
        A09 = new C2S0(500);
        A08 = C273318u.A00(82083);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C123295rH c123295rH;
        C1GB c1gbA0T;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43424KfF.A00);
        if (this.A05) {
            c123295rH = null;
        } else {
            EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, "bottom_sheet");
            AnonymousClass488 anonymousClass488 = C2IU.A01;
            c51932RwA00.A03(anonymousClass488);
            c51932RwA00.A01(0.0f);
            InterfaceC89594Fw interfaceC89594Fw = A09;
            c51932RwA00.A02 = interfaceC89594Fw;
            C179638cR c179638cR = new C179638cR(c51932RwA00, 600);
            C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, "call_button_key");
            c51932RwA002.A03(anonymousClass488);
            c51932RwA002.A02(0.0f);
            C179638cR c179638cR2 = new C179638cR(c51932RwA002, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            C51932Rw c51932RwA003 = AbstractC51872Rq.A00(enumC51922Rv, "cancel_button_key");
            c51932RwA003.A03(anonymousClass488);
            c51932RwA003.A02(0.0f);
            C179638cR c179638cR3 = new C179638cR(c51932RwA003, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            C51932Rw c51932RwA004 = AbstractC51872Rq.A00(enumC51922Rv, "meta_text_key");
            c51932RwA004.A03(anonymousClass488);
            c51932RwA004.A02(0.0f);
            C179638cR c179638cR4 = new C179638cR(c51932RwA004, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            C51932Rw c51932RwA005 = AbstractC51872Rq.A00(enumC51922Rv, "bottom_sheet");
            c51932RwA005.A03(anonymousClass488);
            c51932RwA005.A02(0.0f);
            c51932RwA005.A02 = interfaceC89594Fw;
            c123295rH = new C123295rH(c179638cR, c179638cR2, c179638cR3, c179638cR4, c51932RwA005);
        }
        C2S1.A00(c479229a, c123295rH);
        if (!AbstractC165627oS.A1Y(c2jgA00)) {
            C29Y c29y = C29X.A02;
            C41681s6 c41681s6 = c479229a.A06;
            return C2H5.A0F(c41681s6, AbstractC165627oS.A0V(c41681s6), AbstractC165637oT.A0Q(AbstractC165627oS.A0X(c41681s6, null, EnumC51922Rv.LOCAL, "bottom_sheet"), C0RG.A00, AbstractC36435HSq.A0H(c41681s6.A0C), 2));
        }
        boolean zA1X = C18N.A1X(C273418w.A09(A08), 36319922787335997L);
        C29Y c29y2 = C29X.A02;
        C41681s6 c41681s62 = c479229a.A06;
        C29X c29xA0X = AbstractC165627oS.A0X(c41681s62, AbstractC165637oT.A0Q(null, C0RG.A00, AbstractC36435HSq.A0H(c41681s62.A0C), 2), EnumC51922Rv.LOCAL, "bottom_sheet");
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        C89744Gn c89744Gn = this.A02;
        String strA08 = AbstractC480029j.A08(c2h4A0V, 2132021216);
        C24750yX.A0G(C41550JjS.A00, 0);
        Color.parseColor("#1F203E5C");
        I0O i0oA04 = AbstractC42040JuP.A04(c2h4A0V.AgU());
        ((I1C) i0oA04).A03 = EnumC39945IxS.A02;
        i0oA04.A0t(strA08);
        i0oA04.A0r(SY2.AEw);
        EnumC39935IxI enumC39935IxI = EnumC39935IxI.A02;
        ((I1C) i0oA04).A02 = enumC39935IxI;
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        i0oA04.A0e(anonymousClass277, 16.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        i0oA04.A0e(anonymousClass2772, 16.0f);
        i0oA04.A06 = c89744Gn;
        AbstractC37931I1b.A02(i0oA04).A2C("call_button_key");
        CallerContext callerContext = A07;
        C1GB c1gbA0T2 = i0oA04.A0T(callerContext);
        if (zA1X) {
            c2h4A0V.A00(c1gbA0T2);
            if (this.A06) {
                C41681s6 c41681s63 = c2h4A0V.A00;
                c1gbA0T = AbstractC165617oR.A0H(new IOB(), c41681s63, AbstractC165627oS.A0V(c41681s63));
            }
            return AbstractC165607oQ.A0Y(c1gbA0T, c41681s62, c2h4A0V, c29xA0X);
        }
        c2h4A0V.A00(c1gbA0T2);
        I0O i0oA042 = AbstractC42040JuP.A04(c2h4A0V.AgU());
        ((I1C) i0oA042).A03 = EnumC39945IxS.A06;
        i0oA042.A0t(AbstractC480029j.A08(c2h4A0V, 2132021217));
        ((I1C) i0oA042).A02 = enumC39935IxI;
        i0oA042.A0e(anonymousClass277, 8.0f);
        i0oA042.A0e(anonymousClass2772, 16.0f);
        AbstractC42040JuP.A0H(i0oA042, new C29972E3n(13, c2h4A0V, c2jgA00, this));
        AbstractC37931I1b.A02(i0oA042).A2C("cancel_button_key");
        c2h4A0V.A00(i0oA042.A0T(callerContext));
        String str = this.A04;
        I14 i14A08 = AbstractC42040JuP.A08(c2h4A0V.AgU(), 0);
        if (str == null) {
            str = "";
        }
        i14A08.A06 = AbstractC480029j.A09(c2h4A0V, str, 2132021218);
        i14A08.A04 = EnumC40022Iym.A0O;
        i14A08.A0s(anonymousClass277, 8.0f);
        i14A08.A0s(AnonymousClass277.BOTTOM, 10.0f);
        i14A08.A0s(anonymousClass2772, 16.0f);
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A06(EnumC41571rt.A20);
        AbstractC42040JuP.A0N(i14A08, c41921JrmA00);
        AbstractC37931I1b.A02(i14A08).A2C("meta_text_key");
        c1gbA0T = i14A08.A0T(callerContext);
        return AbstractC165607oQ.A0Y(c1gbA0T, c41681s62, c2h4A0V, c29xA0X);
    }
}
