package com.facebook.messaging.sharerendering;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import p000X.C18P;
import p000X.C24750yX;
import p000X.HWS;

/* loaded from: classes8.dex */
public final class ShareMessageBubbleImageView extends FbDraweeView {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMessageBubbleImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, (int) (size / 1.9d));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMessageBubbleImageView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMessageBubbleImageView(Context context, HWS hws) {
        super(context, hws);
        C18P.A1I(context, hws);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMessageBubbleImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
    }
}
