package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.List;

/* renamed from: X.Hmo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37300Hmo extends FrameLayout {
    public AnimatorSet A00;
    public Path A01;
    public Path A02;
    public Path A03;
    public PathMeasure A04;
    public PathMeasure A05;
    public PathMeasure A06;
    public Drawable A07;
    public Drawable A08;
    public Drawable A09;
    public PathInterpolator A0A;
    public ImageView A0B;
    public ImageView A0C;
    public ImageView A0D;
    public boolean A0E;

    public static final List A00(ImageView imageView, C37300Hmo c37300Hmo, int i) {
        int i2 = -i;
        int i3 = i2 % 3;
        long j = ((i3 + ((((i3 ^ 3) & ((-i3) | i3)) >> 31) & 3)) * 1600) + 1200;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C42067Jus(imageView, c37300Hmo, new float[2], 5));
        PathInterpolator pathInterpolator = c37300Hmo.A0A;
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setStartDelay(j);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.67f);
        C36458HTw.A03(valueAnimatorOfFloat2, imageView, 65);
        valueAnimatorOfFloat2.setDuration(400L);
        valueAnimatorOfFloat2.setStartDelay(j);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ROTATION, 0.0f, -20.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setStartDelay(j);
        objectAnimatorOfFloat.setInterpolator(pathInterpolator);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.TRANSLATION_Z, 0.0f, -1.0f);
        objectAnimatorOfFloat2.setDuration(10L);
        objectAnimatorOfFloat2.setStartDelay(j);
        int i4 = (i2 + 1) % 3;
        long j2 = ((i4 + (((((-i4) | i4) & (i4 ^ 3)) >> 31) & 3)) * 1600) + 1200;
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.addUpdateListener(new C42067Jus(imageView, c37300Hmo, new float[2], 6));
        valueAnimatorOfFloat3.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat3.setDuration(400L);
        valueAnimatorOfFloat3.setStartDelay(j2);
        Property property = View.ROTATION;
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, -20.0f, 20.0f);
        objectAnimatorOfFloat3.setDuration(400L);
        objectAnimatorOfFloat3.setStartDelay(j2);
        int i5 = (i2 + 2) % 3;
        long j3 = ((i5 + ((((i5 ^ 3) & ((-i5) | i5)) >> 31) & 3)) * 1600) + 1200;
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat4.addUpdateListener(new C42067Jus(imageView, c37300Hmo, new float[2], 7));
        valueAnimatorOfFloat4.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat4.setDuration(400L);
        valueAnimatorOfFloat4.setStartDelay(j3);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 20.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(400L);
        objectAnimatorOfFloat4.setStartDelay(j3);
        objectAnimatorOfFloat4.setInterpolator(pathInterpolator);
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.67f, 1.0f);
        C36458HTw.A03(valueAnimatorOfFloat5, imageView, 66);
        valueAnimatorOfFloat5.setDuration(400L);
        valueAnimatorOfFloat5.setStartDelay(j3);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.TRANSLATION_Z, -1.0f, 0.0f);
        objectAnimatorOfFloat5.setDuration(10L);
        objectAnimatorOfFloat5.setStartDelay(j3);
        return AbstractC16250gj.A1H(valueAnimatorOfFloat, valueAnimatorOfFloat2, objectAnimatorOfFloat, objectAnimatorOfFloat2, valueAnimatorOfFloat3, objectAnimatorOfFloat3, valueAnimatorOfFloat4, objectAnimatorOfFloat4, valueAnimatorOfFloat5, objectAnimatorOfFloat5);
    }
}
