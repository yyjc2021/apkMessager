package com.facebook.messaging.montage.viewer.seensheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.messaging.montage.forked.viewer.footer.AnimatedReactionBar;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.viewer.reaction.MontageReactionBadgeUserTileView;
import com.facebook.orca.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC93754aD;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34012G0c;
import p000X.C34640Gcq;
import p000X.ECK;
import p000X.ViewOnClickListenerC34510Gai;

/* loaded from: classes7.dex */
public final class MontageSeenByListItemView extends LinearLayout {
    public View A00;
    public TextView A01;
    public TextView A02;
    public AnimatedReactionBar A03;
    public MontageUser A04;
    public MontageReactionBadgeUserTileView A05;
    public C34012G0c A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MontageSeenByListItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A09 = C273318u.A00(100264);
        this.A07 = C273318u.A01(context, 100180);
        this.A08 = C273318u.A01(context, 101324);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        int iA06 = C0DX.A06(572553236);
        super.onFinishInflate();
        this.A05 = (MontageReactionBadgeUserTileView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1808);
        this.A01 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b109e);
        this.A00 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1048);
        this.A02 = (TextView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1009);
        this.A03 = (AnimatedReactionBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1291);
        boolean zA1W = C18O.A1W(C0RG.A01, ((C34640Gcq) C273418w.A0D(this.A07)).A00());
        View view = this.A00;
        if (zA1W) {
            AbstractC93754aD.A17(view);
        } else {
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.A00;
            if (view2 != null) {
                ViewOnClickListenerC34510Gai.A01(view2, this, 87);
            }
        }
        C0DX.A0C(1781660053, iA06);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageSeenByListItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ MontageSeenByListItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MontageSeenByListItemView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }
}
