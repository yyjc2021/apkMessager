package com.facebook.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.inputmethod.EditorInfoCompat;
import p000X.AbstractC43441vY;
import p000X.C02M;
import p000X.C135606Xk;
import p000X.HTS;

/* loaded from: classes4.dex */
public class OverlayLayout extends HTS {
    public OverlayLayout(Context context) {
        super(context);
    }

    @Override // p000X.HTS, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C135606Xk;
    }

    @Override // p000X.HTS, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C02M.A05("Overlayout.dispatchDraw", -366479263);
        try {
            super.dispatchDraw(canvas);
            C02M.A00(-101125199);
        } catch (Throwable th) {
            C02M.A00(2022708559);
            throw th;
        }
    }

    @Override // p000X.HTS, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C135606Xk(-1, -1);
    }

    @Override // p000X.HTS, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        C135606Xk c135606Xk = new C135606Xk(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1o);
        c135606Xk.A04 = typedArrayObtainStyledAttributes.getBoolean(2, false);
        c135606Xk.A01 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        c135606Xk.A00 = typedArrayObtainStyledAttributes.getInt(0, 129);
        c135606Xk.A02 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
        c135606Xk.A03 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
        typedArrayObtainStyledAttributes.recycle();
        return c135606Xk;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c5  */
    @Override // p000X.HTS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void layoutChild(int i, int i2, int i3, int i4, View view) {
        View viewFindViewById;
        int i5;
        int i6;
        C135606Xk c135606Xk = (C135606Xk) view.getLayoutParams();
        if (!c135606Xk.A04) {
            super.layoutChild(i, i2, i3, i4, view);
            return;
        }
        int i7 = c135606Xk.A01;
        if (i7 == -1 || (viewFindViewById = findViewById(i7)) == null) {
            return;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        viewFindViewById.getLocationInWindow(iArr);
        getLocationInWindow(iArr2);
        int i8 = iArr[0] - iArr2[0];
        int i9 = iArr[1] - iArr2[1];
        Rect rect = new Rect(i8, i9, (viewFindViewById.getRight() - viewFindViewById.getLeft()) + i8, (viewFindViewById.getBottom() - viewFindViewById.getTop()) + i9);
        int i10 = c135606Xk.A00;
        int i11 = c135606Xk.A02;
        int i12 = c135606Xk.A03;
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int iCenterX = (i10 & 256) == 256 ? rect.centerX() : (i10 & 128) == 128 ? rect.left : (i10 & 512) == 512 ? rect.right : i;
        if ((i10 & 2) != 2) {
            if ((i10 & 1) == 1) {
                iCenterX += ((ViewGroup.MarginLayoutParams) c135606Xk).leftMargin;
            } else if ((i10 & 4) == 4) {
                i5 = ((ViewGroup.MarginLayoutParams) c135606Xk).rightMargin + measuredWidth;
            }
            int iCenterY = (i10 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 2048 ? rect.centerY() : (i10 & 1024) == 1024 ? rect.top : (i10 & 4096) == 4096 ? rect.bottom : i3;
            if ((i10 & 16) == 16) {
                if ((i10 & 8) == 8) {
                    iCenterY += ((ViewGroup.MarginLayoutParams) c135606Xk).topMargin;
                } else if ((i10 & 32) == 32) {
                    i6 = ((ViewGroup.MarginLayoutParams) c135606Xk).bottomMargin + measuredHeight;
                }
                int i13 = iCenterX + i11;
                int i14 = iCenterY + i12;
                view.layout(Math.max(i13, i), Math.max(i14, i3), Math.min(i13 + measuredWidth, i2), Math.min(i14 + measuredHeight, i4));
            }
            i6 = ((((ViewGroup.MarginLayoutParams) c135606Xk).topMargin + measuredHeight) + ((ViewGroup.MarginLayoutParams) c135606Xk).bottomMargin) / 2;
            iCenterY -= i6;
            int i132 = iCenterX + i11;
            int i142 = iCenterY + i12;
            view.layout(Math.max(i132, i), Math.max(i142, i3), Math.min(i132 + measuredWidth, i2), Math.min(i142 + measuredHeight, i4));
        }
        i5 = ((((ViewGroup.MarginLayoutParams) c135606Xk).leftMargin + measuredWidth) + ((ViewGroup.MarginLayoutParams) c135606Xk).rightMargin) / 2;
        iCenterX -= i5;
        if ((i10 & EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH) != 2048) {
        }
        if ((i10 & 16) == 16) {
        }
        iCenterY -= i6;
        int i1322 = iCenterX + i11;
        int i1422 = iCenterY + i12;
        view.layout(Math.max(i1322, i), Math.max(i1422, i3), Math.min(i1322 + measuredWidth, i2), Math.min(i1422 + measuredHeight, i4));
    }

    @Override // p000X.HTS, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C02M.A05("Overlayout.onLayout", 313549092);
        try {
            super.onLayout(z, i, i2, i3, i4);
            C02M.A00(-3336862);
        } catch (Throwable th) {
            C02M.A00(151517817);
            throw th;
        }
    }

    @Override // p000X.HTS, android.view.View
    public void onMeasure(int i, int i2) {
        C02M.A05("Overlayout.onMeasure", 190722782);
        try {
            super.onMeasure(i, i2);
            C02M.A00(62115612);
        } catch (Throwable th) {
            C02M.A00(-2119253687);
            throw th;
        }
    }

    public OverlayLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // p000X.HTS, android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C135606Xk(layoutParams);
    }

    public OverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
