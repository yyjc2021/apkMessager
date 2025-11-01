package p000X;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9MY */
/* loaded from: classes5.dex */
public final class C9MY extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public Drawable A03;
    public Drawable A04;
    public Drawable A05;
    public FbUserSession A06;
    public C1GB A07;
    public C1GB A08;
    public C1GB A09;
    public MigColorScheme A0A;
    public Emoji A0B;
    public C23881BPi A0C;
    public InterfaceC30105E8r A0D;
    public InterfaceC22041Aed A0E;
    public InterfaceC30138E9y A0F;
    public C146636st A0G;
    public ImmutableList A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA03;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C187248rS(this, 7));
        C2JG c2jgA002 = C2JB.A00(c479229a, C21728AYp.A00);
        ColorStateList colorStateList = (ColorStateList) C2J4.A00(c479229a, new C187248rS(this, 8), AnonymousClass001.A1Z(this.A00));
        ColorStateList colorStateList2 = (ColorStateList) C2J4.A00(c479229a, new C187248rS(this, 9), AnonymousClass001.A1Z(this.A02));
        Object objA00 = c2jgA00.A00();
        boolean z = this.A0K;
        Object objA002 = C2J4.A00(c479229a, new C187438rn(13, c2jgA00, this), new Object[]{objA00, Boolean.valueOf(z)});
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C41681s6 c41681s6 = c479229a.A06;
        C195309Jd c195309JdA05 = C196889Ph.A05(c41681s6);
        c195309JdA05.A2P(this.A08);
        C1GB c1gb = this.A07;
        c195309JdA05.A01.A03 = AbstractC165627oS.A0U(c1gb);
        c195309JdA05.A01.A02 = this.A04;
        c195309JdA05.A02.set(2);
        c195309JdA05.A01.A07 = AbstractC165607oQ.A0b(new C22428AlS(25, objA002, c2jgA002, c479229a, this));
        if (this.A0I) {
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            c2h4A0V.A00(this.A09);
            FbUserSession fbUserSession = this.A06;
            int i = this.A01;
            C29Y c29y = C29X.A02;
            C41681s6 c41681s62 = c2h4A0V.A00;
            C29X c29xA00 = c29y.A00(AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A1O, 0, AbstractC480029j.A04(new C479229a(c41681s62))), 0, AbstractC480029j.A02(new C479229a(c41681s62))));
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            BZI bziA06 = C25497BxZ.A06(c2h4A0V2.A00);
            bziA06.A2P(fbUserSession);
            C99T c99t = new C99T(AbstractC480329m.A00(c2h4A0V2), 30.0f, i);
            C25497BxZ c25497BxZ = bziA06.A01;
            c25497BxZ.A06 = c99t;
            c25497BxZ.A00 = C01892.fb_ic_cross_circle_filled_16;
            c25497BxZ.A04 = colorStateList;
            bziA06.A2Q(new C78673l8(null, EnumC78663l7.A0m, C0RG.A0C, C0RG.A0R));
            C25497BxZ c25497BxZ2 = bziA06.A01;
            c25497BxZ2.A0J = false;
            c25497BxZ2.A05 = colorStateList2;
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C43788KlA(3, c2jgA002, c2jgA00, fbUserSession, this, c2h4A0V2, z));
            C25497BxZ c25497BxZ3 = bziA06.A01;
            c25497BxZ3.A0B = c49332FjA0b;
            c25497BxZ3.A02 = 2132021280;
            AbstractC165627oS.A1H(bziA06.A2N(), c41681s62, c2h4A0V2, c2h4A0V, c29xA00);
            c1gbA03 = C2H5.A03(c41681s6, c2h4A0V);
        } else {
            c1gbA03 = this.A09;
        }
        c195309JdA05.A2Q(c1gbA03);
        C479929i c479929i = new C479929i();
        c195309JdA05.A01.A05 = c479929i.makeShallowCopy();
        c195309JdA05.A02.set(1);
        boolean z2 = this.A0J;
        C196889Ph c196889Ph = c195309JdA05.A01;
        c196889Ph.A08 = z2;
        if (this.A0L) {
            c196889Ph.A00 = 60;
            int i2 = C01882._name_removed__res_0x7f1900ad;
            if (!z2) {
                i2 = C01882._name_removed__res_0x7f190155;
            }
            c196889Ph.A01 = i2;
        }
        C196889Ph c196889PhA2N = c195309JdA05.A2N();
        C24750yX.A0C(c196889PhA2N);
        return new C2YA(c196889PhA2N, null, c03rArrA1R);
    }
}
