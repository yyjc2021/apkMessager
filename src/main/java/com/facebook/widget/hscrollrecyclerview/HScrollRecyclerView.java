package com.facebook.widget.hscrollrecyclerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Deprecated;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC43441vY;
import p000X.AbstractC44221ww;
import p000X.AbstractC882949k;
import p000X.AbstractC89334Eq;
import p000X.C02M;
import p000X.C0CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C36749Hce;
import p000X.C4K7;
import p000X.C51543Ov9;
import p000X.InterfaceC55556RkP;

@Deprecated(message = "")
/* loaded from: classes10.dex */
public class HScrollRecyclerView extends RecyclerView implements View.OnTouchListener, InterfaceC55556RkP {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public View.OnTouchListener A08;
    public ViewParent A09;
    public LinearLayoutManager A0A;
    public AbstractC44221ww A0B;
    public AbstractC89334Eq A0C;
    public HScrollLinearLayoutManager A0D;
    public InterfaceC55556RkP A0E;
    public C51543Ov9 A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public final C273418w A0M;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HScrollRecyclerView(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void A00(boolean z) {
        if (!this.A0I && this.A09 == null) {
            ViewParent parent = getParent();
            while (parent != 0 && !RecyclerView.class.isInstance(parent)) {
                parent = parent.getParent();
            }
            this.A09 = (ViewParent) ((View) parent);
            this.A0I = true;
        }
        ViewParent viewParent = this.A09;
        if (viewParent != null) {
            viewParent.requestDisallowInterceptTouchEvent(z);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A0w(int i) {
        super.A0w(i);
        this.A05 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A0z(int i) {
        super.A0z(i);
        this.A05 = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A19(C4K7 c4k7) {
        this.A03 = -1;
        this.A04 = -1;
        if (c4k7 != null) {
            c4k7.hashCode();
        }
        super.A19(c4k7);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0008  */
    @Override // androidx.recyclerview.widget.RecyclerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1G(AbstractC882949k abstractC882949k) {
        boolean z;
        if (abstractC882949k != null) {
            z = abstractC882949k instanceof LinearLayoutManager;
        }
        C0CO.A05(z, "SnapRecyclerView only supports LinearLayoutManager");
        super.A1G(abstractC882949k);
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
        this.A0A = linearLayoutManager;
        this.A07 = linearLayoutManager != null ? linearLayoutManager.A01 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void A1L(AbstractC89334Eq abstractC89334Eq) {
        this.A0C = abstractC89334Eq;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.A07 != 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.A00 = motionEvent.getX();
            this.A01 = motionEvent.getY();
            this.A0K = canScrollHorizontally(1);
            this.A0L = canScrollHorizontally(-1);
            this.A0H = true;
            this.A0J = true;
            A00(true);
        } else if (action != 2) {
            if (action == 3) {
                this.A0J = true;
                A00(false);
            }
        } else if (this.A0H) {
            float x = motionEvent.getX() - this.A00;
            float y = motionEvent.getY() - this.A01;
            float fAbs = Math.abs(x);
            float f = this.A06;
            if (fAbs > f) {
                this.A0H = false;
                this.A0J = x > 0.0f ? this.A0L : this.A0K;
                ViewParent viewParent = this.A09;
                if (viewParent != null) {
                    float fAbs2 = Math.abs(y);
                    if (fAbs2 <= f || fAbs2 <= fAbs) {
                        boolean z = (x <= 0.0f || this.A0A.A1q() != 0) && (x >= 0.0f || this.A0A.A1s() != this.A0A.A0W() - 1);
                        viewParent.requestDisallowInterceptTouchEvent(z);
                    }
                }
            } else {
                A00(false);
            }
        }
        return this.A0J && super.dispatchTouchEvent(motionEvent);
    }

    public final int getOffset() {
        AbstractC44221ww abstractC44221ww = this.A0B;
        if (abstractC44221ww == null || getChildCount() == 0) {
            return 0;
        }
        return abstractC44221ww.A0B(getChildAt(0)) - abstractC44221ww.A06();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C02M.A05("HScrollRecyclerView.onLayout", -821164969);
        try {
            super.onLayout(z, i, i2, i3, i4);
            C02M.A00(-449980715);
        } catch (Throwable th) {
            C02M.A00(-339171426);
            throw th;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        C24750yX.A0I(view, motionEvent);
        if (motionEvent.getActionMasked() == 0) {
            int width = getWidth() / 2;
            int iA0D = Integer.MAX_VALUE;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (AbstractC36435HSq.A0D(width, childAt.getRight() - (childAt.getWidth() / 2)) < iA0D) {
                    iA0D = AbstractC36435HSq.A0D(width, childAt.getRight() - (childAt.getWidth() / 2));
                    this.A05 = AbstractC882949k.A04(childAt);
                }
            }
        }
        View.OnTouchListener onTouchListener = this.A08;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.A08 = onTouchListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HScrollRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0G = true;
        this.A05 = 0;
        this.A06 = 5;
        this.A07 = 0;
        this.A0H = true;
        this.A0I = false;
        this.A0J = true;
        this.A00 = 0.0f;
        this.A01 = 0.0f;
        this.A09 = null;
        this.A0C = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1W);
            this.A0G = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.A0F = new C51543Ov9(this);
        super.setOnTouchListener(this.A0G ? this : null);
        this.A02 = (int) context.getResources().getDimension(2132344938);
        this.A0N = this.A0F;
        this.A04 = -1;
        this.A03 = -1;
        HScrollLinearLayoutManager hScrollLinearLayoutManager = (HScrollLinearLayoutManager) AbstractC272018e.A07(context, 148554);
        this.A0D = hScrollLinearLayoutManager;
        this.A0M = C273518x.A00(16463);
        hScrollLinearLayoutManager.A1y(0);
        A1G(hScrollLinearLayoutManager);
        this.A0B = AbstractC44221ww.A00(hScrollLinearLayoutManager, ((LinearLayoutManager) hScrollLinearLayoutManager).A01);
        setOverScrollMode(2);
        this.A0C = new C36749Hce(this, 9);
        this.A0E = this;
        setNestedScrollingEnabled(false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HScrollRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
