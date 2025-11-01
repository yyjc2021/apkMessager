package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.IQz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38583IQz extends C1H4 {
    public final C176218Ko A00;
    public final String A01;
    public final FbUserSession A02;
    public final C29X A03;
    public final InterfaceC22286Aj6 A04;
    public final MigColorScheme A05;
    public final List A06;

    public C38583IQz(FbUserSession fbUserSession, C29X c29x, InterfaceC22286Aj6 interfaceC22286Aj6, C176218Ko c176218Ko, MigColorScheme migColorScheme, String str, List list) {
        C18P.A1I(fbUserSession, migColorScheme);
        C24750yX.A0G(c176218Ko, 5);
        this.A02 = fbUserSession;
        this.A05 = migColorScheme;
        this.A06 = list;
        this.A04 = interfaceC22286Aj6;
        this.A00 = c176218Ko;
        this.A01 = str;
        this.A03 = c29x;
    }

    public static C38385IJi A05(FbUserSession fbUserSession, C41681s6 c41681s6, MigColorScheme migColorScheme) {
        C38385IJi c38385IJiA05 = IVC.A05(c41681s6);
        IVC ivc = c38385IJiA05.A01;
        ivc.A01 = fbUserSession;
        BitSet bitSet = c38385IJiA05.A02;
        bitSet.set(1);
        ivc.A02 = migColorScheme;
        bitSet.set(0);
        return c38385IJiA05;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        C38385IJi c38385IJiA05;
        Resources resourcesA0E;
        EnumC34131dQ enumC34131dQ;
        C24750yX.A0G(c479229a, 0);
        C30389EKx c30389EKx = (C30389EKx) C273318u.A05(AbstractC480329m.A00(c479229a), 82152);
        List<InterfaceC22286Aj6> list = this.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (InterfaceC22286Aj6 interfaceC22286Aj6 : list) {
            FbUserSession fbUserSession = this.A02;
            MigColorScheme migColorScheme = this.A05;
            boolean zAreEqual = C24750yX.areEqual(interfaceC22286Aj6, this.A04);
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C22428AlS(0, interfaceC22286Aj6, fbUserSession, c479229a, this));
            String strA0Z = AbstractC10760Rg.A0Z("BottomNavComponent", interfaceC22286Aj6.B1W());
            int type = interfaceC22286Aj6.getType();
            if (type == 5) {
                C41681s6 c41681s6 = c479229a.A06;
                c38385IJiA05 = A05(fbUserSession, c41681s6, migColorScheme);
                c38385IJiA05.A01.A04 = AbstractC480029j.A08(c479229a, 2132019371);
                c38385IJiA05.A02.set(3);
                resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
                enumC34131dQ = EnumC34131dQ.A6c;
            } else if (type == 7) {
                C41681s6 c41681s62 = c479229a.A06;
                c38385IJiA05 = A05(fbUserSession, c41681s62, migColorScheme);
                c38385IJiA05.A01.A04 = AbstractC480029j.A08(c479229a, 2132019370);
                c38385IJiA05.A02.set(3);
                resourcesA0E = AbstractC22358AkJ.A0E(c41681s62);
                enumC34131dQ = EnumC34131dQ.A0N;
            } else if (type == 11) {
                C41681s6 c41681s63 = c479229a.A06;
                c38385IJiA05 = A05(fbUserSession, c41681s63, migColorScheme);
                c38385IJiA05.A01.A04 = AbstractC480029j.A08(c479229a, 2132019369);
                c38385IJiA05.A02.set(3);
                resourcesA0E = AbstractC22358AkJ.A0E(c41681s63);
                enumC34131dQ = EnumC34131dQ.A3r;
            }
            C24750yX.A0G(migColorScheme, 2);
            C45801zo c45801zo = (C45801zo) C273418w.A0D(c30389EKx.A00);
            int iAp2 = migColorScheme.Ap2();
            GradientDrawable gradientDrawableA0c = AbstractC36435HSq.A0c();
            gradientDrawableA0c.setColor(iAp2);
            gradientDrawableA0c.setShape(1);
            gradientDrawableA0c.setSize(resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f190002), resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f190002));
            C42596KDq c42596KDq = new C42596KDq();
            c42596KDq.A00 = gradientDrawableA0c;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int iBOc = migColorScheme.BOc();
            GradientDrawable gradientDrawableA0c2 = AbstractC36435HSq.A0c();
            gradientDrawableA0c2.setColor(iBOc);
            gradientDrawableA0c2.setShape(1);
            gradientDrawableA0c2.setSize(resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f190002), resourcesA0E.getDimensionPixelSize(C01882._name_removed__res_0x7f190002));
            C42596KDq c42596KDq2 = new C42596KDq();
            c42596KDq2.A00 = gradientDrawableA0c2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C36562HYp c36562HYp = new C36562HYp(C01903.m4_call_control_button_pressed, 0);
            C36562HYp c36562HYp2 = new C36562HYp(C30389EKx.A00(c30389EKx).A04(enumC34131dQ), 0);
            Drawable drawableA04 = AbstractC36561HYo.A04(resourcesA0E, c45801zo, c42596KDq, c36562HYp, c42596KDq2, c36562HYp, c36562HYp2, c36562HYp2, c36562HYp2, c36562HYp2, false, true);
            Drawable drawable = c42596KDq.A00;
            if (drawable != null) {
                AbstractC36561HYo.A06(drawableA04, drawable.getAlpha());
            }
            c38385IJiA05.A01.A00 = drawableA04;
            c38385IJiA05.A02.set(2);
            c38385IJiA05.A1a(c49332FjA0b);
            c38385IJiA05.A2J(zAreEqual);
            c38385IJiA05.A2A(strA0Z);
            AbstractC88894Cm.A04(c38385IJiA05.A02, c38385IJiA05.A03);
            c38385IJiA05.A0D();
            IVC ivc = c38385IJiA05.A01;
            if (ivc != null) {
                arrayListA0t.add(ivc);
            }
        }
        C28u c28u = C28u.FLEX_START;
        C29X c29x = this.A03;
        C61672qw c61672qwA0n = AbstractC22359AkK.A0n(C0RG.A01);
        if (c29x == C29X.A02) {
            c29x = null;
        }
        C29X c29xA0J = AbstractC22362AkN.A0J(AbstractC165637oT.A0T(AbstractC165607oQ.A0d(c29x, c61672qwA0n), C0RG.A00, AbstractC480029j.A07(c479229a, C01903.bottom_nav_gradient)), 62.0d, 0);
        C41681s6 c41681s64 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s64);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            AbstractC22357AkI.A1J(c2h4A0V, it);
        }
        return C2H5.A0h(c41681s64, c2h4A0V, c29xA0J, c28u);
    }
}
