package com.facebook.browser.lite.chrome.widgets.progressbar;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import p000X.AbstractC36437HSs;
import p000X.C0ID;
import p000X.HUM;

/* loaded from: classes8.dex */
public class BrowserLiteLEProgressBar extends ProgressBar {
    public int A00;
    public ObjectAnimator A01;
    public boolean A02;

    public BrowserLiteLEProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A01 = new ObjectAnimator();
    }

    public void A00(int i) {
        long j;
        int progress = getProgress() == 10000 ? 0 : getProgress();
        int i2 = i * 100;
        if (i >= 80) {
            j = 300;
        } else {
            if (this.A02 && i >= this.A00) {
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
        this.A01.cancel();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this, "progress", progress, i2);
        this.A01 = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(j);
        AbstractC36437HSs.A1A(this.A01);
        if (i == 100) {
            HUM.A00(this.A01, this, 1);
        }
        this.A02 = true;
        C0ID.A00(this.A01);
    }

    public BrowserLiteLEProgressBar(Context context) {
        this(context, null);
    }
}
