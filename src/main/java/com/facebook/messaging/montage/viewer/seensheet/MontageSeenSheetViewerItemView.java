package com.facebook.messaging.montage.viewer.seensheet;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.facebook.messaging.montage.forked.viewer.footer.AnimatedReactionBar;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.viewer.reaction.MontageReactionBadgeUserTileView;
import com.facebook.orca.R;
import com.facebook.widget.text.BetterTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.ECK;

/* loaded from: classes7.dex */
public final class MontageSeenSheetViewerItemView extends LinearLayout {
    public AnimatedReactionBar A00;
    public MontageUser A01;
    public MontageReactionBadgeUserTileView A02;
    public BetterTextView A03;
    public final C273418w A04;
    public final C273418w A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageSeenSheetViewerItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A05 = C273318u.A00(100264);
        this.A04 = C273318u.A01(context, 101324);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(-170533728);
        super.onFinishInflate();
        this.A02 = (MontageReactionBadgeUserTileView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1808);
        this.A03 = (BetterTextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b109e);
        this.A00 = (AnimatedReactionBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0c8a);
        C0DX.A0C(-1248027133, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageSeenSheetViewerItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageSeenSheetViewerItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageSeenSheetViewerItemView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
