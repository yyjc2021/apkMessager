package com.facebook.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;
import p000X.AbstractC22355AkG;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC43441vY;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0X5;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C39247IkO;
import p000X.C43203Kal;
import p000X.HWD;
import p000X.HXP;
import p000X.InterfaceC44224Kt6;

/* loaded from: classes8.dex */
public class CustomViewPager extends HWD implements InterfaceC44224Kt6 {
    public boolean A00;
    public boolean A01;
    public boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A02 = true;
        this.A00 = true;
        if (attributeSet != null) {
            TypedArray typedArrayA0H = AbstractC36436HSr.A0H(context, attributeSet, AbstractC43441vY.A0V);
            this.A02 = typedArrayA0H.getBoolean(2, true);
            this.A00 = typedArrayA0H.getBoolean(0, true);
            this.A01 = typedArrayA0H.getBoolean(1, false);
            typedArrayA0H.recycle();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x005f  */
    @Override // androidx.viewpager.widget.ViewPager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0X(int i) {
        if (this.A00) {
            return super.A0X(i);
        }
        int iA0I = A0I();
        int childCount = getChildCount();
        View[] viewArr = new View[childCount];
        for (int i2 = 0; i2 < childCount; i2++) {
            viewArr[i2] = getChildAt(i2);
        }
        Arrays.sort(viewArr, C43203Kal.A00);
        Integer num = ((HWD) this).A00 == 0.0f ? C0RG.A0C : A0I() > ((HWD) this).A01 ? C0RG.A01 : C0RG.A00;
        int scrollX = getScrollX() + getPaddingLeft();
        int i3 = num == C0RG.A01 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        int i4 = -1;
        int i5 = 0;
        while (true) {
            if (i5 >= childCount) {
                i5 = i4;
                break;
            }
            View view = viewArr[i5];
            if (view == null) {
                throw AnonymousClass001.A0O();
            }
            int left = view.getLeft();
            int iIntValue = num.intValue();
            if (iIntValue == 2) {
                if (left == scrollX) {
                    break;
                }
            } else if (iIntValue != 0) {
                if (left > scrollX && left < i3) {
                    i4 = i5;
                    i3 = left;
                }
            } else if (left >= scrollX || left <= i3) {
            }
            i5++;
        }
        View viewFindNextFocus = null;
        if (i5 != -1) {
            int iA0I2 = A0I();
            if (iA0I2 == iA0I) {
                viewFindNextFocus = viewArr[i5];
            } else {
                int iA0F = iA0I - AbstractC36435HSq.A0F(iA0I2, i5, 0);
                if (iA0F >= 0 && iA0F < childCount) {
                    viewFindNextFocus = viewArr[iA0F];
                }
            }
        }
        if (viewFindNextFocus == null) {
            C18960nH.A0E("CustomViewPager", "arrowScroll tried to scroll when there was no current child.");
            return false;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus == viewFindNextFocus) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            for (Object parent = viewFindFocus.getParent(); parent instanceof ViewGroup; parent = ((View) parent).getParent()) {
                if (parent == viewFindNextFocus) {
                    break;
                }
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AnonymousClass001.A0X(viewFindFocus));
            while (true) {
                Object parent2 = viewFindFocus.getParent();
                if (!(parent2 instanceof ViewGroup)) {
                    break;
                }
                sbA0k.append(" => ");
                sbA0k.append(AnonymousClass001.A0X(parent2));
                viewFindFocus = (View) parent2;
            }
            C18960nH.A0N("CustomViewPager", "arrowScroll tried to find focus based on non-child current focused view %s", sbA0k.toString());
            viewFindFocus = null;
        }
        if (viewFindNextFocus instanceof ViewGroup) {
            viewFindNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) viewFindNextFocus, viewFindFocus, i);
            if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
                return false;
            }
        } else if (viewFindNextFocus.hasFocus()) {
            return false;
        }
        boolean zRequestFocus = viewFindNextFocus.requestFocus();
        if (!zRequestFocus) {
            return zRequestFocus;
        }
        playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        return zRequestFocus;
    }

    @Override // androidx.viewpager.widget.ViewPager
    public boolean A0Y(View view, int i, int i2, int i3, boolean z) {
        FbUserSession fbUserSessionA0H = AbstractC36439HSu.A0H(this);
        Integer num = i > 0 ? C0RG.A0N : C0RG.A0C;
        C24750yX.A0G(fbUserSessionA0H, 0);
        C18P.A1I(view, num);
        return HXP.A01(view, HXP.A00, num, i2, i3, false, false, false, false);
    }

    public void A0Z(View view) {
        super.detachViewFromParent(view);
        requestLayout();
    }

    public void A0a(View view) {
        super.removeDetachedView(view, false);
    }

    @Override // p000X.InterfaceC44224Kt6
    public boolean ADd(Integer num) {
        boolean z;
        if (this instanceof C39247IkO) {
            C39247IkO c39247IkO = (C39247IkO) this;
            C0X5 c0x5A0J = c39247IkO.A0J();
            if (c0x5A0J == null) {
                return false;
            }
            z = true;
            if (SystemClock.uptimeMillis() - c39247IkO.A02 > 1000) {
                int iA0I = c39247IkO.A0I();
                int iIntValue = num.intValue();
                if (iIntValue == 3) {
                    return iA0I > 0;
                }
                if (iIntValue != 2 || iA0I >= c0x5A0J.A0D() - 1) {
                    return false;
                }
            }
        } else {
            if (!this.A02 || A0J() == null) {
                return false;
            }
            z = true;
            if (num != C0RG.A0N || A0I() <= 0) {
                if (num != C0RG.A0C) {
                    return false;
                }
                int iA0I2 = A0I();
                C0X5 c0x5A0J2 = A0J();
                if (c0x5A0J2 != null) {
                    return iA0I2 < c0x5A0J2.A0D() - 1;
                }
                throw AnonymousClass001.A0O();
            }
        }
        return z;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1771698438);
        super.onAttachedToWindow();
        C0DX.A0C(1813742764, iA06);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-72608478);
        super.onDetachedFromWindow();
        C0DX.A0C(1937009758, iA06);
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        boolean zOnInterceptTouchEvent = false;
        C24750yX.A0G(motionEvent, 0);
        if (!this.A02 || (A0I() == 0 && getChildCount() == 0)) {
            return false;
        }
        try {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
            return zOnInterceptTouchEvent;
        } catch (IllegalArgumentException e) {
            C18960nH.A05(CustomViewPager.class, "ViewPager threw an IllegalArgumentException. ", e);
            return zOnInterceptTouchEvent;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int measuredHeight;
        C02M.A05("CustomViewPager.onMeasure", 1935601534);
        try {
            super.onMeasure(i, i2);
            if (!this.A01 || getVisibility() == 8 || getChildCount() == 0) {
                i3 = -940022743;
            } else {
                int measuredHeight2 = AbstractC36436HSr.A0L(0, this).getMeasuredHeight();
                int iA0H = AbstractC36438HSt.A0H(this);
                if (measuredHeight2 <= 0 || measuredHeight2 >= 65535) {
                    if (this instanceof C39247IkO) {
                        if (getChildCount() > 0) {
                            if (A0J() == null) {
                                throw AnonymousClass001.A0O();
                            }
                            A0N(r0.A0D() - 1);
                        }
                        int childCount = getChildCount();
                        measuredHeight = 0;
                        for (int i4 = 0; i4 < childCount; i4++) {
                            AbstractC36436HSr.A0L(i4, this).measure(AbstractC36436HSr.A06(getMeasuredWidth()), View.MeasureSpec.makeMeasureSpec(0, 0));
                            measuredHeight = (int) Math.max(measuredHeight, r2.getMeasuredHeight());
                        }
                    } else {
                        View viewA0L = AbstractC36436HSr.A0L(0, this);
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = viewA0L.getMeasuredHeight();
                        if (measuredHeight <= 0 || measuredHeight >= 65535) {
                            AbstractC36436HSr.A19(viewA0L, AbstractC36438HSt.A0J(this, measuredWidth), Integer.MIN_VALUE, 0);
                            measuredHeight = viewA0L.getMeasuredHeight();
                        }
                    }
                    super.onMeasure(i, AbstractC22355AkG.A00(measuredHeight + iA0H));
                    i3 = -1264335834;
                } else {
                    setMeasuredDimension(getMeasuredWidth(), measuredHeight2 + iA0H);
                    i3 = 1186854203;
                }
            }
            C02M.A00(i3);
        } catch (Throwable th) {
            C02M.A00(-524895099);
            throw th;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int iA05 = C0DX.A05(228490916);
        C24750yX.A0G(motionEvent, 0);
        if (this.A02) {
            try {
                if (A0I() == 0 && getChildCount() == 0) {
                    C0DX.A0B(836576614, iA05);
                    return false;
                }
                boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
                C0DX.A0B(1419761789, iA05);
                return zOnTouchEvent;
            } catch (IllegalArgumentException e) {
                C18960nH.A05(CustomViewPager.class, "ViewPager threw an IllegalArgumentException. ", e);
            }
        }
        C0DX.A0B(1759950141, iA05);
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomViewPager(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A02 = true;
        this.A00 = true;
    }
}
