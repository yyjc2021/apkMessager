package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* renamed from: X.7ZE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7ZE {
    public final FrameLayout.LayoutParams A00(Context context) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int iA00 = C0CS.A00(context, 50.0f);
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = iA00;
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = iA00;
        layoutParams.gravity = 49;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C0CS.A00(context, 4.0f);
        return layoutParams;
    }
}
