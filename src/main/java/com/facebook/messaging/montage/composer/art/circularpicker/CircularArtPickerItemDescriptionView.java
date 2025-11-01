package com.facebook.messaging.montage.composer.art.circularpicker;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC36436HSr;

/* loaded from: classes8.dex */
public class CircularArtPickerItemDescriptionView extends CustomFrameLayout {
    public FbTextView A00;
    public FbTextView A01;

    public CircularArtPickerItemDescriptionView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A0T(C01932._name_removed__res_0x7f1e011f);
        this.A01 = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b1707);
        this.A00 = AbstractC36436HSr.A0j(this, R.id._name_removed__res_0x7f0b15d0);
    }

    public CircularArtPickerItemDescriptionView(Context context) {
        this(context, null);
    }

    public CircularArtPickerItemDescriptionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
