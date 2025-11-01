package com.facebook.messaging.business.inboxads.postclick.content.video;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.resources.p103ui.FbTextView;
import p000X.AbstractC39178Ihz;
import p000X.C0CS;
import p000X.C6J9;

/* loaded from: classes8.dex */
public class InboxAdsPostClickVideoSeekBarPlugin extends AbstractC39178Ihz {
    public boolean A00;

    public InboxAdsPostClickVideoSeekBarPlugin(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A00 = false;
    }

    @Override // p000X.AbstractC36482HUz
    public String A0G() {
        return "InboxAdsPostClickVideoSeekBarPlugin";
    }

    @Override // p000X.AbstractC39178Ihz, p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        super.A0d(c6j9, z);
        if (this.A00 || !z) {
            return;
        }
        if (((AbstractC39178Ihz) this).A06 != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                int iA00 = C0CS.A00(getContext(), 5.0f);
                ((AbstractC39178Ihz) this).A06.setMinHeight(iA00);
                ((AbstractC39178Ihz) this).A06.setMaxHeight(iA00);
            }
            SeekBar seekBar = ((AbstractC39178Ihz) this).A06;
            Context context = getContext();
            seekBar.setProgressDrawable(context.getDrawable(C01903.inbox_ads_video_white_seek_bar));
            ((AbstractC39178Ihz) this).A06.setPadding(C0CS.A00(context, 9.0f), C0CS.A00(context, 12.0f), C0CS.A00(context, 9.0f), C0CS.A00(context, 18.0f));
        }
        FbTextView fbTextView = ((AbstractC39178Ihz) this).A07;
        if (fbTextView != null) {
            fbTextView.setPadding(0, 0, 0, C0CS.A00(getContext(), 6.0f));
        }
        this.A00 = true;
    }

    public InboxAdsPostClickVideoSeekBarPlugin(Context context) {
        this(context, null);
    }

    public InboxAdsPostClickVideoSeekBarPlugin(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
