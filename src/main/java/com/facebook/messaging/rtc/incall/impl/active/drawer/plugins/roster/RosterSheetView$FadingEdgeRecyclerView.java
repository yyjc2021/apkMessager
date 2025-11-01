package com.facebook.messaging.rtc.incall.impl.active.drawer.plugins.roster;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes2.dex */
public final class RosterSheetView$FadingEdgeRecyclerView extends BetterRecyclerView {
    public float A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RosterSheetView$FadingEdgeRecyclerView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        return this.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RosterSheetView$FadingEdgeRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RosterSheetView$FadingEdgeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
    }
}
