package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.K9g */
/* loaded from: classes8.dex */
public final class C42482K9g implements C44F, C4AQ {
    public AnimatorSet A00;
    public J4A A01;
    public J8Y A02;
    public JXI A03;
    public C41681s6 A04;
    public C89744Gn A05;

    /* JADX WARN: Removed duplicated region for block: B:149:0x0065 A[PHI: r1
      0x0065: PHI (r1v25 android.animation.AnimatorSet) = (r1v23 android.animation.AnimatorSet), (r1v22 android.animation.AnimatorSet) binds: [B:173:0x013e, B:148:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C44F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object AOy(C89744Gn c89744Gn, Object obj) {
        float f;
        AnimatorSet.Builder builderPlay;
        ArrayList<Animator> childAnimations;
        C24750yX.A0G(obj, 1);
        if (!(obj instanceof C112665Pu)) {
            if (!(obj instanceof C2KJ)) {
                return null;
            }
            AnimatorSet animatorSet = this.A00;
            if (animatorSet != null && animatorSet.isRunning()) {
                animatorSet.cancel();
            }
            this.A00 = null;
            return null;
        }
        C112665Pu c112665Pu = (C112665Pu) obj;
        MotionEvent motionEventA00 = c112665Pu.A00();
        View viewA01 = c112665Pu.A01();
        if (this.A00 == null) {
            this.A00 = AbstractC36435HSq.A0Q();
        }
        J8Y j8y = this.A02;
        C4A5 c4a5A01 = C41868Jqo.A01();
        int action = motionEventA00.getAction();
        if (action == 0) {
            if (j8y != null && C18N.A1X(c4a5A01, 72340482059080971L)) {
                J4A j4a = new J4A();
                j4a.A02 = j8y;
                j4a.A01 = viewA01;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C41868Jqo.A01();
                long jAxI = mobileConfigUnsafeContext.AxI(72621957035590546L);
                if (jAxI < 0) {
                    jAxI = 0;
                } else if (jAxI > 10000) {
                    jAxI = 10000;
                }
                int iAxI = (int) mobileConfigUnsafeContext.AxI(72621957035721620L);
                if (iAxI < 0) {
                    iAxI = 0;
                } else if (iAxI > 255) {
                    iAxI = 255;
                }
                ValueAnimator duration = AbstractC36437HSs.A0R(j4a.A02.A00(j4a.A01), iAxI).setDuration(jAxI);
                duration.setInterpolator(AbstractC40569JJk.A00);
                C36458HTw.A03(duration, j4a, 5);
                duration.addListener(new C36516HWt(iAxI, 0, j4a));
                j4a.A00 = duration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A01 = j4a;
                int iA08 = C18N.A08(C41868Jqo.A01(), 72621957035656083L);
                ValueAnimator valueAnimator = j4a.A00;
                if (iA08 < 0) {
                    iA08 = 0;
                } else if (iA08 > 5000) {
                    iA08 = 5000;
                }
                valueAnimator.setStartDelay(iA08);
                C0ID.A00(valueAnimator);
            }
            AnimatorSet animatorSet2 = this.A00;
            if (animatorSet2 != null && animatorSet2.isRunning()) {
                animatorSet2.cancel();
            }
            if (j8y != null) {
                C62O c62oA01 = j8y.A01();
                if (j8y.A02) {
                    viewA01.setForeground(c62oA01);
                }
                if (c62oA01 != null) {
                    c62oA01.setAlpha(j8y.A00(viewA01));
                }
            }
            JXI jxi = this.A03;
            if (jxi != null) {
                if (((HTD) C273418w.A0D(new JTH(this.A04).A03)) == null || 1 - jxi.A08.intValue() == 0) {
                    f = 1.0f;
                } else {
                    double dA04 = AbstractC36435HSq.A04(viewA01) / r2.A04();
                    if (dA04 < 0.2d) {
                        f = 0.95f;
                    } else {
                        f = 0.99f;
                        if (dA04 <= 0.4d) {
                            f = 0.97f;
                        }
                    }
                }
                viewA01.setScaleX(f);
                viewA01.setScaleY(f);
                if (AbstractC40393JCk.A00(jxi.A08)) {
                    C41681s6 c41681s6 = this.A04;
                    viewA01.setElevation(AbstractC36435HSq.A02(C41681s6.A00(c41681s6), C41966Jsb.A02(c41681s6).A08(JXI.A09).A00 / 2.0f));
                }
            }
        } else if (action == 1 || action == 3) {
            if (this.A01 != null && C18N.A1X(c4a5A01, 72340482059080971L)) {
                J4A j4a2 = this.A01;
                if (j4a2 != null) {
                    j4a2.A00.cancel();
                }
                this.A01 = null;
            }
            AnimatorSet animatorSet3 = this.A00;
            if (animatorSet3 == null || (childAnimations = animatorSet3.getChildAnimations()) == null || !(!childAnimations.isEmpty())) {
                if ((j8y != null ? j8y.A01() : null) != null) {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) c4a5A01;
                    ValueAnimator duration2 = AbstractC36437HSs.A0R(mobileConfigUnsafeContext2.Ac4(72340482059080971L) ? (int) mobileConfigUnsafeContext2.AxI(72621957035721620L) : j8y.A00(viewA01), 0).setDuration(100L);
                    duration2.setInterpolator(AbstractC40569JJk.A00);
                    C36458HTw.A03(duration2, j8y, 6);
                    C36896Hf6.A00(duration2, j8y, 6);
                    AnimatorSet animatorSet4 = this.A00;
                    if (animatorSet4 != null) {
                        animatorSet4.play(duration2);
                    }
                }
                JXI jxi2 = this.A03;
                if (jxi2 != null) {
                    C41681s6 c41681s62 = this.A04;
                    ObjectAnimator duration3 = ObjectAnimator.ofFloat(viewA01, "scaleX", jxi2.A00(c41681s62)).setDuration(100L);
                    C24750yX.A0C(duration3);
                    duration3.addListener(new Hh4(viewA01, this, 0));
                    Interpolator interpolator = AbstractC40569JJk.A02;
                    duration3.setInterpolator(interpolator);
                    ObjectAnimator duration4 = ObjectAnimator.ofFloat(viewA01, "scaleY", jxi2.A00(c41681s62)).setDuration(100L);
                    C24750yX.A0C(duration4);
                    duration4.addListener(new Hh4(viewA01, this, 1));
                    duration4.setInterpolator(interpolator);
                    AnimatorSet animatorSet5 = this.A00;
                    if (animatorSet5 != null && (builderPlay = animatorSet5.play(duration3)) != null) {
                        builderPlay.with(duration4);
                    }
                    if (AbstractC40393JCk.A00(jxi2.A08)) {
                        int iA00 = C0CS.A00(C41681s6.A00(c41681s62), C41966Jsb.A02(c41681s62).A08(JXI.A09).A00);
                        ObjectAnimator duration5 = ObjectAnimator.ofFloat(viewA01, "elevation", iA00).setDuration(100L);
                        C24750yX.A0C(duration5);
                        duration5.addListener(new C36516HWt(viewA01, iA00, 1));
                        duration5.setInterpolator(AbstractC40569JJk.A01);
                        AnimatorSet animatorSet6 = this.A00;
                        if (animatorSet6 != null) {
                            animatorSet6.play(duration5);
                        }
                    }
                }
                animatorSet3 = this.A00;
                if (animatorSet3 != null) {
                    C0ID.A00(animatorSet3);
                }
            }
        }
        C89744Gn c89744Gn2 = this.A05;
        if (c89744Gn2 == null) {
            return false;
        }
        return c89744Gn2.A00(obj);
    }

    @Override // p000X.C4AQ
    public C44F Amq() {
        return this;
    }
}
