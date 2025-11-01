package com.facebook.messaging.attribution;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.messaging.sharing.mediapreview.MediaSharePreviewPlayableView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.listview.EmptyListViewItem;
import p000X.AbstractC07540Bh;
import p000X.AbstractC43441vY;
import p000X.C0RU;
import p000X.C24750yX;

/* loaded from: classes7.dex */
public final class MediaResourceView extends CustomFrameLayout implements CallerContextable {
    public static final CallerContext A05 = CallerContext.A0A(MediaResourceView.class, "media_resource_view", "media_resource_view");
    public FbDraweeView A00;
    public MediaSharePreviewPlayableView A01;
    public MediaResource A02;
    public EmptyListViewItem A03;
    public int A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaResourceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A04 = -1;
        A00(context, attributeSet);
    }

    private final void A00(Context context, AttributeSet attributeSet) {
        A0T(C01932._name_removed__res_0x7f1e03e0);
        EmptyListViewItem emptyListViewItem = (EmptyListViewItem) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0cc8);
        this.A03 = emptyListViewItem;
        if (emptyListViewItem == null) {
            C24750yX.A0O("loadingIndicator");
            throw C0RU.createAndThrow();
        }
        emptyListViewItem.A0G(true);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1i);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            this.A04 = typedArrayObtainStyledAttributes.getInt(0, -1);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int i3 = this.A04;
        if (i3 != -1) {
            i2 = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE);
        }
        super.onMeasure(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaResourceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A04 = -1;
        A00(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaResourceView(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        this.A04 = -1;
        A00(context, null);
    }
}
