package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

@Deprecated
/* renamed from: X.AsJ */
/* loaded from: classes6.dex */
public final class C22825AsJ extends AbstractC63432tz {
    public static final EnumC112645Ps A0A = EnumC112645Ps.A03;
    public static final EnumC94054aj A0B = EnumC94054aj.A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC112645Ps A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC94054aj A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C22825AsJ() {
        super("MigFilledLargePrimaryButton");
        this.A04 = A0A;
        this.A09 = true;
        this.A01 = 28;
        this.A05 = A0B;
    }

    public static C22824AsI A05(C41681s6 c41681s6) {
        return new C22824AsI(c41681s6, new C22825AsJ());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        MigColorScheme migColorScheme = this.A06;
        CharSequence charSequence = this.A08;
        Drawable drawable = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        EnumC112645Ps enumC112645Ps = this.A04;
        EnumC94054aj enumC94054aj = this.A05;
        boolean z = this.A09;
        CharSequence charSequence2 = this.A07;
        View.OnClickListener onClickListener = this.A03;
        AbstractC22361AkM.A0z(0, c41681s6, enumC112645Ps, enumC94054aj);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        C22830AsO c22830AsOA06 = C22830AsO.A06(c41681s6);
        if (charSequence2 == null || charSequence2.length() == 0) {
            charSequence2 = charSequence;
        }
        c22830AsOA06.A2L(charSequence2);
        c22830AsOA06.A2P(fbUserSessionA09);
        if (charSequence == null) {
            C24750yX.A0F(charSequence);
        }
        c22830AsOA06.A2U(charSequence);
        c22830AsOA06.A2Q(enumC112645Ps == EnumC112645Ps.A03 ? EnumC44601xd.A06 : EnumC44601xd.A02);
        c22830AsOA06.A2R(C29V.A0G);
        C22831AsP c22831AsP = c22830AsOA06.A01;
        c22831AsP.A0C = enumC94054aj;
        c22831AsP.A02 = drawable;
        c22831AsP.A01 = i;
        c22831AsP.A00 = i2;
        c22830AsOA06.A2M(z);
        if (migColorScheme == null) {
            C24750yX.A0F(migColorScheme);
        }
        c22830AsOA06.A2S(migColorScheme);
        c22831AsP.A03 = onClickListener;
        return c22830AsOA06.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A06, this.A07, Boolean.valueOf(this.A09), this.A02, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A03, this.A05, null, this.A08};
    }
}
