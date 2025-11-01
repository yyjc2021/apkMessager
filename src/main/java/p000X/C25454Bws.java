package p000X;

import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bws */
/* loaded from: classes6.dex */
public final class C25454Bws extends AbstractC63432tz {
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

    public C25454Bws() {
        super("MigFlatTertiaryButton");
        this.A05 = true;
        this.A01 = A06;
    }

    public static C24058BZf A05(C41681s6 c41681s6) {
        C25454Bws c25454Bws = new C25454Bws();
        C24058BZf c24058BZf = new C24058BZf(c25454Bws, c41681s6, 0, 0);
        c24058BZf.A03 = new String[]{"colorScheme", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24058BZf.A02 = bitSetA1D;
        c24058BZf.A01 = c25454Bws;
        c24058BZf.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24058BZf;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A04;
        MigColorScheme migColorScheme = this.A02;
        EnumC94054aj enumC94054aj = this.A01;
        boolean z = this.A05;
        CharSequence charSequence2 = this.A03;
        View.OnClickListener onClickListener = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(charSequence, migColorScheme, enumC94054aj);
        return new C22925Atx(onClickListener, AbstractC93764aE.A09(c41681s6), enumC94054aj, migColorScheme, C2IH.A05, charSequence, charSequence2, 16, C01882._name_removed__res_0x7f19000b, AbstractC22353AkE.A01(), z);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A03, Boolean.valueOf(this.A05), this.A01, this.A04};
    }
}
