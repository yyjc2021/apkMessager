package com.facebook.messaging.xma.hscroll;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.CustomViewPager;
import p000X.AbstractC165597oP;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC93734aB;
import p000X.AbstractC93764aE;
import p000X.C0CS;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C28231Dh;
import p000X.C37625Hty;
import p000X.C39247IkO;
import p000X.C40682JNz;
import p000X.C40858JVk;
import p000X.ECG;
import p000X.J7W;
import p000X.J8R;
import p000X.K38;
import p000X.KEA;

/* loaded from: classes8.dex */
public final class HScrollAttachmentContainer extends CustomFrameLayout {
    public int A00;
    public Rect A01;
    public C40682JNz A02;
    public C40858JVk A03;
    public J8R A04;
    public C39247IkO A05;
    public J7W A06;
    public String A07;
    public boolean A08;
    public C37625Hty A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HScrollAttachmentContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A00();
    }

    private final void A00() {
        Context contextA0B = AbstractC93734aB.A0B(this);
        this.A09 = (C37625Hty) AbstractC272018e.A07(contextA0B, 114974);
        this.A04 = (J8R) AbstractC272018e.A07(contextA0B, 114972);
        this.A06 = (J7W) AbstractC272018e.A07(contextA0B, 66742);
        this.A03 = (C40858JVk) C28231Dh.A01(contextA0B, 114973);
        this.A01 = AbstractC36435HSq.A0Y();
        this.A00 = C0CS.A00(contextA0B, 4.0f);
        setClipChildren(false);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(contextA0B);
        C39247IkO c39247IkO = new C39247IkO(contextA0B);
        c39247IkO.A02 = 0L;
        c39247IkO.A04 = false;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(contextA0B);
        c39247IkO.A01 = viewConfiguration.getScaledTouchSlop();
        c39247IkO.A00 = viewConfiguration.getScaledPagingTouchSlop();
        c39247IkO.A03 = false;
        this.A05 = c39247IkO;
        ECG.A1A(c39247IkO, -1, -2);
        C39247IkO c39247IkO2 = this.A05;
        String str = "viewPager";
        if (c39247IkO2 != null) {
            ViewGroup.LayoutParams layoutParams = c39247IkO2.getLayoutParams();
            C24750yX.A0C(layoutParams);
            layoutParams.height = 0;
            ((CustomViewPager) c39247IkO2).A01 = true;
            c39247IkO2.setLayoutParams(layoutParams);
            C39247IkO c39247IkO3 = this.A05;
            if (c39247IkO3 != null) {
                c39247IkO3.setClipChildren(false);
                C39247IkO c39247IkO4 = this.A05;
                if (c39247IkO4 != null) {
                    c39247IkO4.A0O(this.A00);
                    C39247IkO c39247IkO5 = this.A05;
                    if (c39247IkO5 != null) {
                        addView(c39247IkO5);
                        C39247IkO c39247IkO6 = this.A05;
                        if (c39247IkO6 != null) {
                            c39247IkO6.A0C = new K38(this, fbUserSessionA08, 1);
                            c39247IkO6.A0T(A0U());
                            J7W j7w = this.A06;
                            if (j7w != null) {
                                j7w.A02 = new KEA(this, 0);
                                return;
                            }
                            str = "xmaLongClickHelper";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final C37625Hty A0U() {
        C37625Hty c37625Hty = this.A09;
        if (c37625Hty != null) {
            return c37625Hty;
        }
        C24750yX.A0O("adapter");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        J7W j7w = this.A06;
        if (j7w != null) {
            return j7w.A00(motionEvent) || super.onInterceptTouchEvent(motionEvent);
        }
        C24750yX.A0O("xmaLongClickHelper");
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) throws Resources.NotFoundException {
        int size = View.MeasureSpec.getSize(i);
        C39247IkO c39247IkO = this.A05;
        if (c39247IkO != null) {
            ViewGroup.LayoutParams layoutParams = c39247IkO.getLayoutParams();
            C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            int i3 = marginLayoutParams.leftMargin;
            int i4 = size - (marginLayoutParams.rightMargin + i3);
            int i5 = i3 / i4;
            if (i3 % i4 > 0) {
                i5++;
            }
            int i6 = size - (i3 + i4);
            int i7 = i6 / i4;
            if (i6 % i4 > 0) {
                i7++;
            }
            C39247IkO c39247IkO2 = this.A05;
            if (c39247IkO2 != null) {
                c39247IkO2.A0N((int) (Math.max(i5, i7) + 1.0d));
                super.onMeasure(i, i2);
                return;
            }
        }
        C24750yX.A0O("viewPager");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        String str;
        boolean zDispatchTouchEvent;
        int i;
        int iA05 = C0DX.A05(-11820465);
        C24750yX.A0G(motionEvent, 0);
        J7W j7w = this.A06;
        if (j7w != null) {
            if (motionEvent.getAction() == 0) {
                j7w.A03 = false;
            }
            C39247IkO c39247IkO = this.A05;
            str = "viewPager";
            if (c39247IkO != null) {
                int x = (int) c39247IkO.getX();
                C39247IkO c39247IkO2 = this.A05;
                if (c39247IkO2 != null) {
                    int scrollX = x - c39247IkO2.getScrollX();
                    C39247IkO c39247IkO3 = this.A05;
                    if (c39247IkO3 != null) {
                        int y = (int) c39247IkO3.getY();
                        C39247IkO c39247IkO4 = this.A05;
                        if (c39247IkO4 != null) {
                            int scrollY = y - c39247IkO4.getScrollY();
                            int iA0D = A0U().A0D();
                            Rect rect = this.A01;
                            if (rect != null) {
                                C39247IkO c39247IkO5 = this.A05;
                                if (c39247IkO5 != null) {
                                    int width = (c39247IkO5.getWidth() * iA0D) + scrollX;
                                    C39247IkO c39247IkO6 = this.A05;
                                    if (c39247IkO6 != null) {
                                        rect.set(scrollX, scrollY, width + (((ViewPager) c39247IkO6).A04 * (iA0D - 1)), c39247IkO6.getHeight() + scrollY);
                                        Rect rect2 = this.A01;
                                        if (rect2 != null) {
                                            if (C18P.A1R(rect2, motionEvent)) {
                                                C39247IkO c39247IkO7 = this.A05;
                                                if (c39247IkO7 != null) {
                                                    float f = -c39247IkO7.getX();
                                                    C39247IkO c39247IkO8 = this.A05;
                                                    if (c39247IkO8 != null) {
                                                        motionEvent.offsetLocation(f, -c39247IkO8.getY());
                                                        C39247IkO c39247IkO9 = this.A05;
                                                        if (c39247IkO9 != null) {
                                                            zDispatchTouchEvent = c39247IkO9.dispatchTouchEvent(motionEvent);
                                                            C39247IkO c39247IkO10 = this.A05;
                                                            if (c39247IkO10 != null) {
                                                                float x2 = c39247IkO10.getX();
                                                                C39247IkO c39247IkO11 = this.A05;
                                                                if (c39247IkO11 != null) {
                                                                    motionEvent.offsetLocation(x2, c39247IkO11.getY());
                                                                    i = 1687287793;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                zDispatchTouchEvent = super.onTouchEvent(motionEvent);
                                                i = -839172170;
                                            }
                                            C0DX.A0B(i, iA05);
                                            return zDispatchTouchEvent;
                                        }
                                    }
                                }
                            }
                            C24750yX.A0O("viewPagerRect");
                        }
                    }
                }
            }
            throw C0RU.createAndThrow();
        }
        str = "xmaLongClickHelper";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HScrollAttachmentContainer(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A00();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HScrollAttachmentContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        A00();
    }
}
