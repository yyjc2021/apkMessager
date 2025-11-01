package p000X;

import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

@Deprecated
/* renamed from: X.ArI */
/* loaded from: classes6.dex */
public final class C22766ArI extends AbstractC63432tz {
    public static final EnumC112645Ps A0A = EnumC112645Ps.A03;
    public static final EnumC94054aj A0B = EnumC94054aj.A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34131dQ A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A03;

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

    public C22766ArI() {
        super("MigFilledSecondaryButton");
        this.A04 = A0A;
        this.A09 = true;
        this.A00 = Integer.MIN_VALUE;
        this.A05 = A0B;
    }

    @NeverInline
    public static C22765ArH A05(C41681s6 c41681s6) {
        return new C22765ArH(c41681s6, new C22766ArI());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A08;
        MigColorScheme migColorScheme = this.A06;
        boolean z = this.A09;
        EnumC94054aj enumC94054aj = this.A05;
        EnumC34131dQ enumC34131dQ = this.A02;
        int i = this.A00;
        EnumC112645Ps enumC112645Ps = this.A04;
        U9Q u9q = this.A03;
        CharSequence charSequence2 = this.A07;
        View.OnClickListener onClickListener = this.A01;
        AbstractC165637oT.A11(0, c41681s6, migColorScheme, enumC94054aj);
        C24750yX.A0G(enumC112645Ps, 7);
        return new C22767ArJ(enumC34131dQ != null ? AbstractC22356AkH.A09(enumC34131dQ, AbstractC93754aD.A0O(), migColorScheme) : null, onClickListener, AbstractC93764aE.A09(c41681s6), EnumC44601xd.A09, enumC112645Ps == EnumC112645Ps.A03 ? C29V.A09 : C29V.A06, EnumC44601xd.A03, C29V.A05, u9q, enumC94054aj, migColorScheme, charSequence, charSequence2, i, z);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A01, this.A06, this.A07, Boolean.valueOf(this.A09), this.A03, this.A02, Integer.valueOf(this.A00), this.A05, this.A08};
    }
}
