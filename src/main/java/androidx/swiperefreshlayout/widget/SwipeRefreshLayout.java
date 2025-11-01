package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.AbsListView;
import android.widget.ListView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.facebook.media.attachment.Kaleidoscope;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC43491ve;
import p000X.AnonymousClass001;
import p000X.C07510Be;
import p000X.C0B7;
import p000X.C0DX;
import p000X.C0JV;
import p000X.C0KX;
import p000X.C43481vd;
import p000X.C43501vf;
import p000X.C43521vh;
import p000X.C4L9;
import p000X.C4ML;
import p000X.C61592qo;
import p000X.InterfaceC09240Jp;

/* loaded from: classes3.dex */
public abstract class SwipeRefreshLayout extends ViewGroup implements InterfaceC09240Jp, C0KX, C0JV {
    public static final int[] A0Y = {R.attr.enabled};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public View A06;
    public Animation A07;
    public Animation A08;
    public Animation A09;
    public C43481vd A0A;
    public C43501vf A0B;
    public C4L9 A0C;
    public boolean A0D;
    public boolean A0E;
    public float A0F;
    public float A0G;
    public float A0H;
    public float A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public Animation.AnimationListener A0M;
    public Animation A0N;
    public boolean A0O;
    public boolean A0P;
    public final Animation A0Q;
    public final Animation A0R;
    public final DecelerateInterpolator A0S;
    public final C07510Be A0T;
    public final C0B7 A0U;
    public final int[] A0V;
    public final int[] A0W;
    public final int[] A0X;

    public SwipeRefreshLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0E = false;
        this.A0H = -1.0f;
        this.A0X = new int[2];
        this.A0W = new int[2];
        this.A0V = new int[2];
        this.A00 = -1;
        this.A0K = -1;
        this.A0M = new Animation.AnimationListener() { // from class: X.1vc
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                C4L9 c4l9;
                SwipeRefreshLayout swipeRefreshLayout = this.A00;
                if (!swipeRefreshLayout.A0E) {
                    swipeRefreshLayout.A05();
                    return;
                }
                C43501vf c43501vf = swipeRefreshLayout.A0B;
                c43501vf.setAlpha(255);
                c43501vf.start();
                if (swipeRefreshLayout.A0D && (c4l9 = swipeRefreshLayout.A0C) != null) {
                    c4l9.COd();
                }
                swipeRefreshLayout.A01 = swipeRefreshLayout.A0A.getTop();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        };
        this.A0Q = new C4ML(this, 1);
        this.A0R = new C4ML(this, 2);
        this.A0L = ViewConfiguration.get(context).getScaledTouchSlop();
        Resources resources = getResources();
        this.A03 = resources.getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.A0S = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        this.A0J = (int) (displayMetrics.density * 40.0f);
        Context context2 = getContext();
        C43481vd c43481vd = new C43481vd(context2);
        Context context3 = c43481vd.getContext();
        float f = context3.getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(AbstractC43491ve.A00);
        c43481vd.A00 = typedArrayObtainStyledAttributes.getColor(0, -328966);
        typedArrayObtainStyledAttributes.recycle();
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        c43481vd.setElevation(f * 4.0f);
        shapeDrawable.getPaint().setColor(c43481vd.A00);
        c43481vd.setBackground(shapeDrawable);
        this.A0A = c43481vd;
        C43501vf c43501vf = new C43501vf(context2);
        this.A0B = c43501vf;
        c43501vf.A00(1);
        this.A0A.setImageDrawable(this.A0B);
        this.A0A.setVisibility(8);
        addView(this.A0A);
        setChildrenDrawingOrderEnabled(true);
        int i = (int) (displayMetrics.density * 64.0f);
        this.A05 = i;
        this.A0H = i;
        this.A0U = new C0B7();
        this.A0T = new C07510Be(this);
        setNestedScrollingEnabled(true);
        int i2 = -this.A0J;
        this.A01 = i2;
        this.A04 = i2;
        A06((this.A02 + ((int) ((i2 - r1) * 1.0f))) - this.A0A.getTop());
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, A0Y);
        setEnabled(typedArrayObtainStyledAttributes2.getBoolean(0, true));
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void A00() {
        if (this.A06 == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.A0A)) {
                    this.A06 = childAt;
                    return;
                }
            }
        }
    }

    private void A01(float f) {
        if (f > this.A0H) {
            A04(true, true);
            return;
        }
        this.A0E = false;
        C43501vf c43501vf = this.A0B;
        C43521vh c43521vh = c43501vf.A05;
        c43521vh.A04 = 0.0f;
        c43521vh.A01 = 0.0f;
        c43501vf.invalidateSelf();
        Animation.AnimationListener animationListener = new Animation.AnimationListener() { // from class: X.8B0
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                this.A00.A07(null);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        };
        this.A02 = this.A01;
        Animation animation = this.A0R;
        animation.reset();
        animation.setDuration(200L);
        animation.setInterpolator(this.A0S);
        C43481vd c43481vd = this.A0A;
        c43481vd.A01 = animationListener;
        c43481vd.clearAnimation();
        c43481vd.startAnimation(animation);
        if (c43521vh.A0F) {
            c43521vh.A0F = false;
        }
        c43501vf.invalidateSelf();
    }

    private void A02(float f) {
        Animation animation;
        Animation animation2;
        C43501vf c43501vf = this.A0B;
        C43521vh c43521vh = c43501vf.A05;
        if (!c43521vh.A0F) {
            c43521vh.A0F = true;
        }
        c43501vf.invalidateSelf();
        float f2 = this.A0H;
        float fMin = Math.min(1.0f, Math.abs(f / f2));
        float fMax = (((float) Math.max(fMin - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float fAbs = Math.abs(f) - f2;
        float f3 = this.A05;
        double dMax = Math.max(0.0f, Math.min(fAbs, f3 * 2.0f) / f3) / 4.0f;
        float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
        int i = this.A04 + ((int) ((f3 * fMin) + (f3 * fPow * 2.0f)));
        C43481vd c43481vd = this.A0A;
        if (c43481vd.getVisibility() != 0) {
            c43481vd.setVisibility(0);
        }
        c43481vd.setScaleX(1.0f);
        c43481vd.setScaleY(1.0f);
        int i2 = c43521vh.A09;
        if (f < f2) {
            final int i3 = 76;
            if (i2 > 76 && ((animation2 = this.A08) == null || !animation2.hasStarted() || animation2.hasEnded())) {
                final int i4 = c43521vh.A09;
                Animation animation3 = new Animation() { // from class: X.5ze
                    @Override // android.view.animation.Animation
                    public void applyTransformation(float f4, Transformation transformation) {
                        this.A02.A0B.setAlpha((int) (i4 + ((i3 - r2) * f4)));
                    }
                };
                animation3.setDuration(300L);
                c43481vd.A01 = null;
                c43481vd.clearAnimation();
                c43481vd.startAnimation(animation3);
                this.A08 = animation3;
            }
        } else {
            final int i5 = 255;
            if (i2 < 255 && ((animation = this.A07) == null || !animation.hasStarted() || animation.hasEnded())) {
                final int i6 = c43521vh.A09;
                Animation animation4 = new Animation() { // from class: X.5ze
                    @Override // android.view.animation.Animation
                    public void applyTransformation(float f4, Transformation transformation) {
                        this.A02.A0B.setAlpha((int) (i6 + ((i5 - r2) * f4)));
                    }
                };
                animation4.setDuration(300L);
                c43481vd.A01 = null;
                c43481vd.clearAnimation();
                c43481vd.startAnimation(animation4);
                this.A07 = animation4;
            }
        }
        float fMin2 = Math.min(0.8f, fMax * 0.8f);
        c43521vh.A04 = 0.0f;
        c43521vh.A01 = fMin2;
        c43501vf.invalidateSelf();
        float fMin3 = Math.min(1.0f, fMax);
        if (fMin3 != c43521vh.A00) {
            c43521vh.A00 = fMin3;
        }
        c43501vf.invalidateSelf();
        c43521vh.A03 = (((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f;
        c43501vf.invalidateSelf();
        A06(i - this.A01);
    }

    @NeverInline
    private void A03(float f) {
        float f2 = this.A0F;
        float f3 = f - f2;
        float f4 = this.A0L;
        if (f3 <= f4 || this.A0O) {
            return;
        }
        this.A0G = f2 + f4;
        this.A0O = true;
        this.A0B.setAlpha(76);
    }

    private void A04(boolean z, boolean z2) {
        if (this.A0E != z) {
            this.A0D = z2;
            A00();
            this.A0E = z;
            if (!z) {
                A07(this.A0M);
                return;
            }
            int i = this.A01;
            Animation.AnimationListener animationListener = this.A0M;
            this.A02 = i;
            Animation animation = this.A0Q;
            animation.reset();
            animation.setDuration(200L);
            animation.setInterpolator(this.A0S);
            if (animationListener != null) {
                this.A0A.A01 = animationListener;
            }
            C43481vd c43481vd = this.A0A;
            c43481vd.clearAnimation();
            c43481vd.startAnimation(animation);
        }
    }

    public void A05() {
        C43481vd c43481vd = this.A0A;
        c43481vd.clearAnimation();
        C43501vf c43501vf = this.A0B;
        c43501vf.stop();
        c43481vd.setVisibility(8);
        c43481vd.getBackground().setAlpha(255);
        c43501vf.setAlpha(255);
        A06(this.A04 - this.A01);
        this.A01 = c43481vd.getTop();
    }

    public void A06(int i) {
        C43481vd c43481vd = this.A0A;
        c43481vd.bringToFront();
        c43481vd.offsetTopAndBottom(i);
        this.A01 = c43481vd.getTop();
    }

    public void A07(Animation.AnimationListener animationListener) {
        Animation animation = new Animation() { // from class: X.5zh
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                this.A00.setAnimationProgress(1.0f - f);
            }
        };
        this.A0N = animation;
        animation.setDuration(150L);
        C43481vd c43481vd = this.A0A;
        c43481vd.A01 = animationListener;
        c43481vd.clearAnimation();
        c43481vd.startAnimation(this.A0N);
    }

    public void A08(boolean z) {
        if (!z || this.A0E == z) {
            if (this.A0E != z) {
                A04(z, false);
                return;
            }
            return;
        }
        this.A0E = z;
        A06((this.A05 + this.A04) - this.A01);
        this.A0D = false;
        Animation.AnimationListener animationListener = this.A0M;
        C43481vd c43481vd = this.A0A;
        c43481vd.setVisibility(0);
        this.A0B.setAlpha(255);
        C4ML c4ml = new C4ML(this, 0);
        this.A09 = c4ml;
        c4ml.setDuration(this.A03);
        if (animationListener != null) {
            c43481vd.A01 = animationListener;
        }
        c43481vd.clearAnimation();
        c43481vd.startAnimation(this.A09);
    }

    public void A09(int... iArr) {
        A00();
        C43501vf c43501vf = this.A0B;
        C43521vh c43521vh = c43501vf.A05;
        c43521vh.A0G = iArr;
        c43521vh.A0C = 0;
        int i = iArr[0];
        c43521vh.A0D = i;
        c43521vh.A0C = 0;
        c43521vh.A0D = i;
        c43501vf.invalidateSelf();
    }

    @Override // p000X.InterfaceC09240Jp
    public void CGz(View view, int[] iArr, int i, int i2, int i3) {
        if (i3 == 0) {
            onNestedPreScroll(view, i, i2, iArr);
        }
    }

    @Override // p000X.InterfaceC09240Jp
    public void CH0(View view, int i, int i2, int i3, int i4, int i5) {
        CH1(view, this.A0V, i, i2, i3, i4, i5);
    }

    @Override // p000X.C0KX
    public void CH1(View view, int[] iArr, int i, int i2, int i3, int i4, int i5) {
        if (i5 == 0) {
            int i6 = iArr[1];
            int[] iArr2 = this.A0W;
            C07510Be.A02(this.A0T, iArr2, iArr, i, i2, i3, i4, 0);
            int i7 = i4 - (iArr[1] - i6);
            if ((i7 == 0 ? i4 + iArr2[1] : i7) < 0) {
                View view2 = this.A06;
                if (view2 instanceof ListView ? ((AbsListView) view2).canScrollList(-1) : view2.canScrollVertically(-1)) {
                    return;
                }
                float fAbs = this.A0I + Math.abs(r11);
                this.A0I = fAbs;
                A02(fAbs);
                iArr[1] = iArr[1] + i7;
            }
        }
    }

    @Override // p000X.InterfaceC09240Jp
    public void CH2(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            onNestedScrollAccepted(view, view2, i);
        }
    }

    @Override // p000X.InterfaceC09240Jp
    public boolean CW0(View view, View view2, int i, int i2) {
        if (i2 == 0) {
            return onStartNestedScroll(view, view2, i);
        }
        return false;
    }

    @Override // p000X.InterfaceC09240Jp
    public void CX3(View view, int i) {
        if (i == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.A0T.A06(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.A0T.A05(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return this.A0T.A08(iArr, iArr2, i, i2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return C07510Be.A02(this.A0T, iArr, null, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        int i3 = this.A0K;
        if (i3 >= 0) {
            if (i2 == i - 1) {
                return i3;
            }
            if (i2 >= i3) {
                return i2 + 1;
            }
        }
        return i2;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        C0B7 c0b7 = this.A0U;
        return c0b7.A01 | c0b7.A00;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.A0T.A01 != null;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.A0T.A02;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1403626149);
        super.onDetachedFromWindow();
        A05();
        C0DX.A0C(-928074462, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int pointerId;
        A00();
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled()) {
            View view = this.A06;
            if (!(view instanceof ListView ? ((AbsListView) view).canScrollList(-1) : view.canScrollVertically(-1)) && !this.A0E && !this.A0P) {
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.A0O = false;
                        this.A00 = pointerId;
                    } else if (actionMasked != 2) {
                        if (actionMasked != 3) {
                            if (actionMasked == 6) {
                                int actionIndex = motionEvent.getActionIndex();
                                pointerId = motionEvent.getPointerId(actionIndex) == this.A00 ? motionEvent.getPointerId(AnonymousClass001.A1O(actionIndex) ? 1 : 0) : -1;
                            }
                        }
                        this.A00 = pointerId;
                    } else {
                        int i = this.A00;
                        if (i == -1) {
                            Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but don't have an active pointer id.");
                            return false;
                        }
                        int iFindPointerIndex = motionEvent.findPointerIndex(i);
                        if (iFindPointerIndex >= 0) {
                            A03(motionEvent.getY(iFindPointerIndex));
                        }
                    }
                    return this.A0O;
                }
                A06(this.A04 - this.A0A.getTop());
                int pointerId2 = motionEvent.getPointerId(0);
                this.A00 = pointerId2;
                this.A0O = false;
                int iFindPointerIndex2 = motionEvent.findPointerIndex(pointerId2);
                if (iFindPointerIndex2 >= 0) {
                    this.A0F = motionEvent.getY(iFindPointerIndex2);
                    return this.A0O;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.A06 == null) {
                A00();
            }
            View view = this.A06;
            if (view != null) {
                int paddingLeft = getPaddingLeft();
                int paddingTop = getPaddingTop();
                view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
                C43481vd c43481vd = this.A0A;
                int measuredWidth2 = c43481vd.getMeasuredWidth();
                int measuredHeight2 = c43481vd.getMeasuredHeight();
                int i5 = measuredWidth / 2;
                int i6 = measuredWidth2 / 2;
                int i7 = this.A01;
                c43481vd.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.A06 == null) {
            A00();
        }
        View view = this.A06;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
            C43481vd c43481vd = this.A0A;
            c43481vd.measure(View.MeasureSpec.makeMeasureSpec(this.A0J, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(this.A0J, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
            this.A0K = -1;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if (getChildAt(i3) == c43481vd) {
                    this.A0K = i3;
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return this.A0T.A05(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        float f;
        if (i2 > 0) {
            float f2 = this.A0I;
            if (f2 > 0.0f) {
                float f3 = i2;
                if (f3 > f2) {
                    iArr[1] = (int) f2;
                    this.A0I = 0.0f;
                    f = 0.0f;
                } else {
                    f = f2 - f3;
                    this.A0I = f;
                    iArr[1] = i2;
                }
                A02(f);
            }
        }
        int[] iArr2 = this.A0X;
        if (dispatchNestedPreScroll(i - iArr[0], i2 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        CH1(view, this.A0V, i, i2, i3, i4, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.A0U.A01 = i;
        startNestedScroll(i & 2);
        this.A0I = 0.0f;
        this.A0P = true;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        boolean z = savedState.A00;
        if (z || this.A0E != z) {
            A08(z);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        return new SavedState(super.onSaveInstanceState(), this.A0E);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (!isEnabled() || this.A0E || (i & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.A0U.A01 = 0;
        this.A0P = false;
        float f = this.A0I;
        if (f > 0.0f) {
            A01(f);
            this.A0I = 0.0f;
        }
        stopNestedScroll();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00cd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int iA1O;
        int iA05 = C0DX.A05(-1478828141);
        int actionMasked = motionEvent.getActionMasked();
        if (isEnabled()) {
            View view = this.A06;
            if (!(view instanceof ListView ? ((AbsListView) view).canScrollList(-1) : view.canScrollVertically(-1)) && !this.A0E && !this.A0P) {
                if (actionMasked == 0) {
                    this.A00 = motionEvent.getPointerId(0);
                    this.A0O = false;
                } else if (actionMasked == 1) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.A00);
                    if (iFindPointerIndex < 0) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_UP event but don't have an active pointer id.");
                        i = 1834935125;
                    } else {
                        if (this.A0O) {
                            float y = (motionEvent.getY(iFindPointerIndex) - this.A0G) * 0.5f;
                            this.A0O = false;
                            A01(y);
                        }
                        this.A00 = -1;
                        i = 586354475;
                    }
                } else if (actionMasked == 2) {
                    int iFindPointerIndex2 = motionEvent.findPointerIndex(this.A00);
                    if (iFindPointerIndex2 < 0) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                        i = 461041156;
                    } else {
                        float y2 = motionEvent.getY(iFindPointerIndex2);
                        A03(y2);
                        if (this.A0O) {
                            float f = (y2 - this.A0G) * 0.5f;
                            if (f > 0.0f) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                                A02(f);
                            } else {
                                i = -1901394204;
                            }
                        }
                    }
                } else if (actionMasked != 3) {
                    if (actionMasked == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        iA1O = actionIndex;
                        if (actionIndex < 0) {
                            Log.e("SwipeRefreshLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                            i = -1429100633;
                        }
                    } else if (actionMasked == 6) {
                        int actionIndex2 = motionEvent.getActionIndex();
                        if (motionEvent.getPointerId(actionIndex2) == this.A00) {
                            iA1O = AnonymousClass001.A1O(actionIndex2);
                        }
                    }
                    this.A00 = motionEvent.getPointerId(iA1O);
                } else {
                    i = 1282040054;
                }
                C0DX.A0B(1011597257, iA05);
                return true;
            }
            i = -1211853393;
        }
        C0DX.A0B(i, iA05);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        View view = this.A06;
        if (view == null || view.isNestedScrollingEnabled()) {
            super.requestDisallowInterceptTouchEvent(z);
            return;
        }
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setAnimationProgress(float f) {
        C43481vd c43481vd = this.A0A;
        c43481vd.setScaleX(f);
        c43481vd.setScaleY(f);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            return;
        }
        A05();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.A0T.A04(z);
    }

    public void setSize(int i) {
        if (i == 0 || i == 1) {
            this.A0J = (int) (getResources().getDisplayMetrics().density * (i == 0 ? 56.0f : 40.0f));
            C43481vd c43481vd = this.A0A;
            c43481vd.setImageDrawable(null);
            C43501vf c43501vf = this.A0B;
            c43501vf.A00(i);
            c43481vd.setImageDrawable(c43501vf);
        }
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return this.A0T.A07(i, 0);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.A0T.A03(0);
    }

    /* loaded from: classes2.dex */
    public final class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new C61592qo(1);
        public final boolean A00;

        public SavedState(Parcel parcel) {
            super(parcel);
            this.A00 = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.A00 ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcelable parcelable, boolean z) {
            super(parcelable);
            this.A00 = z;
        }
    }
}
