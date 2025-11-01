package com.facebook.video.plugins;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomFrameLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165647oU;
import p000X.AbstractC203959mG;
import p000X.AbstractC36436HSr;
import p000X.C09670Ly;
import p000X.C24750yX;
import p000X.ECK;

/* loaded from: classes8.dex */
public final class SeekBarPreviewThumbnailView extends CustomFrameLayout {
    public final ImageView A00;
    public final LinearLayout A01;
    public final FbProgressBar A02;
    public final FbTextView A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBarPreviewThumbnailView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        A0T(C01932._name_removed__res_0x7f1e06f2);
        this.A01 = (LinearLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b11f4);
        this.A00 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b11fe);
        this.A03 = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b11f7);
        this.A02 = (FbProgressBar) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b11fb);
    }

    public final void A0U(Bitmap bitmap, int i, int i2) {
        int i3;
        C24750yX.A0G(bitmap, 0);
        ImageView imageView = this.A00;
        imageView.setImageBitmap(bitmap);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = C09670Ly.A00(layoutParams.width / (bitmap.getWidth() / bitmap.getHeight()));
        this.A03.setText(AbstractC203959mG.A00(i));
        int measuredWidth = getMeasuredWidth();
        int i4 = layoutParams.width / 2;
        int i5 = (int) (measuredWidth * ((i * 1.0d) / i2));
        if (i5 < i4) {
            i3 = 0;
        } else {
            i3 = i5 - i4;
            if (i5 >= measuredWidth - i4) {
                i3 = measuredWidth - (i4 * 2);
            }
        }
        LinearLayout linearLayout = this.A01;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(linearLayout.getLayoutParams());
        layoutParams2.gravity = 8388691;
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = i3;
        linearLayout.setLayoutParams(layoutParams2);
        linearLayout.setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeekBarPreviewThumbnailView(Context context) {
        this(context, null, 0);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ SeekBarPreviewThumbnailView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), ECK.A01(i2, i));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeekBarPreviewThumbnailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        C24750yX.A0G(context, 1);
    }
}
