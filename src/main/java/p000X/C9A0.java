package p000X;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.9A0 */
/* loaded from: classes5.dex */
public final class C9A0 extends ViewGroup {
    public HashMap A00;
    public HashMap A01;

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onDescendantInvalidated(View view, View view2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Iterator itA0t = C18O.A0t(this.A00);
        if (itA0t.hasNext()) {
            itA0t.next();
            throw AnonymousClass001.A0R("getLeft");
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        String str;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            str = "widthMeasureSpec should be EXACTLY";
        } else {
            if (View.MeasureSpec.getMode(i2) == 1073741824) {
                setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
                Iterator itA0t = C18O.A0t(this.A00);
                if (itA0t.hasNext()) {
                    itA0t.next();
                    throw AnonymousClass001.A0R("remeasure");
                }
                return;
            }
            str = "heightMeasureSpec should be EXACTLY";
        }
        throw AnonymousClass001.A0L(str);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            C58734Tbl c58734Tbl = (C58734Tbl) this.A00.get(childAt);
            if (childAt.isLayoutRequested() && c58734Tbl != null) {
                C58734Tbl.A0C(c58734Tbl, false, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
