package com.facebook.messaging.expandablecomponent.dialogfragment;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165597oP;
import p000X.AbstractC165647oU;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C36458HTw;
import p000X.C40615JLg;
import p000X.C42042JuT;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class ExpandableBottomSheetDialogFragmentContainer extends CustomFrameLayout {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public VelocityTracker A04;
    public C40615JLg A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public boolean A0K;
    public boolean A0L;
    public final FrameLayout A0M;
    public final FrameLayout A0N;
    public final LithoView A0O;
    public final Rect A0P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableBottomSheetDialogFragmentContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A00 = 0.6f;
        this.A06 = true;
        this.A0P = AbstractC36435HSq.A0Y();
        A0T(C01932._name_removed__res_0x7f1e01df);
        this.A0O = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b02d0);
        this.A0M = (FrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b02ce);
        this.A0N = (FrameLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b02d1);
        this.A0E = AbstractC36437HSs.A08(context);
    }

    public static final void A00(ExpandableBottomSheetDialogFragmentContainer expandableBottomSheetDialogFragmentContainer, int i) {
        ValueAnimator valueAnimatorA0R = AbstractC36437HSs.A0R(expandableBottomSheetDialogFragmentContainer.getLayoutParams().height, i);
        C24750yX.A0C(valueAnimatorA0R);
        valueAnimatorA0R.setDuration(150L);
        C36458HTw.A03(valueAnimatorA0R, expandableBottomSheetDialogFragmentContainer, 14);
        valueAnimatorA0R.addListener(new C42042JuT(expandableBottomSheetDialogFragmentContainer, i));
        C0ID.A00(valueAnimatorA0R);
    }

    public final void A0U(int i, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        int i2;
        String strA00 = AbstractC165597oP.A00(652);
        if ((z || getLayoutParams().height == this.A01 - this.A03) && !this.A07) {
            layoutParams = getLayoutParams();
            if (layoutParams == null) {
                throw AnonymousClass001.A0R(strA00);
            }
            i2 = this.A01;
        } else {
            layoutParams = getLayoutParams();
            if (layoutParams == null) {
                throw AnonymousClass001.A0R(strA00);
            }
            i2 = this.A02;
        }
        layoutParams.height = i2 - i;
        setLayoutParams(layoutParams);
        this.A03 = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if (r1 != 3) goto L10;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0080  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        FrameLayout frameLayout = this.A0M;
        Rect rect = this.A0P;
        frameLayout.getHitRect(rect);
        int rawY = (int) motionEvent.getRawY();
        int rawX = (int) motionEvent.getRawX();
        boolean zA1R = C18P.A1R(rect, motionEvent);
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    if (rawY < this.A0I) {
                        boolean z = this.A0H - rawY > 30;
                        if (this.A06 && z && !this.A0D && getLayoutParams().height != this.A01 - this.A03 && !this.A09) {
                            motionEvent.setAction(0);
                            this.A0D = true;
                        }
                        if (!this.A0B) {
                            this.A0B = !zA1R;
                            if (!zA1R && this.A0A && !this.A0D && this.A06) {
                                motionEvent.setAction(0);
                                this.A0D = true;
                            }
                        }
                        if (rawY > this.A0I) {
                            boolean z2 = rawY - this.A0H > 30;
                            this.A0C = z2;
                            if (this.A0A && z2 && !this.A0D) {
                                C40615JLg c40615JLg = this.A05;
                                if (c40615JLg == null) {
                                    C24750yX.A0O("delegate");
                                    throw C0RU.createAndThrow();
                                }
                                if (c40615JLg.A00.A1b()) {
                                    motionEvent.setAction(0);
                                    this.A0D = true;
                                }
                            }
                            this.A0I = rawY;
                            this.A0G = rawX;
                        }
                    }
                }
                return super.dispatchTouchEvent(motionEvent);
            }
            this.A0A = false;
            this.A0B = false;
            this.A0C = false;
        } else {
            this.A0A = zA1R;
            this.A0I = rawY;
            this.A0H = rawY;
            this.A0G = rawX;
            this.A0F = rawX;
        }
        this.A0D = false;
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int iA0D = AbstractC36435HSq.A0D(this.A0G, this.A0F);
        if (iA0D <= AbstractC36435HSq.A0D(this.A0I, this.A0H) || iA0D <= this.A0E) {
            if (this.A0A) {
                boolean z2 = this.A0B;
                C40615JLg c40615JLg = this.A05;
                if (c40615JLg == null) {
                    C24750yX.A0O("delegate");
                    throw C0RU.createAndThrow();
                }
                if (c40615JLg.A00.A1b() && this.A0A) {
                    z = true;
                    if (!this.A0C) {
                    }
                    return !z2 ? true : true;
                }
                z = false;
                if (!z2 || z) {
                }
            }
        }
        return false;
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.A01 == 0) {
            int size = View.MeasureSpec.getSize(i2);
            this.A01 = size;
            if (this.A08) {
                if (size > 0) {
                    this.A02 = (int) (size * this.A00);
                    getLayoutParams().height = this.A02;
                } else {
                    this.A08 = true;
                }
                this.A08 = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0136 A[PHI: r3 r4
      0x0136: PHI (r3v3 int) = (r3v2 int), (r3v1 int) binds: [B:89:0x0151, B:85:0x0134] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r4v3 int) = (r4v2 int), (r4v1 int) binds: [B:89:0x0151, B:85:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int iMin;
        int iA05 = C0DX.A05(1790200146);
        boolean z = false;
        i = 0;
        int i = 0;
        z = false;
        int i2 = 0;
        z = false;
        if (motionEvent != null) {
            int rawY = (int) motionEvent.getRawY();
            int actionMasked = motionEvent.getActionMasked();
            if (Integer.valueOf(actionMasked) != null) {
                if (actionMasked == 0) {
                    this.A0J = rawY;
                    VelocityTracker velocityTracker = this.A04;
                    if (velocityTracker == null) {
                        this.A04 = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    C24750yX.A0C(motionEventObtain);
                    AbstractC36438HSt.A18(motionEvent, motionEventObtain);
                    VelocityTracker velocityTracker2 = this.A04;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEventObtain);
                    }
                } else if (actionMasked == 2) {
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    C24750yX.A0C(motionEventObtain2);
                    AbstractC36438HSt.A18(motionEvent, motionEventObtain2);
                    VelocityTracker velocityTracker3 = this.A04;
                    if (velocityTracker3 != null) {
                        velocityTracker3.addMovement(motionEventObtain2);
                    }
                    int iA0D = AbstractC36435HSq.A0D(rawY, this.A0J);
                    int i3 = getLayoutParams().height;
                    int i4 = this.A0J;
                    if (rawY > i4) {
                        iMin = Math.max(i3 - iA0D, 0);
                    } else {
                        iMin = Math.min(i3 + iA0D, (this.A06 ? this.A01 : this.A02) - this.A03);
                    }
                    if (rawY > i4) {
                        boolean z2 = iA0D > 30;
                        if (rawY < i4 && iA0D > 30) {
                            i = 1;
                        }
                        this.A0J = rawY;
                        if (i3 != iMin) {
                            getLayoutParams().height = iMin;
                            requestLayout();
                            if (z2 && !this.A0L) {
                                C40615JLg c40615JLg = this.A05;
                                if (c40615JLg != null) {
                                    c40615JLg.A00.A1W();
                                    this.A0L = true;
                                }
                                C24750yX.A0O("delegate");
                                throw C0RU.createAndThrow();
                            }
                            if (i != 0 && !this.A0K) {
                                C40615JLg c40615JLg2 = this.A05;
                                if (c40615JLg2 != null) {
                                    c40615JLg2.A00.A1V();
                                    this.A0K = true;
                                }
                                C24750yX.A0O("delegate");
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                } else if (actionMasked == 4 || actionMasked == 3 || actionMasked == 1) {
                    MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent);
                    C24750yX.A0C(motionEventObtain3);
                    AbstractC36438HSt.A18(motionEvent, motionEventObtain3);
                    VelocityTracker velocityTracker4 = this.A04;
                    if (velocityTracker4 != null) {
                        velocityTracker4.addMovement(motionEventObtain3);
                    }
                    VelocityTracker velocityTracker5 = this.A04;
                    if (velocityTracker5 != null) {
                        velocityTracker5.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                    }
                    VelocityTracker velocityTracker6 = this.A04;
                    float yVelocity = velocityTracker6 != null ? velocityTracker6.getYVelocity() : 0.0f;
                    VelocityTracker velocityTracker7 = this.A04;
                    if (velocityTracker7 != null) {
                        velocityTracker7.recycle();
                    }
                    this.A04 = null;
                    if (Math.abs(yVelocity) > 200.0f) {
                        if (yVelocity <= 0.0f) {
                            i2 = (this.A06 ? this.A01 : this.A02) - this.A03;
                        }
                        A00(this, i2);
                        C0DX.A0B(-1431207335, iA05);
                        return true;
                    }
                    int i5 = getLayoutParams().height;
                    int i6 = this.A03;
                    int i7 = i5 + i6;
                    int i8 = this.A02;
                    int i9 = this.A01;
                    if (i7 <= i8 + ((i9 - i8) / 4) || !this.A06) {
                        int i10 = getLayoutParams().height;
                        i6 = this.A03;
                        int i11 = i10 + i6;
                        i9 = this.A02;
                        int i12 = i11 >= (i9 * 3) / 4 ? i9 - i6 : 0;
                        A00(this, i12);
                        this.A0L = false;
                        this.A0K = false;
                    }
                }
                z = true;
            }
        }
        C0DX.A0B(-1769965335, iA05);
        return z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableBottomSheetDialogFragmentContainer(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ ExpandableBottomSheetDialogFragmentContainer(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExpandableBottomSheetDialogFragmentContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
