package com.facebook.messaging.business.inboxads.postclick.content.video;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import p000X.AbstractC07540Bh;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36482HUz;
import p000X.C39140IhC;
import p000X.K09;

/* loaded from: classes8.dex */
public class InboxAdsPostClickPlayPauseControlsPlugin extends AbstractC36482HUz {
    public final ImageButton A00;
    public final ImageButton A01;

    public InboxAdsPostClickPlayPauseControlsPlugin(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A0D(C01932._name_removed__res_0x7f1e02a5);
        ImageButton imageButton = (ImageButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b182f);
        this.A01 = imageButton;
        ImageButton imageButton2 = (ImageButton) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b182e);
        this.A00 = imageButton2;
        AbstractC36436HSr.A1R(new C39140IhC(this, 5), this);
        K09.A01(imageButton, this, 42);
        K09.A01(imageButton2, this, 43);
    }

    public InboxAdsPostClickPlayPauseControlsPlugin(Context context) {
        this(context, null);
    }

    public InboxAdsPostClickPlayPauseControlsPlugin(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
