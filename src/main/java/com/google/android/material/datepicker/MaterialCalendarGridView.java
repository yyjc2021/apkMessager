package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Adapter;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ListAdapter;
import java.util.Calendar;
import java.util.Iterator;
import p000X.AbstractC17590kg;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36440HSv;
import p000X.AbstractC41945JsE;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0AH;
import p000X.C0DX;
import p000X.C18O;
import p000X.C37280HmL;
import p000X.C37407Hpz;
import p000X.C37434Hqa;
import p000X.C82663sU;
import p000X.JUG;
import p000X.JX3;

/* loaded from: classes8.dex */
public final class MaterialCalendarGridView extends GridView {
    public final Calendar A00;
    public final boolean A01;

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = AbstractC41945JsE.A02(null);
        Context context2 = getContext();
        if (C37434Hqa.A08(context2, R.attr.windowFullscreen)) {
            setNextFocusLeftId(com.facebook.orca.R.id._name_removed__res_0x7f0b03de);
            setNextFocusRightId(com.facebook.orca.R.id._name_removed__res_0x7f0b054e);
        }
        this.A01 = C37434Hqa.A08(context2, com.facebook.orca.R.attr._name_removed__res_0x7f040a32);
        C0AH.A0B(this, new C37407Hpz(this, 14));
    }

    public C37280HmL A00() {
        return (C37280HmL) super.getAdapter();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public /* bridge */ /* synthetic */ Adapter getAdapter() {
        return super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(331470910);
        super.onAttachedToWindow();
        AbstractC17590kg.A00((BaseAdapter) super.getAdapter(), -1683200808);
        C0DX.A0C(1802301946, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed A[PHI: r3
      0x00ed: PHI (r3v8 int) = (r3v6 int), (r3v12 int) binds: [B:39:0x00e9, B:33:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        Object obj;
        int iA01;
        int left;
        int iA012;
        int left2;
        int i;
        int width;
        super.onDraw(canvas);
        C37280HmL c37280HmL = (C37280HmL) super.getAdapter();
        JUG jug = c37280HmL.A01;
        Long item = c37280HmL.getItem(c37280HmL.A03.A01());
        Long item2 = c37280HmL.getItem(AbstractC36440HSv.A09(c37280HmL));
        Iterator it = AnonymousClass001.A0t().iterator();
        while (it.hasNext()) {
            C82663sU c82663sU = (C82663sU) it.next();
            Object obj2 = c82663sU.A00;
            if (obj2 != null && (obj = c82663sU.A01) != null) {
                long jA07 = AnonymousClass001.A07(obj2);
                long jA072 = AnonymousClass001.A07(obj);
                if (item != null && item2 != null) {
                    long jLongValue = item2.longValue();
                    if (jA07 <= jLongValue) {
                        long jLongValue2 = item.longValue();
                        if (jA072 >= jLongValue2) {
                            boolean zA1R = AbstractC93754aD.A1R(getLayoutDirection());
                            if (jA07 < jLongValue2) {
                                iA01 = c37280HmL.A03.A01();
                                if (iA01 % c37280HmL.A03.A02 == 0) {
                                    left = 0;
                                } else {
                                    View childAt = getChildAt(iA01 - 1);
                                    left = !zA1R ? childAt.getRight() : childAt.getLeft();
                                }
                            } else {
                                this.A00.setTimeInMillis(jA07);
                                iA01 = c37280HmL.A03.A01() + (r2.get(5) - 1);
                                View childAt2 = getChildAt(iA01);
                                left = childAt2.getLeft() + AbstractC36435HSq.A0M(childAt2);
                            }
                            if (jA072 > jLongValue) {
                                iA012 = Math.min(AbstractC36440HSv.A09(c37280HmL), getChildCount() - 1);
                                if ((iA012 + 1) % c37280HmL.A03.A02 == 0) {
                                    left2 = getWidth();
                                } else {
                                    View childAt3 = getChildAt(iA012);
                                    left2 = !zA1R ? childAt3.getRight() : childAt3.getLeft();
                                }
                            } else {
                                this.A00.setTimeInMillis(jA072);
                                iA012 = c37280HmL.A03.A01() + (r0.get(5) - 1);
                                View childAt4 = getChildAt(iA012);
                                left2 = childAt4.getLeft() + AbstractC36435HSq.A0M(childAt4);
                            }
                            int itemId = (int) c37280HmL.getItemId(iA012);
                            for (int itemId2 = (int) c37280HmL.getItemId(iA01); itemId2 <= itemId; itemId2++) {
                                int numColumns = getNumColumns() * itemId2;
                                int numColumns2 = (getNumColumns() + numColumns) - 1;
                                View childAt5 = getChildAt(numColumns);
                                int top = childAt5.getTop();
                                JX3 jx3 = jug.A01;
                                int i2 = top + jx3.A04.top;
                                int bottom = childAt5.getBottom() - jx3.A04.bottom;
                                if (zA1R) {
                                    i = left2;
                                    if (iA012 > numColumns2) {
                                        i = 0;
                                    }
                                    if (numColumns <= iA01) {
                                        width = left;
                                    }
                                } else {
                                    i = left;
                                    if (numColumns > iA01) {
                                        i = 0;
                                    }
                                    width = iA012 <= numColumns2 ? left2 : getWidth();
                                }
                                canvas.drawRect(i, i2, width, bottom, jug.A00);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        int iA01;
        int iA06 = C0DX.A06(-1236514159);
        if (z) {
            if (i == 33) {
                iA01 = AbstractC36440HSv.A09((C37280HmL) super.getAdapter());
            } else if (i == 130) {
                iA01 = ((C37280HmL) super.getAdapter()).A03.A01();
            } else {
                super.onFocusChanged(true, i, rect);
            }
            setSelection(iA01);
        } else {
            super.onFocusChanged(false, i, rect);
        }
        C0DX.A0C(-668309057, iA06);
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (super.onKeyDown(i, keyEvent)) {
            if (getSelectedItemPosition() != -1 && getSelectedItemPosition() < ((C37280HmL) super.getAdapter()).A03.A01()) {
                if (19 == i) {
                    setSelection(((C37280HmL) super.getAdapter()).A03.A01());
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.A01) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, AbstractC36436HSr.A06(16777215));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AbsListView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C37280HmL)) {
            throw C18O.A0T("%1$s must have its Adapter set to a %2$s", new Object[]{MaterialCalendarGridView.class.getCanonicalName(), C37280HmL.class.getCanonicalName()});
        }
        super.setAdapter(listAdapter);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < ((C37280HmL) super.getAdapter()).A03.A01()) {
            super.setSelection(((C37280HmL) super.getAdapter()).A03.A01());
        } else {
            super.setSelection(i);
        }
    }

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public /* bridge */ /* synthetic */ ListAdapter getAdapter() {
        return super.getAdapter();
    }

    @Override // android.widget.AdapterView
    public /* bridge */ /* synthetic */ void setAdapter(Adapter adapter) {
        setAdapter((ListAdapter) adapter);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
