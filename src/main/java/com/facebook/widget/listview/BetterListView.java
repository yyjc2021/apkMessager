package com.facebook.widget.listview;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.Adapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.Deprecated;
import p000X.AbstractC165627oS;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC43441vY;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0Js;
import p000X.C1P1;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27951Br;
import p000X.C37043Hhc;
import p000X.C40191J4f;
import p000X.C40469JFo;
import p000X.C41663JlM;
import p000X.C43771wA;
import p000X.JSy;
import p000X.K13;
import p000X.K1E;
import p000X.K1F;
import p000X.KVQ;

@Deprecated(message = "")
/* loaded from: classes8.dex */
public class BetterListView extends ListView {
    public int A00;
    public int A01;
    public long A02;
    public AbsListView.OnScrollListener A03;
    public C0Js A04;
    public K1E A05;
    public C37043Hhc A06;
    public Runnable A07;
    public MotionEvent A08;
    public ViewTreeObserver.OnPreDrawListener A09;
    public C43771wA A0A;
    public C40469JFo A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public final C273418w A0G;
    public final JSy A0H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetterListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A05 = (K1E) AbstractC272018e.A05(115047);
        this.A0H = new JSy();
        this.A0G = C273518x.A00(16463);
        this.A0F = true;
        A00(context, attributeSet, AbstractC93764aE.A08(context), i);
    }

    private final void A00(Context context, AttributeSet attributeSet, FbUserSession fbUserSession, int i) {
        this.A05 = (K1E) AbstractC272018e.A05(115047);
        this.A04 = (C0Js) C272118f.A01(65754);
        this.A0B = (C40469JFo) AbstractC272018e.A05(115049);
        super.setOnScrollListener(this.A05);
        this.A03 = new K1F(fbUserSession, this);
        this.A07 = new KVQ(fbUserSession, this);
        this.A09 = new K13(this, 3);
        this.A0A = new C43771wA();
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A0A, i, 0);
        typedArrayA0I.getBoolean(0, false);
        typedArrayA0I.recycle();
        setNestedScrollingEnabled(true);
    }

    public static final void A01(BetterListView betterListView) {
        float f;
        float f2;
        MotionEvent motionEvent = betterListView.A08;
        if (motionEvent != null) {
            JSy jSy = betterListView.A0H;
            long jUptimeMillis = SystemClock.uptimeMillis();
            int iMin = Math.min(motionEvent.getPointerCount(), 5);
            for (int i = 0; i < iMin; i++) {
                int pointerId = motionEvent.getPointerId(i);
                jSy.A01[i] = pointerId;
                C41663JlM[] c41663JlMArr = jSy.A03;
                C41663JlM c41663JlM = pointerId < 5 ? c41663JlMArr[pointerId] : c41663JlMArr[5];
                C40191J4f c40191J4f = jSy.A00;
                C1P1 c1p1 = c41663JlM.A00;
                int iA00 = c1p1.A00();
                if (iA00 == 0) {
                    throw new IndexOutOfBoundsException("Can't estimate with no samples");
                }
                int i2 = iA00 - 1;
                int i3 = 0;
                float f3 = 0.0f;
                float f4 = 0.0f;
                float f5 = 0.0f;
                float f6 = 0.0f;
                float f7 = 0.0f;
                float f8 = 0.0f;
                float f9 = 0.0f;
                while (i2 >= 0) {
                    C40191J4f c40191J4f2 = (C40191J4f) c1p1.A02(i2);
                    long j = c40191J4f2.A02;
                    if (j < 0 || jUptimeMillis - j > 100) {
                        break;
                    }
                    float f10 = j - jUptimeMillis;
                    float f11 = C41663JlM.A01[i2];
                    float f12 = f11 * f11;
                    f3 += f12 * f10 * f10;
                    float f13 = f12 * f10;
                    f4 += f13;
                    f5 += 1.0f * f12;
                    float f14 = c40191J4f2.A00;
                    f6 += f13 * f14;
                    f7 += f14 * f12;
                    float f15 = c40191J4f2.A01;
                    f8 += f13 * f15;
                    f9 += f12 * f15;
                    i3++;
                    i2--;
                }
                float f16 = (f3 * f5) - (f4 * f4);
                if (Math.abs(f16) <= 1.0E-4f || i3 < 2) {
                    C40191J4f c40191J4f3 = (C40191J4f) c1p1.A02(i2);
                    f = c40191J4f3.A00;
                    f2 = c40191J4f3.A01;
                } else {
                    float f17 = 1.0f / f16;
                    float f18 = -f4;
                    f = ((f18 * f6) + (f7 * f3)) * f17;
                    f2 = f17 * ((f18 * f8) + (f3 * f9));
                }
                c40191J4f.A00 = f;
                c40191J4f.A01 = f2;
                c40191J4f.A02 = jUptimeMillis;
                MotionEvent.PointerCoords pointerCoords = jSy.A02[i];
                pointerCoords.x = f;
                pointerCoords.y = f2;
            }
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), jUptimeMillis, 2, iMin, jSy.A01, jSy.A02, motionEvent.getMetaState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
            C24750yX.A0C(motionEventObtain);
            MotionEvent motionEvent2 = betterListView.A08;
            C24750yX.A0F(motionEvent2);
            motionEvent2.recycle();
            betterListView.A08 = null;
            betterListView.A0C = true;
            super.onTouchEvent(motionEventObtain);
            betterListView.A0C = false;
            motionEventObtain.recycle();
        }
    }

    public void A04(AbsListView.OnScrollListener onScrollListener) {
        this.A05.A01.put(onScrollListener, AnonymousClass001.A0K());
    }

    @Override // android.widget.ListView
    public void addHeaderView(View view, Object obj, boolean z) {
        C24750yX.A0G(view, 0);
        if (getAdapter() != null) {
            throw AnonymousClass001.A0P("Phones up until 4.4 may crash if addHeaderView is called after setAdapter.  Keep the header permanently added and use visibility instead");
        }
        super.addHeaderView(view, obj, z);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i) {
        if (i < 0) {
            return getChildAt(0) != null && getChildAt(0).getTop() < (getClipToPadding() ? 0 : getPaddingTop());
        }
        return super.canScrollVertically(i);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.dispatchDraw(canvas);
        AbstractC36439HSu.A19(this);
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        C24750yX.A0G(sparseArray, 0);
        if (this.A0F) {
            super.dispatchRestoreInstanceState(sparseArray);
        }
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        C24750yX.A0G(sparseArray, 0);
        if (this.A0F) {
            super.dispatchSaveInstanceState(sparseArray);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.AbsListView, android.view.View
    public void draw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        super.draw(canvas);
        C43771wA c43771wA = this.A0A;
        C24750yX.A0F(c43771wA);
        c43771wA.A00();
    }

    @Override // android.widget.AbsListView
    public void handleDataChanged() {
        super.handleDataChanged();
    }

    public final boolean isAtBottom() {
        return getChildCount() == 0 || (getLastVisiblePosition() == this.A00 - 1 && getChildAt(getChildCount() - 1).getBottom() <= getHeight());
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.A0D;
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void layoutChildren() {
        getFirstVisiblePosition();
        getLastVisiblePosition();
        isStackFromBottom();
        super.layoutChildren();
        this.A00 = getCount();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1871302560);
        getViewTreeObserver().addOnPreDrawListener(this.A09);
        super.onAttachedToWindow();
        this.A0D = true;
        ListAdapter adapter = getAdapter();
        if (adapter != null && this.A06 == null) {
            C37043Hhc c37043Hhc = new C37043Hhc(this);
            this.A06 = c37043Hhc;
            adapter.registerDataSetObserver(c37043Hhc);
        }
        C0DX.A0C(-1240708457, iA06);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        C37043Hhc c37043Hhc;
        int iA06 = C0DX.A06(2088298725);
        this.A0E = true;
        getViewTreeObserver().removeOnPreDrawListener(this.A09);
        super.onDetachedFromWindow();
        ((C27951Br) C273418w.A0D(this.A0G)).A01(this);
        this.A0D = false;
        ListAdapter adapter = getAdapter();
        if (adapter != null && (c37043Hhc = this.A06) != null) {
            adapter.unregisterDataSetObserver(c37043Hhc);
            this.A06 = null;
        }
        this.A0E = false;
        C0DX.A0C(482569917, iA06);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C24750yX.A0G(motionEvent, 0);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(1615667991);
        super.onSizeChanged(i, i2, i3, i4);
        C0DX.A0C(1413651264, iA06);
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        int i;
        int iA09 = AbstractC165627oS.A09(motionEvent, -1792070108);
        if (this.A0C) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
            i = 935684481;
        } else {
            zOnTouchEvent = true;
            if (isEnabled()) {
                JSy jSy = this.A0H;
                int action = motionEvent.getAction() & 255;
                if (action == 0 || action == 5) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i2 = 0; i2 < pointerCount; i2++) {
                        float x = motionEvent.getX(i2);
                        float y = motionEvent.getY(i2);
                        long eventTime = motionEvent.getEventTime();
                        int pointerId = motionEvent.getPointerId(i2);
                        C41663JlM[] c41663JlMArr = jSy.A03;
                        C41663JlM c41663JlM = pointerId < 5 ? c41663JlMArr[pointerId] : c41663JlMArr[5];
                        if ((motionEvent.getActionMasked() == 5 && motionEvent.getActionIndex() == i2) || motionEvent.getActionMasked() == 0) {
                            C1P1 c1p1 = c41663JlM.A00;
                            int iA00 = c1p1.A00();
                            for (int i3 = 0; i3 < iA00; i3++) {
                                ((C40191J4f) c1p1.A02(i3)).A02 = -1L;
                            }
                        }
                        c41663JlM.A00(x, y, eventTime);
                    }
                } else {
                    int pointerCount2 = motionEvent.getPointerCount();
                    int historySize = motionEvent.getHistorySize();
                    for (int i4 = 0; i4 < pointerCount2; i4++) {
                        int pointerId2 = motionEvent.getPointerId(i4);
                        C41663JlM[] c41663JlMArr2 = jSy.A03;
                        C41663JlM c41663JlM2 = pointerId2 < 5 ? c41663JlMArr2[pointerId2] : c41663JlMArr2[5];
                        for (int i5 = 0; i5 < historySize; i5++) {
                            c41663JlM2.A00(motionEvent.getHistoricalX(i4, i5), motionEvent.getHistoricalY(i4, i5), motionEvent.getHistoricalEventTime(i5));
                        }
                        c41663JlM2.A00(motionEvent.getX(i4), motionEvent.getY(i4), motionEvent.getEventTime());
                    }
                }
                int actionMasked = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.A08;
                if (actionMasked == 2) {
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.A08 = MotionEvent.obtain(motionEvent);
                    invalidate();
                    i = -1977027973;
                } else {
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                        this.A08 = null;
                    }
                    zOnTouchEvent = super.onTouchEvent(motionEvent);
                    i = 1590233795;
                }
            } else {
                if (!isClickable() && !isLongClickable()) {
                    zOnTouchEvent = false;
                }
                i = 1664276489;
            }
        }
        C0DX.A0B(i, iA09);
        return zOnTouchEvent;
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView
    public boolean performItemClick(View view, int i, long j) {
        ListAdapter adapter;
        C24750yX.A0G(view, 0);
        if (this.A0E || (adapter = getAdapter()) == null || !adapter.isEnabled(i)) {
            return false;
        }
        return super.performItemClick(view, i, j);
    }

    @Override // android.view.View
    public void restoreHierarchyState(SparseArray sparseArray) {
        C24750yX.A0G(sparseArray, 0);
        super.dispatchRestoreInstanceState(sparseArray);
    }

    @Override // android.view.View
    public void saveHierarchyState(SparseArray sparseArray) {
        C24750yX.A0G(sparseArray, 0);
        super.dispatchSaveInstanceState(sparseArray);
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void setAdapter(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver;
        ListAdapter adapter = getAdapter();
        if (adapter != listAdapter) {
            if (adapter != null && (dataSetObserver = this.A06) != null) {
                adapter.unregisterDataSetObserver(dataSetObserver);
                this.A06 = null;
            }
            if (listAdapter == null) {
                return;
            }
            if (this.A06 == null) {
                C37043Hhc c37043Hhc = new C37043Hhc(this);
                this.A06 = c37043Hhc;
                listAdapter.registerDataSetObserver(c37043Hhc);
            }
        } else if (listAdapter == null) {
            return;
        }
        super.setAdapter(listAdapter);
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        this.A05.A00 = onScrollListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetterListView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A05 = (K1E) AbstractC272018e.A05(115047);
        this.A0H = new JSy();
        this.A0G = C273518x.A00(16463);
        this.A0F = true;
        A00(context, null, AbstractC93764aE.A08(context), 0);
    }

    @Override // android.widget.ListView
    public void addHeaderView(View view) {
        C24750yX.A0G(view, 0);
        if (getAdapter() == null) {
            super.addHeaderView(view);
            return;
        }
        throw AnonymousClass001.A0P("Phones up until 4.4 may crash if addHeaderView is called after setAdapter.  Keep the header permanently added and use visibility instead");
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter adapter) {
        setAdapter((ListAdapter) adapter);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetterListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A05 = (K1E) AbstractC272018e.A05(115047);
        this.A0H = new JSy();
        this.A0G = C273518x.A00(16463);
        this.A0F = true;
        A00(context, attributeSet, AbstractC93764aE.A08(context), 0);
    }
}
