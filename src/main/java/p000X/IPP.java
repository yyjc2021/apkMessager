package p000X;

import android.animation.TimeAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.facebook.common.callercontext.CallerContext;
import java.util.BitSet;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IPP extends C1H4 {
    public final TimeAnimator A00;
    public final ValueAnimator A01;
    public final J7O A02;
    public final Function0 A03;
    public final Function0 A04;

    public IPP(J7O j7o, Function0 function0, Function0 function02) {
        C24750yX.A0G(function0, 2);
        this.A02 = j7o;
        this.A04 = function0;
        this.A03 = function02;
        this.A01 = ValueAnimator.ofArgb(-14652379, -7835648, -7399905);
        this.A00 = new TimeAnimator();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        Drawable drawable = (Drawable) C2J4.A00(c479229a, new C55321RfK(c479229a, 39), AbstractC22352AkD.A1b(c479229a));
        J7O j7o = this.A02;
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, Long.valueOf(j7o.A00() ? SystemClock.uptimeMillis() - j7o.A00.B10() : j7o.A00.Akm()));
        C45441zC c45441zCA00 = AbstractC120625mK.A00(c479229a, c45441zCA01, new C43769Kkr(this, 36));
        boolean zA00 = j7o.A00();
        C2JI.A00(c479229a, new C22431AlV(1, c45441zCA01, this, zA00), AbstractC93744aC.A1a(zA00));
        C41681s6 c41681s6 = c479229a.A06;
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        c6g4A05.A01.A0B = c45441zCA00;
        c6g4A05.A2U(4.0f);
        c6g4A05.A2S(16.0f);
        c6g4A05.A2i(true);
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC165627oS.A0G());
        C43769Kkr c43769Kkr = new C43769Kkr(this, 34);
        Integer num = C0RG.A1G;
        C29X c29xA01 = C61692qy.A01(c29xA00, num, c43769Kkr, 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA002 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        I14 i14A08 = AbstractC42040JuP.A08(c41681s63, 0);
        String str = j7o.A02;
        if (str == null) {
            ((AbstractC42040JuP) i14A08).A00 = true;
        }
        i14A08.A06 = str;
        C41921Jrm c41921JrmA09 = AbstractC42040JuP.A09(i14A08, EnumC40022Iym.A0J);
        EnumC41571rt enumC41571rt = EnumC41571rt.A07;
        AbstractC42040JuP.A0K(enumC41571rt, i14A08, c41921JrmA09);
        i14A08.A0V(1.0f);
        i14A08.A0t(AnonymousClass277.BOTTOM, 8.0f);
        CallerContext callerContext = CallerContext.A08;
        AbstractC42040JuP.A0C(callerContext, i14A08, c2h4A0V2);
        String str2 = j7o.A01;
        if (str2 != null) {
            I14 i14A082 = AbstractC42040JuP.A08(c41681s63, 0);
            i14A082.A06 = str2;
            AbstractC42040JuP.A0K(enumC41571rt, i14A082, AbstractC42040JuP.A09(i14A082, EnumC40022Iym.A0Q));
            AbstractC42040JuP.A0C(callerContext, i14A082, c2h4A0V2);
        }
        c2h4A0V.A00(C2H5.A0D(c41681s62, c2h4A0V2, c29xA002));
        C38671IUm c38671IUm = new C38671IUm();
        IG9 ig9 = new IG9(c38671IUm, c41681s62, 0, 0);
        String[] strArr = {"durationMs"};
        ig9.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        ig9.A02 = bitSetA1D;
        ig9.A00 = c38671IUm;
        ig9.A01 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38671IUm.A00 = c45441zCA01;
        bitSetA1D.set(0);
        AbstractC88894Cm.A05(bitSetA1D, strArr, 1);
        C38671IUm c38671IUm2 = ig9.A00;
        c38671IUm2.A01 = new C45441zC[]{c38671IUm2.A00};
        ig9.A0D();
        c2h4A0V.A00(c38671IUm2);
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        AbstractC49322Fi.A00(c2ggA05, AbstractC22362AkN.A0L(C61692qy.A01(null, num, new C43769Kkr(this, 35), 2), 8.0d, 0));
        c2ggA05.A2T(drawable);
        c2ggA05.A2P(-1);
        c2ggA05.A1x(AnonymousClass277.ALL, 8.0f);
        c2ggA05.A0a(16.0f);
        c2ggA05.A0p(16.0f);
        c2h4A0V.A00(AbstractC22352AkD.A0E(c2ggA05));
        c6g4A05.A2d(C2H5.A0k(c41681s6, c2h4A0V, c29xA01, c28u, c28u, null));
        return c6g4A05.A2N();
    }
}
