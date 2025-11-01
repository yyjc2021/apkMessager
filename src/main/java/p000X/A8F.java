package p000X;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.roster.RosterSheetView$FadingEdgeRecyclerView;
import com.facebook.messaging.rtc.incall.impl.expression.ExpressionList;
import com.facebook.orca.R$dimen.C01882;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes5.dex */
public final class A8F implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: $t */
    public final int f742$t;
    public final Object A00;

    public A8F(Object obj, int i) {
        this.f742$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        BottomSheetBehavior bottomSheetBehavior;
        String str;
        switch (this.f742$t) {
            case 0:
                C9A4 c9a4 = (C9A4) this.A00;
                boolean z = c9a4.A08;
                RosterSheetView$FadingEdgeRecyclerView rosterSheetView$FadingEdgeRecyclerView = c9a4.A04;
                if (!z) {
                    rosterSheetView$FadingEdgeRecyclerView.setVerticalFadingEdgeEnabled(false);
                    return;
                }
                rosterSheetView$FadingEdgeRecyclerView.setVerticalFadingEdgeEnabled(true);
                rosterSheetView$FadingEdgeRecyclerView.setFadingEdgeLength(C0CS.A00(c9a4.getContext(), c9a4.getResources().getDimension(C01882._name_removed__res_0x7f19004e)));
                rosterSheetView$FadingEdgeRecyclerView.A00 = c9a4.A05.A1s() == c9a4.A03.getItemCount() - 1 ? 0.0f : 1.0f;
                return;
            case 1:
                ExpressionList expressionList = (ExpressionList) this.A00;
                float f = RecyclerView.A1F;
                C8JB c8jbA0h = AbstractC165627oS.A0h(expressionList.A05);
                if (c8jbA0h.A02 == C8JC.A07) {
                    C273418w.A0G(c8jbA0h.A0S);
                }
                if (c8jbA0h.A0A(c8jbA0h.A0C()) == 0) {
                    ExpressionList.A00(expressionList);
                    return;
                } else {
                    ExpressionList.A01(expressionList, c8jbA0h.A0A(c8jbA0h.A0C()));
                    expressionList.getViewTreeObserver().removeOnGlobalLayoutListener(expressionList.A03);
                    return;
                }
            default:
                A2C a2c = (A2C) this.A00;
                ViewGroup viewGroup = a2c.A01;
                if (viewGroup != null) {
                    viewGroup.getViewTreeObserver().removeOnGlobalLayoutListener(a2c.A02);
                    a2c.A0S = false;
                    if (a2c.A05 != null && a2c.A0U && (bottomSheetBehavior = a2c.A0J) != null) {
                        ViewGroup viewGroup2 = a2c.A01;
                        if (viewGroup2 == null) {
                            str = "customContainerView";
                        } else {
                            int measuredHeight = viewGroup2.getMeasuredHeight();
                            LithoView lithoView = a2c.A05;
                            if (lithoView == null) {
                                str = "customReactionsTrayContainerView";
                            } else {
                                bottomSheetBehavior.A0D(measuredHeight - lithoView.getMeasuredHeight(), true);
                            }
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    BottomSheetBehavior bottomSheetBehavior2 = a2c.A0J;
                    if (bottomSheetBehavior2 != null) {
                        bottomSheetBehavior2.A0B(4);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
