package com.facebook.browser.lite.chrome.widgets.progressbar;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import p000X.AbstractC36437HSs;
import p000X.C0ID;
import p000X.C24750yX;
import p000X.HUM;

/* loaded from: classes8.dex */
public final class BondiProgressBar extends ProgressBar {
    public int A00;
    public ObjectAnimator A01;
    public ObjectAnimator A02;
    public boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BondiProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        C24750yX.A0G(context, 1);
        this.A02 = new ObjectAnimator();
        this.A01 = new ObjectAnimator();
    }

    public final void A00(int i) {
        long j;
        int progress = getProgress() == 10000 ? 0 : getProgress();
        int i2 = i * 100;
        if (i >= 80) {
            j = 300;
        } else {
            if (this.A03 && i >= this.A00) {
                this.A00 = i;
                return;
            }
            this.A00 = i;
            j = ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS;
            progress = 0;
            i2 = 8000;
        }
        if (getAlpha() == 0.0f) {
            setAlpha(1.0f);
        }
        this.A02.cancel();
        this.A01.cancel();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "progress", progress, i2);
        this.A02 = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(j);
        AbstractC36437HSs.A1A(this.A02);
        if (i == 100) {
            HUM.A00(this.A02, this, 0);
        }
        this.A03 = true;
        C0ID.A00(this.A02);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BondiProgressBar(Context context) {
        this(context, null);
        C24750yX.A0G(context, 1);
    }
}
