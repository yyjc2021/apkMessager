package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class HUJ extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A01;

    public HUJ() {
        super("TypingDotsComponent");
    }

    public static final ObjectAnimator A05(View view, float[] fArr) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.setTarget(view);
        objectAnimator.setPropertyName("translationY");
        objectAnimator.setFloatValues(Arrays.copyOf(fArr, fArr.length));
        objectAnimator.setRepeatCount(-1);
        return objectAnimator;
    }

    public static C187068r8 A06(C41681s6 c41681s6) {
        return new C187068r8(c41681s6, new HUJ());
    }

    public static final void A07(View view, int i) {
        Drawable background = view.getBackground();
        if (background instanceof ShapeDrawable) {
            ((ShapeDrawable) background).getPaint().setColor(i);
        } else if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(i);
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C42496K9u();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        int i = this.A00;
        boolean z = this.A01;
        Integer numValueOf = Integer.valueOf(i);
        Boolean boolValueOf = Boolean.valueOf(z);
        AnonymousClass260 anonymousClass260 = c41681s6.A05;
        ((C42496K9u) (anonymousClass260 != null ? anonymousClass260.A06 : AbstractC63432tz.A0C(c41681s6))).A01 = numValueOf;
        AnonymousClass260 anonymousClass2602 = c41681s6.A05;
        ((C42496K9u) (anonymousClass2602 != null ? anonymousClass2602.A06 : AbstractC63432tz.A0C(c41681s6))).A00 = boolValueOf;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        C42496K9u c42496K9u = (C42496K9u) interfaceC44101Kr7;
        C42496K9u c42496K9u2 = (C42496K9u) interfaceC44101Kr72;
        c42496K9u.A00 = c42496K9u2.A00;
        c42496K9u.A01 = c42496K9u2.A01;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C18O.A1M(c41681s6, 0, c44301x5);
        Context contextA00 = C41681s6.A00(c41681s6);
        int iA00 = C0CS.A00(contextA00, 2.0f);
        int iA002 = C0CS.A00(contextA00, 6.0f) * 4;
        c44301x5.A01 = (iA00 * 2) + iA002;
        c44301x5.A00 = iA002;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        float f;
        AnimatorSet animatorSet;
        HUL hul = (HUL) obj;
        AnonymousClass260 anonymousClass260 = c41681s6.A05;
        int iIntValue = ((C42496K9u) (anonymousClass260 != null ? anonymousClass260.A06 : AbstractC63432tz.A0C(c41681s6))).A01.intValue();
        AnonymousClass260 anonymousClass2602 = c41681s6.A05;
        boolean zBooleanValue = ((C42496K9u) (anonymousClass2602 != null ? anonymousClass2602.A06 : AbstractC63432tz.A0C(c41681s6))).A00.booleanValue();
        C24750yX.A0G(hul, 1);
        View viewFindViewById = hul.findViewById(R.id._name_removed__res_0x7f0b1650);
        if (viewFindViewById == null) {
            throw C18O.A0V("findViewById:", R.id._name_removed__res_0x7f0b1650);
        }
        View viewFindViewById2 = hul.findViewById(R.id._name_removed__res_0x7f0b1651);
        if (viewFindViewById2 == null) {
            throw C18O.A0V("findViewById:", R.id._name_removed__res_0x7f0b1651);
        }
        View viewFindViewById3 = hul.findViewById(R.id._name_removed__res_0x7f0b1652);
        if (viewFindViewById3 == null) {
            throw C18O.A0V("findViewById:", R.id._name_removed__res_0x7f0b1652);
        }
        A07(viewFindViewById, iIntValue);
        A07(viewFindViewById2, iIntValue);
        A07(viewFindViewById3, iIntValue);
        if (zBooleanValue) {
            hul.A01 = (HUK) AbstractC272018e.A07(AbstractC93734aB.A0B(hul), 114857);
            View viewFindViewById4 = hul.findViewById(R.id._name_removed__res_0x7f0b1650);
            if (viewFindViewById4 == null) {
                throw C18O.A0V("findViewById:", R.id._name_removed__res_0x7f0b1650);
            }
            View viewFindViewById5 = hul.findViewById(R.id._name_removed__res_0x7f0b1651);
            if (viewFindViewById5 == null) {
                throw C18O.A0V("findViewById:", R.id._name_removed__res_0x7f0b1651);
            }
            View viewFindViewById6 = hul.findViewById(R.id._name_removed__res_0x7f0b1652);
            if (viewFindViewById6 == null) {
                throw C18O.A0V("findViewById:", R.id._name_removed__res_0x7f0b1652);
            }
            HUK huk = hul.A01;
            if (huk == null) {
                throw AnonymousClass001.A0O();
            }
            int iA00 = C0CS.A00(huk.A00, 6.0f);
            float[] fArr = AbstractC40573JJp.A00;
            float[] fArr2 = new float[98];
            int i = 0;
            do {
                f = iA00;
                fArr2[i] = fArr[i] * f;
                i++;
            } while (i < 98);
            float[] fArr3 = AbstractC40573JJp.A01;
            float[] fArr4 = new float[98];
            int i2 = 0;
            do {
                fArr4[i2] = fArr3[i2] * f;
                i2++;
            } while (i2 < 98);
            float[] fArr5 = AbstractC40573JJp.A02;
            float[] fArr6 = new float[98];
            int i3 = 0;
            do {
                fArr6[i3] = fArr5[i3] * f;
                i3++;
            } while (i3 < 98);
            float[][] fArr7 = {fArr2, fArr4, fArr6};
            AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
            animatorSetA0Q.setDuration(1633L);
            animatorSetA0Q.addListener(new HUM(animatorSetA0Q, 21));
            animatorSetA0Q.playTogether(A05(viewFindViewById4, fArr7[0]), A05(viewFindViewById5, fArr7[1]), A05(viewFindViewById6, fArr7[2]));
            hul.A00 = animatorSetA0Q;
            C18960nH.A0F("TypingDotsView", AbstractC10760Rg.A1D("mAnimators is created ? ", true));
            if (!hul.isAttachedToWindow() || (animatorSet = hul.A00) == null) {
                return;
            }
            C0ID.A00(animatorSet);
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                HUJ huj = (HUJ) c1gb;
                if (this.A00 != huj.A00 || this.A01 != huj.A01) {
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
        C18960nH.A0F("TypingDotsComponentSpec", "onCreateMountContent is called");
        HUL hul = new HUL(context, null);
        ECH.A06(hul).inflate(C01932._name_removed__res_0x7f1e0795, hul);
        hul.setGravity(17);
        return hul;
    }
}
