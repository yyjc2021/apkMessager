package com.facebook.xapp.messaging.video.plugins.statebutton;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.facebook.widget.FacebookProgressCircleView;
import p000X.AbstractC07540Bh;
import p000X.AbstractC36436HSr;
import p000X.C18P;
import p000X.C24750yX;

/* loaded from: classes8.dex */
public final class VideoStateButton extends CustomFrameLayout {
    public final ImageView A00;
    public final ImageView A01;
    public final FacebookProgressCircleView A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStateButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C18P.A1I(context, attributeSet);
        A0T(C01932._name_removed__res_0x7f1e07f2);
        this.A02 = (FacebookProgressCircleView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b183a);
        this.A01 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b183b);
        this.A00 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b183c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStateButton(Context context) {
        super(context);
        C24750yX.A0G(context, 1);
        A0T(C01932._name_removed__res_0x7f1e07f2);
        this.A02 = (FacebookProgressCircleView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b183a);
        this.A01 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b183b);
        this.A00 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b183c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStateButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C18P.A1I(context, attributeSet);
        A0T(C01932._name_removed__res_0x7f1e07f2);
        this.A02 = (FacebookProgressCircleView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b183a);
        this.A01 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b183b);
        this.A00 = AbstractC36436HSr.A0P(this, R.id._name_removed__res_0x7f0b183c);
    }
}
