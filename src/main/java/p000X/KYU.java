package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.view.animation.Interpolator;
import com.facebook.common.dextricks.Constants;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* loaded from: classes8.dex */
public final class KYU implements Runnable {
    public static final String __redex_internal_original_name = "FDSPressedStateExperimental$Builder$onBuild$lambda$4$$inlined$tracePoint$3";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ I1O A01;
    public final /* synthetic */ JXI A02;
    public final /* synthetic */ C03G A03;
    public final /* synthetic */ C03G A04;

    public KYU(C41797Jnk c41797Jnk, I1O i1o, JXI jxi, C03G c03g, C03G c03g2) {
        this.A00 = c41797Jnk;
        this.A04 = c03g;
        this.A01 = i1o;
        this.A03 = c03g2;
        this.A02 = jxi;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0128 A[Catch: all -> 0x022e, TryCatch #0 {all -> 0x022e, blocks: (B:2:0x0000, B:14:0x0075, B:36:0x01b5, B:42:0x01e9, B:44:0x01f1, B:45:0x0202, B:49:0x020a, B:51:0x020e, B:53:0x0215, B:54:0x0221, B:18:0x0094, B:21:0x00a9, B:23:0x00b6, B:26:0x0128, B:28:0x0134, B:29:0x013c, B:31:0x0154, B:32:0x0160, B:34:0x0168, B:37:0x01cb, B:38:0x01d8, B:35:0x01a9, B:5:0x0026, B:9:0x003f, B:12:0x005e, B:13:0x0061, B:10:0x0056), top: B:59:0x0000 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        StateListDrawable stateListDrawable;
        int iA03;
        AnimatorSet.Builder builderPlay;
        Integer num;
        try {
            C41797Jnk c41797Jnk = this.A00;
            AbstractC36438HSt.A1M(c41797Jnk, "fds_pressed_state_experimental_click_handler_setup");
            C03G c03g = this.A04;
            I1O i1o = this.A01;
            C41681s6 c41681s6 = ((AbstractC37926I0w) i1o).A05;
            Context contextA00 = C41681s6.A00(c41681s6);
            C37911I0e c37911I0e = ((AbstractC37926I0w) i1o).A00;
            int[] iArr = AbstractC41560Jjc.A02;
            if (c37911I0e == null) {
                stateListDrawable = null;
            } else {
                C62O c62oA0Q = c37911I0e.A0Q();
                stateListDrawable = new StateListDrawable();
                EnumC39897Iwg enumC39897Iwg = c37911I0e.A03;
                int i = c37911I0e.A00;
                Integer num2 = c37911I0e.A04;
                int iOrdinal = enumC39897Iwg.ordinal();
                if (iOrdinal != 5) {
                    if (iOrdinal == 4) {
                        iA03 = AbstractC43351vP.A06(AbstractC41830JpL.A00(AbstractC41813Jo6.A00(num2), AbstractC41813Jo6.A02(num2), AbstractC41813Jo6.A01(num2), i), 38);
                    }
                    c62oA0Q.setAlpha(255);
                    stateListDrawable.addState(AbstractC41560Jjc.A03, c62oA0Q);
                    stateListDrawable.setEnterFadeDuration(0);
                    stateListDrawable.setExitFadeDuration(100);
                } else {
                    iA03 = AbstractC22353AkE.A03(contextA00, EnumC41571rt.A11);
                }
                if (iA03 != 0) {
                    c62oA0Q.setColor(iA03);
                }
                c62oA0Q.setAlpha(255);
                stateListDrawable.addState(AbstractC41560Jjc.A03, c62oA0Q);
                stateListDrawable.setEnterFadeDuration(0);
                stateListDrawable.setExitFadeDuration(100);
            }
            AbstractC88894Cm abstractC88894Cm = (AbstractC88894Cm) this.A03.element;
            abstractC88894Cm.A1a(i1o.A06);
            abstractC88894Cm.A1i(i1o.A07);
            AnimatorSet.Builder builderPlay2 = null;
            abstractC88894Cm.A1f(null);
            JXI jxi = this.A02;
            C37911I0e c37911I0e2 = ((AbstractC37926I0w) i1o).A00;
            StateListAnimator stateListAnimator = null;
            if (jxi != null || c37911I0e2 != null) {
                stateListAnimator = new StateListAnimator();
                AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
                AnimatorSet animatorSetA0Q2 = AbstractC36435HSq.A0Q();
                C4A5 c4a5A00 = C41868Jqo.A00();
                if (c37911I0e2 == null || stateListDrawable == null) {
                    builderPlay = null;
                    if (jxi != null) {
                        EnumC39875IwK enumC39875IwK = jxi.A06;
                        float f = enumC39875IwK.value;
                        Interpolator interpolator = AbstractC41560Jjc.A01;
                        AnimatorSet.Builder builderWith = (builderPlay2 != null ? builderPlay2.with(AbstractC41560Jjc.A00(interpolator, "scaleX", f, 0L)) : animatorSetA0Q.play(AbstractC41560Jjc.A00(interpolator, "scaleX", f, 0L))).with(AbstractC41560Jjc.A00(interpolator, "scaleY", enumC39875IwK.value, 0L));
                        ObjectAnimator objectAnimatorA00 = AbstractC41560Jjc.A00(interpolator, "scaleX", 1.0f, 100L);
                        AnimatorSet.Builder builderWith2 = builderPlay != null ? builderPlay.with(objectAnimatorA00).with(AbstractC41560Jjc.A00(interpolator, "scaleY", 1.0f, 100L)) : animatorSetA0Q2.play(objectAnimatorA00).with(AbstractC41560Jjc.A00(interpolator, "scaleY", 1.0f, 100L));
                        if (AbstractC40393JCk.A00(jxi.A08)) {
                            Context contextA002 = C41681s6.A00(c41681s6);
                            C41966Jsb c41966Jsb = C41922Jrn.A05;
                            C41922Jrn c41922JrnA03 = c41966Jsb.A03(c41681s6);
                            Integer num3 = JXI.A09;
                            float fA02 = AbstractC36435HSq.A02(contextA002, c41922JrnA03.A08(num3).A00 / 2.0f);
                            Interpolator interpolator2 = AbstractC41560Jjc.A00;
                            builderWith.with(AbstractC41560Jjc.A00(interpolator2, "elevation", fA02, 0L));
                            builderWith2.with(AbstractC41560Jjc.A00(interpolator2, "elevation", AbstractC36435HSq.A02(contextA002, c41966Jsb.A03(c41681s6).A08(num3).A00), 100L));
                        }
                    }
                    stateListAnimator.addState(AbstractC41560Jjc.A03, animatorSetA0Q);
                    stateListAnimator.addState(AbstractC41560Jjc.A02, animatorSetA0Q2);
                } else {
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5A00;
                    if (mobileConfigUnsafeContext.Ac4(72340482059080971L)) {
                        int alpha = stateListDrawable.getAlpha();
                        int iAxI = (int) mobileConfigUnsafeContext.AxI(72621957035721620L);
                        int iAxI2 = (int) mobileConfigUnsafeContext.AxI(72621957035656083L);
                        int iAxI3 = (int) mobileConfigUnsafeContext.AxI(72621957035590546L);
                        Interpolator interpolator3 = AbstractC41560Jjc.A00;
                        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(alpha, iAxI);
                        valueAnimatorOfInt.setDuration(iAxI3);
                        valueAnimatorOfInt.setStartDelay(iAxI2);
                        valueAnimatorOfInt.setInterpolator(interpolator3);
                        C36458HTw.A03(valueAnimatorOfInt, stateListDrawable, 7);
                        valueAnimatorOfInt.addListener(new C36516HWt(iAxI, 2, stateListDrawable));
                        builderPlay2 = animatorSetA0Q.play(valueAnimatorOfInt);
                        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iAxI, alpha);
                        valueAnimatorOfInt2.setDuration(100L);
                        valueAnimatorOfInt2.setStartDelay(0L);
                        valueAnimatorOfInt2.setInterpolator(interpolator3);
                        C36458HTw.A03(valueAnimatorOfInt2, stateListDrawable, 7);
                        valueAnimatorOfInt2.addListener(new C36516HWt(alpha, 2, stateListDrawable));
                        builderPlay = animatorSetA0Q2.play(valueAnimatorOfInt2);
                    }
                    if (jxi != null) {
                    }
                    stateListAnimator.addState(AbstractC41560Jjc.A03, animatorSetA0Q);
                    stateListAnimator.addState(AbstractC41560Jjc.A02, animatorSetA0Q2);
                }
            }
            C2G8 c2g8A01 = AnonymousClass205.A01(abstractC88894Cm.A00.A0J());
            c2g8A01.A04 |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
            c2g8A01.A05 = stateListAnimator;
            abstractC88894Cm.A1R(stateListDrawable);
            abstractC88894Cm.A1T((jxi == null || !AbstractC40393JCk.A00(jxi.A08)) ? null : new C37257Hly(C0CS.A00(C41681s6.A00(c41681s6), jxi.A02), 0));
            abstractC88894Cm.A0l((jxi == null || (num = jxi.A08) == null || !AbstractC40393JCk.A00(num)) ? 0.0f : C41966Jsb.A02(c41681s6).A08(JXI.A09).A00);
            AbstractC36438HSt.A1K(c41797Jnk, abstractC88894Cm, "fds_pressed_state_experimental_click_handler_setup", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A00, "fds_pressed_state_experimental_click_handler_setup");
            throw th;
        }
    }
}
