package p000X;

import android.graphics.RectF;
import android.view.View;
import com.google.android.material.tabs.TabLayout;

/* renamed from: X.JcW, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C41121JcW {
    public static RectF A00(View view, TabLayout tabLayout) {
        float left;
        float top;
        float right;
        int bottom;
        if (view == null) {
            return AbstractC36435HSq.A0a();
        }
        if (tabLayout.A0N || !(view instanceof C37327Hne)) {
            left = view.getLeft();
            top = view.getTop();
            right = view.getRight();
            bottom = view.getBottom();
        } else {
            C37327Hne c37327Hne = (C37327Hne) view;
            int i = 0;
            View[] viewArr = {c37327Hne.A02, c37327Hne.A01, null};
            int right2 = 0;
            int left2 = 0;
            boolean z = false;
            do {
                View view2 = viewArr[i];
                if (view2 != null && view2.getVisibility() == 0) {
                    if (z) {
                        left2 = Math.min(left2, view2.getLeft());
                        right2 = Math.max(right2, view2.getRight());
                    } else {
                        left2 = view2.getLeft();
                        right2 = view2.getRight();
                    }
                    z = true;
                }
                i++;
            } while (i < 3);
            int i2 = right2 - left2;
            int i3 = 0;
            View[] viewArr2 = {c37327Hne.A02, c37327Hne.A01, null};
            int bottom2 = 0;
            int top2 = 0;
            boolean z2 = false;
            do {
                View view3 = viewArr2[i3];
                if (view3 != null && view3.getVisibility() == 0) {
                    if (z2) {
                        top2 = Math.min(top2, view3.getTop());
                        bottom2 = Math.max(bottom2, view3.getBottom());
                    } else {
                        top2 = view3.getTop();
                        bottom2 = view3.getBottom();
                    }
                    z2 = true;
                }
                i3++;
            } while (i3 < 3);
            int i4 = bottom2 - top2;
            int iA00 = (int) AbstractC41119JcU.A00(c37327Hne.getContext(), 24);
            if (i2 < iA00) {
                i2 = iA00;
            }
            int left3 = (c37327Hne.getLeft() + c37327Hne.getRight()) / 2;
            int top3 = (c37327Hne.getTop() + c37327Hne.getBottom()) / 2;
            int i5 = i2 / 2;
            int i6 = left3 - i5;
            int i7 = top3 - (i4 / 2);
            int i8 = i5 + left3;
            bottom = top3 + (left3 / 2);
            left = i6;
            top = i7;
            right = i8;
        }
        return AbstractC36435HSq.A0b(left, top, right, bottom);
    }
}
