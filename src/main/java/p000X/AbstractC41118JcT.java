package p000X;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewParent;

/* renamed from: X.JcT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41118JcT {
    public static TouchDelegate A00(View view, int i) {
        return A01(view, view.getParent(), i, i, i, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TouchDelegate A01(View view, ViewParent viewParent, int i, int i2, int i3, int i4) {
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        View view2 = view;
        C24750yX.A0G(viewParent, 1);
        view.getHitRect(rectA0Y);
        while (true) {
            Object parent = view2.getParent();
            if (parent == viewParent || parent == null || !(parent instanceof View)) {
                break;
            }
            view2 = (View) parent;
            rectA0Y.offset(view2.getLeft(), view2.getTop());
        }
        boolean z = viewParent instanceof View;
        int iA00 = 0;
        int left = i == -1 ? z ? view.getLeft() : 0 : C0CS.A00(view.getContext(), i);
        int top = i2 == -1 ? z ? view.getTop() : 0 : C0CS.A00(view.getContext(), i2);
        int width = i3 == -1 ? z ? ((View) viewParent).getWidth() - view.getRight() : 0 : C0CS.A00(view.getContext(), i3);
        if (i4 != -1) {
            iA00 = C0CS.A00(view.getContext(), i4);
        } else if (z) {
            iA00 = ((View) viewParent).getHeight() - view.getBottom();
        }
        rectA0Y.left -= left;
        rectA0Y.top -= top;
        rectA0Y.right += width;
        rectA0Y.bottom += iA00;
        return new TouchDelegate(rectA0Y, view);
    }
}
