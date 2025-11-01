package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BuP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25301BuP extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CVT A01;

    public C25301BuP() {
        super("RtcFilledTertiaryButtonTitleBarLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        View view = ((C4b5) obj).A00;
        CVT cvt = ((C25301BuP) c4aq).A01;
        C18P.A1I(cvt, view);
        cvt.A02.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        CVT cvt = this.A01;
        C18O.A1K(c41681s6, 0, fbUserSession);
        C24750yX.A0G(cvt, 2);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        CharSequence charSequence = cvt.A04;
        boolean z = cvt.A06;
        Drawable drawableA0A = c41681s6.A0E.A0A(cvt.A01);
        int i = cvt.A00;
        InterfaceC30051E6o interfaceC30051E6o = cvt.A03;
        C29X c29xA0U = C29X.A02;
        String str = cvt.A05;
        if (str != null) {
            c29xA0U = AbstractC165637oT.A0U(null, str, 0);
        }
        C61682qx c61682qxA0n = AbstractC22353AkE.A0n(0, AbstractC22359AkK.A06());
        if (c29xA0U == c29xA0U) {
            c29xA0U = null;
        }
        C29X c29xA0d = AbstractC165607oQ.A0d(c29xA0U, c61682qxA0n);
        C28926Dj1 c28926Dj1 = new C28926Dj1(c41681s6, c41681s6.A02, 11);
        Integer num = C0RG.A1G;
        if (!z) {
            c28926Dj1 = null;
        }
        C29X c29xA01 = C61692qy.A01(c29xA0d, num, c28926Dj1, 2);
        LightColorScheme lightColorSchemeA00 = LightColorScheme.A00();
        C24795BlY c24795BlY = new C24795BlY();
        c24795BlY.A03 = fbUserSession;
        c24795BlY.A07 = charSequence;
        c24795BlY.A01 = drawableA0A;
        c24795BlY.A09 = z;
        c24795BlY.A08 = false;
        c24795BlY.A05 = lightColorSchemeA00;
        c24795BlY.A00 = i;
        c24795BlY.A06 = interfaceC30051E6o;
        c24795BlY.A02 = null;
        c24795BlY.A04 = c29xA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22352AkD.A0S(c24795BlY, anonymousClass273A01);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
