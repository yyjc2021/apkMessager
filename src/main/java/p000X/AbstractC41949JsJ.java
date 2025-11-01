package p000X;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JsJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41949JsJ {
    public static final ImmutableList A00;
    public static final ImmutableList A01;
    public static final ImmutableList A02;
    public static final ImmutableList A03;
    public static final TimeInterpolator A04;
    public static final TimeInterpolator A05;

    static {
        PathInterpolator pathInterpolator = new PathInterpolator(0.85f, 0.0f, 0.85f, 0.9f);
        A04 = pathInterpolator;
        PathInterpolator pathInterpolator2 = new PathInterpolator(0.1f, 0.0f, 0.0f, 1.0f);
        A05 = pathInterpolator2;
        ImmutableList immutableListM414of = ImmutableList.m414of((Object) new IF5(pathInterpolator2, -2.0f, C09670Ly.A02(375.0d)), (Object) A02(new LinearInterpolator(), 100.0d, -2.0f), (Object) new IF5(pathInterpolator, 0.2f, C09670Ly.A02(310.0d)), (Object) A02(new AccelerateDecelerateInterpolator(), 215.0d, 0.0f));
        C24750yX.A0C(immutableListM414of);
        A01 = immutableListM414of;
        ImmutableList immutableListM414of2 = ImmutableList.m414of((Object) A02(pathInterpolator2, 375.0d, 2.0f), (Object) new IF5(new AccelerateDecelerateInterpolator(), 2.4f, C09670Ly.A02(100.0d)), (Object) new IF5(new AccelerateDecelerateInterpolator(), 0.85f, C09670Ly.A02(310.0d)), (Object) A02(new AccelerateDecelerateInterpolator(), 215.0d, 1.0f));
        C24750yX.A0C(immutableListM414of2);
        A00 = immutableListM414of2;
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) A02(pathInterpolator2, 375.0d, 1.0f), (Object) A02(new LinearInterpolator(), 100.0d, 1.0f), (Object) A02(pathInterpolator, 310.0d, 0.0f));
        C24750yX.A0C(immutableListM413of);
        A02 = immutableListM413of;
        ImmutableList immutableListM413of2 = ImmutableList.m413of((Object) A02(pathInterpolator2, 375.0d, 1.0f), (Object) A02(new LinearInterpolator(), 100.0d, 1.0f), (Object) A02(pathInterpolator, 310.0d, 0.0f));
        C24750yX.A0C(immutableListM413of2);
        A03 = immutableListM413of2;
    }

    public static final AnimatorSet A00(List list, Function1 function1) {
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            IF5 if5 = (IF5) obj;
            arrayListA1R.add(A01(if5.A02, function1, i == 0 ? 0.0f : ((IF5) list.get(i - 1)).A00, if5.A00, if5.A01));
            i = i2;
        }
        AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
        animatorSetA0Q.playSequentially(arrayListA1R);
        return animatorSetA0Q;
    }

    public static final ValueAnimator A01(TimeInterpolator timeInterpolator, Function1 function1, float f, float f2, long j) {
        C43774Kkw c43774Kkw = new C43774Kkw(function1, f2, f, 0);
        float[] fArrA1Y = AbstractC36435HSq.A1Y();
        // fill-array-data instruction
        fArrA1Y[0] = 0.0f;
        fArrA1Y[1] = 1.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArrA1Y);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        C36458HTw.A03(valueAnimatorOfFloat, c43774Kkw, 53);
        return valueAnimatorOfFloat;
    }

    public static IF5 A02(TimeInterpolator timeInterpolator, double d, float f) {
        return new IF5(timeInterpolator, f, C09670Ly.A02(d));
    }
}
