package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class IV5 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Typeface A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A03;

    public IV5() {
        super("FDSTextInputLabel");
    }

    public static final TextView A05(Context context, Typeface typeface, TextView textView, CharSequence charSequence, int i, boolean z) {
        if (textView == null) {
            textView = new TextView(context);
        }
        if (charSequence != null) {
            textView.setText(charSequence);
            textView.setTypeface(typeface);
            textView.setIncludeFontPadding(false);
            textView.setTextColor(i);
            textView.setTextSize((z ? EnumC39942IxP.A02 : EnumC39942IxP.A03).endValue);
            textView.setLineHeight(C0CS.A02(context, new C41922Jrn(null, C41829JpK.A00).A04(AbstractC41982JtD.A02(z ? EnumC40022Iym.A0O : EnumC40022Iym.A04))));
        }
        return textView;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38704IVt();
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        CharSequence charSequence = this.A02;
        int i3 = this.A00;
        Typeface typeface = this.A01;
        boolean z = this.A03;
        C18O.A1M(c41681s6, 0, c44301x5);
        C24750yX.A0G(typeface, 7);
        TextView textViewA05 = A05(C41681s6.A00(c41681s6), typeface, null, charSequence, i3, z);
        textViewA05.setTextSize(2, (z ? EnumC40022Iym.A0O : EnumC40022Iym.A04).A00(c41681s6));
        textViewA05.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
        c44301x5.A00 = textViewA05.getMeasuredHeight();
        c44301x5.A01 = textViewA05.getMeasuredWidth();
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C38704IVt c38704IVt = (C38704IVt) AbstractC165617oR.A0K(c41681s6);
        TextView textView = (TextView) obj;
        CharSequence charSequence = this.A02;
        int i = this.A00;
        Typeface typeface = this.A01;
        boolean z = this.A03;
        Boolean bool = c38704IVt.A00;
        AbstractC22360AkL.A1N(textView, typeface);
        A05(C41681s6.A00(c41681s6), typeface, textView, charSequence, i, bool != null ? bool.booleanValue() : z);
        Boolean boolValueOf = Boolean.valueOf(z);
        if (bool != null) {
            if (C24750yX.areEqual(boolValueOf, bool)) {
                return;
            }
            EnumC39942IxP enumC39942IxP = z ? EnumC39942IxP.A02 : EnumC39942IxP.A03;
            ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(enumC39942IxP.startValue, enumC39942IxP.endValue);
            valueAnimatorA0R.setDuration(enumC39942IxP.duration);
            valueAnimatorA0R.setInterpolator(enumC39942IxP.interpolator);
            C0ID.A00(valueAnimatorA0R);
            C36458HTw.A03(valueAnimatorA0R, textView, 10);
        }
        if (c41681s6.A02 != null) {
            AbstractC22364AkP.A10(c41681s6, boolValueOf);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C38704IVt) abstractC64162vT).A00 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IV5 iv5 = (IV5) c1gb;
                CharSequence charSequence = this.A02;
                CharSequence charSequence2 = iv5.A02;
                if (charSequence != null) {
                    if (charSequence.equals(charSequence2)) {
                    }
                } else if (charSequence2 != null) {
                    return false;
                }
                if (this.A03 == iv5.A03 && this.A00 == iv5.A00) {
                    Typeface typeface = this.A01;
                    Typeface typeface2 = iv5.A01;
                    if (typeface != null) {
                        if (!typeface.equals(typeface2)) {
                            return false;
                        }
                    } else if (typeface2 != null) {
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
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new TextView(context);
    }
}
