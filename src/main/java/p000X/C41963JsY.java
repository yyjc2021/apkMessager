package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.facebook.messaging.rtc.incall.impl.mediasync.player.MediaSyncPlayerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.JsY */
/* loaded from: classes8.dex */
public final class C41963JsY {
    public int A00;
    public AnimatorSet A01;
    public View A02;
    public View A03;
    public ViewTreeObserver.OnPreDrawListener A04;
    public ViewTreeObserver.OnPreDrawListener A05;
    public C118295hQ A06;
    public MediaSyncPlayerView A07;

    public static Path A00(int i, int i2, int i3, int i4) {
        Path path = new Path();
        path.moveTo(i, i2);
        path.lineTo(i3, i4);
        return path;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:164:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList A01(C41616JkW c41616JkW, C41614JkU c41614JkU, C41963JsY c41963JsY, boolean z) {
        Path pathA00;
        Property property;
        ObjectAnimator objectAnimator;
        Property property2;
        TypeEvaluator c42053Jue;
        Matrix[] matrixArr;
        float fA03 = AbstractC36438HSt.A03(z ? 1 : 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        View view = c41963JsY.A03;
        arrayListA0t.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, view.getAlpha(), fA03));
        Property property3 = View.TRANSLATION_Y;
        float[] fArr = new float[2];
        fArr[0] = view.getTranslationY();
        fArr[1] = z ? 0.0f : -view.getMeasuredHeight();
        arrayListA0t.add(ObjectAnimator.ofFloat(view, (Property<View, Float>) property3, fArr));
        View view2 = c41963JsY.A02;
        arrayListA0t.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.ALPHA, view2.getAlpha(), fA03));
        Property property4 = View.TRANSLATION_Y;
        float[] fArr2 = new float[2];
        fArr2[0] = view2.getTranslationY();
        fArr2[1] = z ? 0.0f : view2.getMeasuredHeight();
        arrayListA0t.add(ObjectAnimator.ofFloat(view2, (Property<View, Float>) property4, fArr2));
        C41614JkU.A00(c41614JkU.A00, c41614JkU, false);
        AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Map map = c41614JkU.A02;
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            View view3 = (View) itA0v.next();
            J3R j3r = (J3R) map.get(view3);
            J3R j3r2 = (J3R) c41614JkU.A01.get(view3);
            if (j3r != null && j3r2 != null) {
                Rect rect = j3r.A01;
                Rect rect2 = j3r2.A01;
                if (rect != null && rect2 != null) {
                    Matrix matrix = j3r.A00;
                    Matrix matrix2 = j3r2.A00;
                    boolean z2 = matrix != null ? matrix.equals(matrix2) : matrix2 == null;
                    if (!rect.equals(rect2) || !z2) {
                        if (view3 instanceof ImageView) {
                            ImageView imageView = (ImageView) view3;
                            Drawable drawable = imageView.getDrawable();
                            int intrinsicWidth = drawable.getIntrinsicWidth();
                            int intrinsicHeight = drawable.getIntrinsicHeight();
                            if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
                                property2 = C41614JkU.A05;
                                c42053Jue = C41614JkU.A03;
                                matrixArr = new Matrix[2];
                                matrix2 = C41614JkU.A04;
                                matrixArr[0] = matrix2;
                            } else {
                                if (matrix == null) {
                                    matrix = C41614JkU.A04;
                                }
                                if (matrix2 == null) {
                                    matrix2 = C41614JkU.A04;
                                }
                                property2 = C41614JkU.A05;
                                property2.set(view3, matrix);
                                c42053Jue = new C42053Jue();
                                matrixArr = new Matrix[2];
                                matrixArr[0] = matrix;
                            }
                            matrixArr[1] = matrix2;
                            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(imageView, (Property<ImageView, V>) property2, c42053Jue, matrixArr);
                            C24750yX.A0C(objectAnimatorOfObject);
                            arrayListA0t2.add(objectAnimatorOfObject);
                        }
                    }
                }
            }
        }
        animatorSetA0Q.playTogether(arrayListA0t2);
        C41616JkW.A00(c41616JkW.A00, c41616JkW, false);
        AnimatorSet animatorSetA0Q2 = AbstractC36435HSq.A0Q();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        Map map2 = c41616JkW.A02;
        Iterator itA0v2 = C18O.A0v(map2);
        while (itA0v2.hasNext()) {
            View view4 = (View) itA0v2.next();
            Rect rect3 = (Rect) map2.get(view4);
            Rect rect4 = (Rect) c41616JkW.A01.get(view4);
            if (rect3 != null && rect4 != null) {
                int i = rect3.left;
                int i2 = rect3.top;
                int i3 = rect3.right;
                int i4 = rect3.bottom;
                int i5 = i3 - i;
                int i6 = i4 - i2;
                int i7 = rect4.left;
                int i8 = rect4.top;
                int i9 = rect4.right;
                int i10 = rect4.bottom;
                int i11 = i9 - i7;
                int i12 = i10 - i8;
                if ((i5 != 0 && i6 != 0) || (i11 != 0 && i12 != 0)) {
                    if (i == i7) {
                        int i13 = i2 != i8 ? 1 : 0;
                        if (i3 != i9 || i4 != i10) {
                            i13++;
                        }
                        if (i13 > 0) {
                            C24750yX.A0G(view4, 0);
                            AbstractC40555JIw.A00.A00(view4, i, i2, i3, i4);
                            if (i13 == 2) {
                                if (i5 == i11 && i6 == i12) {
                                    pathA00 = A00(i, i2, i7, i8);
                                    property = C41616JkW.A05;
                                } else {
                                    J61 j61 = new J61();
                                    j61.A06 = view4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(j61, (Property<J61, V>) C41616JkW.A07, (TypeConverter) null, A00(i, i2, i7, i8));
                                    C24750yX.A0C(objectAnimatorOfObject2);
                                    ObjectAnimator objectAnimatorOfObject3 = ObjectAnimator.ofObject(j61, (Property<J61, V>) C41616JkW.A04, (TypeConverter) null, A00(i3, i4, i9, i10));
                                    C24750yX.A0C(objectAnimatorOfObject3);
                                    AnimatorSet animatorSetA0Q3 = AbstractC36435HSq.A0Q();
                                    AbstractC36436HSr.A0v(objectAnimatorOfObject2, objectAnimatorOfObject3, animatorSetA0Q3);
                                    animatorSetA0Q3.addListener(new C37008Hgx(j61));
                                    objectAnimator = animatorSetA0Q3;
                                    if (view4.getParent() instanceof ViewGroup) {
                                        ViewParent parent = view4.getParent();
                                        C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                                        ViewGroup viewGroup = (ViewGroup) parent;
                                        AbstractC40554JIv.A00(viewGroup, true);
                                        objectAnimator.addListener(new C37014Hh9(viewGroup));
                                    }
                                    arrayListA0t3.add(objectAnimator);
                                }
                            } else if (i == i7 && i2 == i8) {
                                pathA00 = A00(i3, i4, i9, i10);
                                property = C41616JkW.A03;
                            } else {
                                pathA00 = A00(i, i2, i7, i8);
                                property = C41616JkW.A06;
                            }
                            ObjectAnimator objectAnimatorOfObject4 = ObjectAnimator.ofObject(view4, (Property<View, V>) property, (TypeConverter) null, pathA00);
                            C24750yX.A0C(objectAnimatorOfObject4);
                            objectAnimator = objectAnimatorOfObject4;
                            if (view4.getParent() instanceof ViewGroup) {
                            }
                            arrayListA0t3.add(objectAnimator);
                        }
                    }
                }
            }
        }
        animatorSetA0Q2.playTogether(arrayListA0t3);
        arrayListA0t.add(animatorSetA0Q2);
        arrayListA0t.add(animatorSetA0Q);
        return arrayListA0t;
    }

    public static final void A02(C41963JsY c41963JsY) {
        if (c41963JsY.A05 != null) {
            c41963JsY.A07.getViewTreeObserver().removeOnPreDrawListener(c41963JsY.A05);
        }
        if (c41963JsY.A04 != null) {
            c41963JsY.A07.getViewTreeObserver().removeOnPreDrawListener(c41963JsY.A04);
        }
    }

    public static final void A03(C41963JsY c41963JsY) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2 = c41963JsY.A01;
        if (animatorSet2 != null && animatorSet2.isStarted() && (animatorSet = c41963JsY.A01) != null) {
            animatorSet.cancel();
        }
        c41963JsY.A01 = null;
    }

    public final void A04() {
        AnimatorSet animatorSet;
        A02(this);
        AnimatorSet animatorSet2 = this.A01;
        if (animatorSet2 != null && animatorSet2.isStarted() && (animatorSet = this.A01) != null) {
            animatorSet.end();
        }
        this.A01 = null;
    }
}
