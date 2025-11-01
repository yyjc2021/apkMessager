package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class IT8 extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public IT8() {
        super("FDSProgressRingImpl");
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37104Hib c37104Hib = (C37104Hib) obj;
        C24750yX.A0G(c37104Hib, 1);
        c37104Hib.start();
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37104Hib c37104Hib = (C37104Hib) obj;
        int i = this.A01;
        int i2 = this.A02;
        int i3 = this.A03;
        int i4 = this.A04;
        boolean z = this.A05;
        float f = this.A00;
        C24750yX.A0G(c37104Hib, 1);
        ValueAnimator valueAnimator = c37104Hib.A06;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        c37104Hib.A07 = false;
        c37104Hib.A08 = z;
        if (z) {
            c37104Hib.A06 = null;
        } else {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            c37104Hib.A06 = valueAnimator2;
            valueAnimator2.setInterpolator(C37104Hib.A0H);
            ValueAnimator valueAnimator3 = c37104Hib.A06;
            if (valueAnimator3 != null) {
                float[] fArrA1Y = AbstractC36435HSq.A1Y();
                // fill-array-data instruction
                fArrA1Y[0] = 0.0f;
                fArrA1Y[1] = 1.0f;
                valueAnimator3.setFloatValues(fArrA1Y);
            }
            ValueAnimator valueAnimator4 = c37104Hib.A06;
            if (valueAnimator4 != null) {
                valueAnimator4.addUpdateListener(c37104Hib.A0B);
            }
            ValueAnimator valueAnimator5 = c37104Hib.A06;
            if (valueAnimator5 != null) {
                valueAnimator5.setRepeatCount(-1);
            }
            ValueAnimator valueAnimator6 = c37104Hib.A06;
            if (valueAnimator6 != null) {
                valueAnimator6.setDuration(2000L);
            }
        }
        Paint paint = c37104Hib.A0D;
        AbstractC36435HSq.A1Q(paint);
        float f2 = i4;
        paint.setStrokeWidth(f2);
        c37104Hib.A04 = i2;
        c37104Hib.A03 = i;
        c37104Hib.A05 = i3;
        c37104Hib.A00 = (i3 / 2.0f) - (f2 / 2.0f);
        c37104Hib.A00(f);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37104Hib c37104Hib = (C37104Hib) obj;
        C24750yX.A0G(c37104Hib, 1);
        c37104Hib.stop();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                IT8 it8 = (IT8) c1gb;
                if (this.A05 != it8.A05 || this.A01 != it8.A01 || Float.compare(this.A00, it8.A00) != 0 || this.A02 != it8.A02 || this.A03 != it8.A03 || this.A04 != it8.A04) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new C37104Hib();
    }
}
