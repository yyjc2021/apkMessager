package com.facebook.messaging.media.editing.trimmer;

import android.content.Context;
import android.util.AttributeSet;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.text.BetterTextView;

/* loaded from: classes8.dex */
public class MultimediaVideoScrubberView extends CustomFrameLayout {
    public VideoEditGalleryTrimmerFilmstripView A00;
    public BetterTextView A01;

    public MultimediaVideoScrubberView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    private void A00() {
        A0T(C01932._name_removed__res_0x7f1e0451);
        this.A00 = (VideoEditGalleryTrimmerFilmstripView) requireViewById(R.id._name_removed__res_0x7f0b1797);
        this.A01 = (BetterTextView) requireViewById(R.id._name_removed__res_0x7f0b1796);
    }

    public MultimediaVideoScrubberView(Context context) {
        super(context);
        A00();
    }

    public MultimediaVideoScrubberView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}
