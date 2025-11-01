package p000X;

import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

@Deprecated
/* renamed from: X.Auo */
/* loaded from: classes6.dex */
public final class C22977Auo extends AbstractC63432tz {
    public static final EnumC94054aj A06 = EnumC94054aj.A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC94054aj A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    public C22977Auo() {
        super("MigFlatSecondaryButton");
        this.A05 = true;
        this.A01 = A06;
    }

    public static C22978Aup A05(C41681s6 c41681s6) {
        return new C22978Aup(c41681s6, new C22977Auo());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A04;
        MigColorScheme migColorScheme = this.A02;
        boolean z = this.A05;
        EnumC94054aj enumC94054aj = this.A01;
        CharSequence charSequence2 = this.A03;
        View.OnClickListener onClickListener = this.A00;
        AbstractC93764aE.A13(c41681s6, charSequence, migColorScheme);
        C24750yX.A0G(enumC94054aj, 4);
        return new C22925Atx(onClickListener, AbstractC93764aE.A09(c41681s6), enumC94054aj, migColorScheme, C2IH.A06, charSequence, charSequence2, 10, C01882._name_removed__res_0x7f190015, AbstractC22353AkE.A01(), z);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A03, Boolean.valueOf(this.A05), this.A01, this.A04};
    }
}
