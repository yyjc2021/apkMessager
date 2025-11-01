package p000X;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.widget.ImageView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01903;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IT4 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorFilter A00;

    public IT4() {
        super("TypingItemDotsImageViewComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C18O.A1M(c41681s6, 0, c44301x5);
        HTL htlA0H = AbstractC22355AkG.A0H(653);
        Context context = c41681s6.A0C;
        J5K j5kA1Q = htlA0H.A1Q(context);
        c44301x5.A01 = j5kA1Q.A03;
        int i3 = j5kA1Q.A02;
        C24750yX.A0C(context);
        c44301x5.A00 = i3 + (C0CS.A00(context, 6.0f) * 2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ImageView imageView = (ImageView) obj;
        ColorFilter colorFilter = this.A00;
        C24750yX.A0G(imageView, 1);
        RunnableC37134Hj5 runnableC37134Hj5 = (RunnableC37134Hj5) imageView.getDrawable();
        if (runnableC37134Hj5 != null) {
            if (colorFilter != null) {
                runnableC37134Hj5.setColorFilter(colorFilter);
            }
            runnableC37134Hj5.start();
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37316HnM c37316HnM = (C37316HnM) obj;
        C24750yX.A0G(c37316HnM, 1);
        RunnableC37134Hj5 runnableC37134Hj5 = (RunnableC37134Hj5) c37316HnM.getDrawable();
        if (runnableC37134Hj5 != null) {
            runnableC37134Hj5.setColorFilter(null);
            runnableC37134Hj5.stop();
        }
        c37316HnM.A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                ColorFilter colorFilter = this.A00;
                ColorFilter colorFilter2 = ((IT4) c1gb).A00;
                if (colorFilter != null) {
                    if (!colorFilter.equals(colorFilter2)) {
                    }
                } else if (colorFilter2 != null) {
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

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        float f;
        C24750yX.A0G(context, 0);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(655);
        C37316HnM c37316HnM = new C37316HnM(context);
        AbstractC272018e.A0F(c4mp);
        try {
            RunnableC37134Hj5 runnableC37134Hj5 = new RunnableC37134Hj5();
            runnableC37134Hj5.A00 = context;
            HTL htlA0H = AbstractC22355AkG.A0H(654);
            runnableC37134Hj5.A02 = htlA0H;
            HTL htlA0H2 = AbstractC22355AkG.A0H(653);
            runnableC37134Hj5.A03 = htlA0H2;
            AbstractC272018e.A0F(htlA0H);
            try {
                J2Q j2q = new J2Q();
                j2q.A00 = context;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                runnableC37134Hj5.A06 = j2q;
                runnableC37134Hj5.A04 = htlA0H2.A1Q(context);
                runnableC37134Hj5.A01 = context.getDrawable(C01903.neue_typing_dot);
                int iA00 = C0CS.A00(j2q.A00, 6.0f);
                float[] fArr = AbstractC40572JJn.A00;
                float[] fArr2 = new float[98];
                int i = 0;
                do {
                    f = iA00;
                    fArr2[i] = fArr[i] * f;
                    i++;
                } while (i < 98);
                float[] fArr3 = AbstractC40572JJn.A01;
                float[] fArr4 = new float[98];
                int i2 = 0;
                do {
                    fArr4[i2] = fArr3[i2] * f;
                    i2++;
                } while (i2 < 98);
                float[] fArr5 = AbstractC40572JJn.A02;
                float[] fArr6 = new float[98];
                int i3 = 0;
                do {
                    fArr6[i3] = fArr5[i3] * f;
                    i3++;
                } while (i3 < 98);
                float[][] fArr7 = {fArr2, fArr4, fArr6};
                AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                animatorSetA0Q.setDuration(1633L);
                animatorSetA0Q.addListener(new HUM(animatorSetA0Q, 18));
                float[] fArr8 = fArr7[0];
                ValueAnimator valueAnimator = new ValueAnimator();
                valueAnimator.setFloatValues(Arrays.copyOf(fArr8, fArr8.length));
                valueAnimator.setRepeatCount(-1);
                float[] fArr9 = fArr7[1];
                ValueAnimator valueAnimator2 = new ValueAnimator();
                valueAnimator2.setFloatValues(Arrays.copyOf(fArr9, fArr9.length));
                valueAnimator2.setRepeatCount(-1);
                float[] fArr10 = fArr7[2];
                ValueAnimator valueAnimator3 = new ValueAnimator();
                valueAnimator3.setFloatValues(Arrays.copyOf(fArr10, fArr10.length));
                valueAnimator3.setRepeatCount(-1);
                ValueAnimator[] valueAnimatorArr = {valueAnimator, valueAnimator2, valueAnimator3};
                animatorSetA0Q.playTogether(valueAnimatorArr[0], valueAnimatorArr[1], valueAnimator3);
                C40167J3g c40167J3g = new C40167J3g();
                c40167J3g.A00 = animatorSetA0Q;
                c40167J3g.A01 = valueAnimatorArr;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                runnableC37134Hj5.A05 = c40167J3g;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                c37316HnM.setImageDrawable(runnableC37134Hj5);
                return c37316HnM;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        } catch (Throwable th2) {
            AbstractC272018e.A0D();
            throw th2;
        }
    }
}
