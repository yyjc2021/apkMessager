package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Bwg */
/* loaded from: classes6.dex */
public final class C25442Bwg extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A03;
    public C89744Gn A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25442Bwg() {
        super("Switch");
        this.A06 = true;
    }

    public static BWT A05(C41681s6 c41681s6) {
        C25442Bwg c25442Bwg = new C25442Bwg();
        BWT bwt = new BWT(c25442Bwg, c41681s6, 0, 0);
        bwt.A00 = c25442Bwg;
        bwt.A01 = c41681s6;
        return bwt;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        boolean z = this.A05;
        boolean z2 = this.A06;
        Drawable drawable = this.A02;
        Drawable drawable2 = this.A03;
        C18O.A1M(c41681s6, 0, c44301x5);
        C25829CFx c25829CFx = new C25829CFx(C41681s6.A00(c41681s6));
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            c25829CFx.A0A = drawableMutate;
            drawableMutate.setState(c25829CFx.getDrawableState());
            c25829CFx.requestLayout();
        }
        if (drawable2 != null) {
            Drawable drawableMutate2 = drawable2.mutate();
            c25829CFx.A0B = drawableMutate2;
            drawableMutate2.setState(c25829CFx.getDrawableState());
            c25829CFx.requestLayout();
        }
        c25829CFx.setLayoutParams(new ViewGroup.LayoutParams(i, i2));
        if (c25829CFx.A01) {
            c25829CFx.setChecked(z);
        } else {
            c25829CFx.A02(z);
        }
        c25829CFx.setEnabled(z2);
        c25829CFx.measure(AbstractC53732aN.A00(i), AbstractC53732aN.A00(i2));
        c44301x5.A01 = c25829CFx.getMeasuredWidth();
        c44301x5.A00 = c25829CFx.getMeasuredHeight();
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C25829CFx c25829CFx = (C25829CFx) obj;
        C24750yX.A0I(c41681s6, c25829CFx);
        C1GB c1gb = c41681s6.A02;
        c25829CFx.A00 = c1gb == null ? null : ((C25442Bwg) c1gb).A04;
        c25829CFx.setOnCheckedChangeListener(c25829CFx);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        Drawable drawable;
        Drawable drawable2;
        C25829CFx c25829CFx = (C25829CFx) obj;
        ColorStateList colorStateList = this.A00;
        ColorStateList colorStateList2 = this.A01;
        boolean z = this.A05;
        boolean z2 = this.A06;
        Drawable drawable3 = this.A02;
        Drawable drawable4 = this.A03;
        boolean zA0V = C24750yX.A0V(c41681s6, c25829CFx);
        if (c25829CFx.A01) {
            c25829CFx.setChecked(z);
        } else {
            c25829CFx.A02(z);
        }
        c25829CFx.setEnabled(z2);
        if (drawable3 != null) {
            Drawable drawableMutate = drawable3.mutate();
            c25829CFx.A0A = drawableMutate;
            drawableMutate.setState(c25829CFx.getDrawableState());
            c25829CFx.requestLayout();
        }
        if (drawable4 != null) {
            Drawable drawableMutate2 = drawable4.mutate();
            c25829CFx.A0B = drawableMutate2;
            drawableMutate2.setState(c25829CFx.getDrawableState());
            c25829CFx.requestLayout();
        }
        if (colorStateList != null && (drawable2 = c25829CFx.A0A) != null) {
            drawable2.mutate().setTintList(colorStateList);
            c25829CFx.invalidate();
        }
        if (colorStateList2 != null && (drawable = c25829CFx.A0B) != null) {
            drawable.mutate().setTintList(colorStateList2);
            c25829CFx.invalidate();
        }
        c25829CFx.A01 = zA0V;
        Context context = c41681s6.A0C;
        c25829CFx.A0G = context.getString(2132017801);
        c25829CFx.requestLayout();
        c25829CFx.A0F = context.getString(2132017800);
        c25829CFx.requestLayout();
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C25829CFx c25829CFx = (C25829CFx) obj;
        C24750yX.A0G(c25829CFx, 1);
        c25829CFx.setOnCheckedChangeListener(null);
        c25829CFx.A00 = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0028, code lost:
    
        if (r1.equals(r0) == false) goto L57;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C25442Bwg c25442Bwg = (C25442Bwg) c1gb;
                if (this.A05 == c25442Bwg.A05 && this.A06 == c25442Bwg.A06) {
                    Drawable drawable = this.A02;
                    Drawable drawable2 = c25442Bwg.A02;
                    if (drawable == null) {
                        if (drawable2 != null) {
                            return false;
                        }
                    }
                    ColorStateList colorStateList = this.A00;
                    ColorStateList colorStateList2 = c25442Bwg.A00;
                    if (colorStateList != null) {
                        if (!colorStateList.equals(colorStateList2)) {
                            return false;
                        }
                    } else if (colorStateList2 != null) {
                        return false;
                    }
                    Drawable drawable3 = this.A03;
                    Drawable drawable4 = c25442Bwg.A03;
                    if (drawable3 != null) {
                        if (!drawable3.equals(drawable4)) {
                            return false;
                        }
                    } else if (drawable4 != null) {
                        return false;
                    }
                    ColorStateList colorStateList3 = this.A01;
                    ColorStateList colorStateList4 = c25442Bwg.A01;
                    if (colorStateList3 != null) {
                        if (!colorStateList3.equals(colorStateList4)) {
                            return false;
                        }
                    } else if (colorStateList4 != null) {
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
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new C25829CFx(context);
    }
}
