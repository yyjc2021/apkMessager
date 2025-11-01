package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.Property;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IV4 extends AbstractC63432tz {
    public static final int[][] A08 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A00;
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public IV4() {
        super("FDSSwitchImplComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C18O.A1M(c41681s6, 0, c44301x5);
        Property property = SwitchCompat.A0i;
        C37391HpT c37391HpT = new C37391HpT(C41681s6.A00(c41681s6), null);
        if (c37391HpT.A0N) {
            c37391HpT.A0N = false;
            c37391HpT.requestLayout();
        }
        AbstractC36439HSu.A1D(c37391HpT, c44301x5, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37391HpT c37391HpT = (C37391HpT) obj;
        C24750yX.A0G(c37391HpT, 1);
        c37391HpT.setOnCheckedChangeListener(c37391HpT);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws Resources.NotFoundException {
        C37391HpT c37391HpT = (C37391HpT) obj;
        boolean z = this.A05;
        boolean z2 = this.A07;
        boolean z3 = this.A06;
        CharSequence charSequence = this.A04;
        CharSequence charSequence2 = this.A03;
        CharSequence charSequence3 = this.A02;
        String strA0O = c41681s6.A0O();
        C40334JAd c40334JAd = this.A00;
        J8B j8b = new J8B();
        j8b.A01 = strA0O;
        j8b.A00 = c40334JAd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ColorStateList colorStateList = (ColorStateList) c41681s6.A0N(j8b, strA0O, 0);
        if (colorStateList == null) {
            C40334JAd c40334JAd2 = this.A00;
            C24750yX.A0G(c40334JAd2, 1);
            int[][] iArr = A08;
            int iA00 = c40334JAd2.A00(EnumC41571rt.A2B);
            int iA002 = c40334JAd2.A00(EnumC41571rt.A2F);
            EnumC41571rt enumC41571rt = EnumC41571rt.A2D;
            colorStateList = new ColorStateList(iArr, new int[]{iA00, iA002, c40334JAd2.A00(enumC41571rt), c40334JAd2.A00(enumC41571rt)});
            c41681s6.A0U(j8b, colorStateList, strA0O, 0);
        }
        String strA0O2 = c41681s6.A0O();
        C40334JAd c40334JAd3 = this.A00;
        J8C j8c = new J8C();
        j8c.A01 = strA0O2;
        j8c.A00 = c40334JAd3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ColorStateList colorStateList2 = (ColorStateList) c41681s6.A0N(j8c, strA0O2, 1);
        if (colorStateList2 == null) {
            C40334JAd c40334JAd4 = this.A00;
            C24750yX.A0G(c40334JAd4, 1);
            int[][] iArr2 = A08;
            int iA003 = c40334JAd4.A00(EnumC41571rt.A2A);
            int iA004 = c40334JAd4.A00(EnumC41571rt.A2E);
            EnumC41571rt enumC41571rt2 = EnumC41571rt.A2C;
            colorStateList2 = new ColorStateList(iArr2, new int[]{iA003, iA004, c40334JAd4.A00(enumC41571rt2), c40334JAd4.A00(enumC41571rt2)});
            c41681s6.A0U(j8c, colorStateList2, strA0O2, 1);
        }
        C24750yX.A0G(c37391HpT, 1);
        C1GB c1gb = c41681s6.A02;
        c37391HpT.A00 = c1gb == null ? null : ((IV4) c1gb).A01;
        c37391HpT.setChecked(z);
        c37391HpT.setEnabled(z2);
        c37391HpT.setClickable(z3);
        c37391HpT.A0B = colorStateList;
        c37391HpT.A0L = true;
        SwitchCompat.A03(c37391HpT);
        c37391HpT.A0C = colorStateList2;
        c37391HpT.A0M = true;
        SwitchCompat.A04(c37391HpT);
        if (charSequence != null) {
            c37391HpT.A09(charSequence);
        }
        if (charSequence2 != null) {
            c37391HpT.A08(charSequence2);
        }
        if (charSequence3 != null) {
            c37391HpT.setContentDescription(charSequence3);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        CompoundButton compoundButton = (CompoundButton) obj;
        C24750yX.A0G(compoundButton, 1);
        compoundButton.setOnCheckedChangeListener(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37391HpT c37391HpT = (C37391HpT) obj;
        C24750yX.A0G(c37391HpT, 1);
        c37391HpT.A00 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IV4 iv4 = (IV4) c1gb;
                CharSequence charSequence = this.A02;
                CharSequence charSequence2 = iv4.A02;
                if (charSequence != null) {
                    if (charSequence.equals(charSequence2)) {
                    }
                } else if (charSequence2 != null) {
                    return false;
                }
                C40334JAd c40334JAd = this.A00;
                C40334JAd c40334JAd2 = iv4.A00;
                if (c40334JAd != null) {
                    if (!c40334JAd.equals(c40334JAd2)) {
                        return false;
                    }
                } else if (c40334JAd2 != null) {
                    return false;
                }
                if (this.A05 == iv4.A05 && this.A06 == iv4.A06 && this.A07 == iv4.A07) {
                    CharSequence charSequence3 = this.A03;
                    CharSequence charSequence4 = iv4.A03;
                    if (charSequence3 != null) {
                        if (!charSequence3.equals(charSequence4)) {
                            return false;
                        }
                    } else if (charSequence4 != null) {
                        return false;
                    }
                    CharSequence charSequence5 = this.A04;
                    CharSequence charSequence6 = iv4.A04;
                    if (charSequence5 != null) {
                        if (!charSequence5.equals(charSequence6)) {
                            return false;
                        }
                    } else if (charSequence6 != null) {
                        return false;
                    }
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
        C37391HpT c37391HpT = new C37391HpT(context, null);
        if (c37391HpT.A0N) {
            c37391HpT.A0N = false;
            c37391HpT.requestLayout();
        }
        return c37391HpT;
    }
}
