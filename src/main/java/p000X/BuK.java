package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BuK extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC34131dQ A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC34131dQ A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC34131dQ A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A0G;

    public BuK() {
        super("LocationSharingNuxComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A0G;
        CharSequence charSequence = this.A0A;
        CharSequence charSequence2 = this.A09;
        EnumC34131dQ enumC34131dQ = this.A04;
        CharSequence charSequence3 = this.A0D;
        CharSequence charSequence4 = this.A0C;
        EnumC34131dQ enumC34131dQ2 = this.A05;
        CharSequence charSequence5 = this.A0F;
        CharSequence charSequence6 = this.A0E;
        EnumC34131dQ enumC34131dQ3 = this.A06;
        CharSequence charSequence7 = this.A08;
        View.OnClickListener onClickListener = this.A01;
        CharSequence charSequence8 = this.A0B;
        View.OnClickListener onClickListener2 = this.A02;
        MigColorScheme migColorScheme = this.A07;
        int i = this.A00;
        CAT cat = new CAT();
        cat.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C29V c29v = C29V.A09;
        C29T c29t = C29T.A0D;
        BW5 bw5A00 = BW5.A00(new BT7(onClickListener, onClickListener2, charSequence7, charSequence8), cat, str, Arrays.asList(new BSR(enumC34131dQ, c29v, c29t, charSequence, charSequence2, null), new BSR(enumC34131dQ2, c29v, c29t, charSequence3, charSequence4, null), new BSR(enumC34131dQ3, c29v, c29t, charSequence5, charSequence6, null)));
        BZ5 bz5A05 = C25451Bwp.A05(c41681s6);
        bz5A05.A2P(migColorScheme);
        bz5A05.A01.A01 = bw5A00;
        return bz5A05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A01, this.A07, this.A03, this.A09, this.A04, this.A0A, Integer.valueOf(this.A00), this.A0B, this.A02, this.A0C, this.A05, this.A0D, this.A0E, this.A06, this.A0F, this.A0G};
    }
}
