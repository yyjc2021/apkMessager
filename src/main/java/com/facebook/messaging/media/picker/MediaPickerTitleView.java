package com.facebook.messaging.media.picker;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.C0M4;
import p000X.C45801zo;

/* loaded from: classes8.dex */
public class MediaPickerTitleView extends ImageWithTextView {
    public final C0M4 A00;

    public MediaPickerTitleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = AbstractC36436HSr.A0c();
        A05(-1);
    }

    public void A05(int i) {
        AbstractC36437HSs.A1H(((C45801zo) this.A00.get()).A01(C01903.media_picker_title_view_drawable, i), this);
        setCompoundDrawablePadding(getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000c));
        if (((ImageWithTextView) this).A04 != 2) {
            ((ImageWithTextView) this).A04 = 2;
            ImageWithTextView.A03(this);
            requestLayout();
            invalidate();
        }
    }

    public MediaPickerTitleView(Context context) {
        super(context);
        this.A00 = AbstractC36436HSr.A0c();
        A05(-1);
    }

    public MediaPickerTitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = AbstractC36436HSr.A0c();
        A05(-1);
    }
}
