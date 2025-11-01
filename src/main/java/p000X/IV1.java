package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.widget.CompoundButton;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IV1 extends AbstractC63432tz {
    public static final int[][] A05 = {AbstractC36435HSq.A1a(R.attr.state_checked), AbstractC36435HSq.A1a(-16842912)};

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A00;
    public C89744Gn A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A04;

    public IV1() {
        super("FDSRadioButtonImplComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C18O.A1M(c41681s6, 0, c44301x5);
        AbstractC36439HSu.A1D(new C37379HpC(C41681s6.A00(c41681s6), null), c44301x5, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37379HpC c37379HpC = (C37379HpC) obj;
        C24750yX.A0G(c37379HpC, 1);
        c37379HpC.setOnCheckedChangeListener(c37379HpC);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37379HpC c37379HpC = (C37379HpC) obj;
        boolean z = this.A02;
        boolean z2 = this.A04;
        boolean z3 = this.A03;
        String strA0O = c41681s6.A0O();
        C40334JAd c40334JAd = this.A00;
        J8A j8a = new J8A();
        j8a.A01 = strA0O;
        j8a.A00 = c40334JAd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ColorStateList colorStateListA0O = (ColorStateList) c41681s6.A0N(j8a, strA0O, 0);
        if (colorStateListA0O == null) {
            C40334JAd c40334JAd2 = this.A00;
            C24750yX.A0G(c40334JAd2, 0);
            colorStateListA0O = AbstractC36438HSt.A0O(A05, c40334JAd2.A00(EnumC41571rt.A01), c40334JAd2.A00(EnumC41571rt.A1x));
            c41681s6.A0U(j8a, colorStateListA0O, strA0O, 0);
        }
        String strA0O2 = c41681s6.A0O();
        C40334JAd c40334JAd3 = this.A00;
        J89 j89 = new J89();
        j89.A01 = strA0O2;
        j89.A00 = c40334JAd3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ColorStateList colorStateListValueOf = (ColorStateList) c41681s6.A0N(j89, strA0O2, 1);
        if (colorStateListValueOf == null) {
            C40334JAd c40334JAd4 = this.A00;
            C24750yX.A0G(c40334JAd4, 0);
            colorStateListValueOf = ColorStateList.valueOf(c40334JAd4.A00(EnumC41571rt.A0c));
            C24750yX.A0C(colorStateListValueOf);
            c41681s6.A0U(j89, colorStateListValueOf, strA0O2, 1);
        }
        C24750yX.A0G(c37379HpC, 1);
        C1GB c1gb = c41681s6.A02;
        c37379HpC.A00 = c1gb == null ? null : ((IV1) c1gb).A01;
        c37379HpC.setChecked(z);
        c37379HpC.setEnabled(z2);
        if (!z2) {
            colorStateListA0O = colorStateListValueOf;
        }
        C40877JWf c40877JWf = c37379HpC.A01;
        if (c40877JWf != null) {
            c40877JWf.A00 = colorStateListA0O;
            c40877JWf.A02 = true;
            C40877JWf.A00(c40877JWf);
        }
        c37379HpC.setClickable(z3);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        CompoundButton compoundButton = (CompoundButton) obj;
        C24750yX.A0G(compoundButton, 1);
        compoundButton.setOnCheckedChangeListener(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37379HpC c37379HpC = (C37379HpC) obj;
        C24750yX.A0G(c37379HpC, 1);
        c37379HpC.A00 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IV1 iv1 = (IV1) c1gb;
                C40334JAd c40334JAd = this.A00;
                C40334JAd c40334JAd2 = iv1.A00;
                if (c40334JAd != null) {
                    if (c40334JAd.equals(c40334JAd2)) {
                    }
                } else if (c40334JAd2 != null) {
                    return false;
                }
                if (this.A02 != iv1.A02 || this.A03 != iv1.A03 || this.A04 != iv1.A04) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new C37379HpC(context, null);
    }
}
