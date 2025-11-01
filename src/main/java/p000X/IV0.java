package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.widget.CompoundButton;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01903;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IV0 extends AbstractC63432tz {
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

    public IV0() {
        super("FDSCheckBoxImplComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C18O.A1M(c41681s6, 0, c44301x5);
        AbstractC36439HSu.A1D(new C37375Hoy(C41681s6.A00(c41681s6), null, com.facebook.orca.R.attr._name_removed__res_0x7f0401e8), c44301x5, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37375Hoy c37375Hoy = (C37375Hoy) obj;
        C24750yX.A0G(c37375Hoy, 1);
        c37375Hoy.setOnCheckedChangeListener(c37375Hoy);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37375Hoy c37375Hoy = (C37375Hoy) obj;
        boolean z = this.A02;
        boolean z2 = this.A04;
        boolean z3 = this.A03;
        String strA0O = c41681s6.A0O();
        C40334JAd c40334JAd = this.A00;
        J88 j88 = new J88();
        j88.A01 = strA0O;
        j88.A00 = c40334JAd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ColorStateList colorStateListA0O = (ColorStateList) c41681s6.A0N(j88, strA0O, 0);
        if (colorStateListA0O == null) {
            C40334JAd c40334JAd2 = this.A00;
            C24750yX.A0G(c40334JAd2, 0);
            colorStateListA0O = AbstractC36438HSt.A0O(A05, c40334JAd2.A00(EnumC41571rt.A01), c40334JAd2.A00(EnumC41571rt.A1x));
            c41681s6.A0U(j88, colorStateListA0O, strA0O, 0);
        }
        String strA0O2 = c41681s6.A0O();
        C40334JAd c40334JAd3 = this.A00;
        J87 j87 = new J87();
        j87.A01 = strA0O2;
        j87.A00 = c40334JAd3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ColorStateList colorStateListValueOf = (ColorStateList) c41681s6.A0N(j87, strA0O2, 1);
        if (colorStateListValueOf == null) {
            C40334JAd c40334JAd4 = this.A00;
            C24750yX.A0G(c40334JAd4, 0);
            colorStateListValueOf = ColorStateList.valueOf(c40334JAd4.A00(EnumC41571rt.A0c));
            C24750yX.A0C(colorStateListValueOf);
            c41681s6.A0U(j87, colorStateListValueOf, strA0O2, 1);
        }
        C24750yX.A0G(c37375Hoy, 1);
        C1GB c1gb = c41681s6.A02;
        c37375Hoy.A00 = c1gb == null ? null : ((IV0) c1gb).A01;
        c37375Hoy.setChecked(z);
        c37375Hoy.setEnabled(z2);
        if (!z2) {
            colorStateListA0O = colorStateListValueOf;
        }
        C40877JWf c40877JWf = c37375Hoy.A01;
        if (c40877JWf != null) {
            c40877JWf.A00 = colorStateListA0O;
            c40877JWf.A02 = true;
            C40877JWf.A00(c40877JWf);
        }
        c37375Hoy.setClickable(z3);
        c37375Hoy.setButtonDrawable(C01903.fb4a_material_checkbox);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        CompoundButton compoundButton = (CompoundButton) obj;
        C24750yX.A0G(compoundButton, 1);
        compoundButton.setOnCheckedChangeListener(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37375Hoy c37375Hoy = (C37375Hoy) obj;
        C24750yX.A0G(c37375Hoy, 1);
        c37375Hoy.A00 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IV0 iv0 = (IV0) c1gb;
                C40334JAd c40334JAd = this.A00;
                C40334JAd c40334JAd2 = iv0.A00;
                if (c40334JAd != null) {
                    if (c40334JAd.equals(c40334JAd2)) {
                    }
                } else if (c40334JAd2 != null) {
                    return false;
                }
                if (this.A02 != iv0.A02 || this.A03 != iv0.A03 || this.A04 != iv0.A04) {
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
        return new C37375Hoy(context, null, com.facebook.orca.R.attr._name_removed__res_0x7f0401e8);
    }
}
