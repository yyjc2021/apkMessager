package com.facebook.messaging.common.volume;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.ProgressBar;
import com.facebook.orca.R$dimen.C01882;
import p000X.HWG;
import p000X.InterfaceC36280HMg;

/* loaded from: classes8.dex */
public final class VolumeBar extends ProgressBar implements InterfaceC36280HMg {
    public int A00;
    public final Runnable A01;

    public VolumeBar(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        this.A01 = new HWG(this);
        A00();
    }

    private final void A00() throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19009a);
        this.A00 = dimensionPixelSize;
        setTranslationY(-dimensionPixelSize);
    }

    @Override // p000X.InterfaceC36280HMg
    public void Cea(int i, int i2) {
        setProgress(i);
        setMax(i2);
        animate().setDuration(200L).translationY(0.0f);
        Runnable runnable = this.A01;
        removeCallbacks(runnable);
        postDelayed(runnable, 1500L);
    }

    public VolumeBar(Context context) throws Resources.NotFoundException {
        super(context);
        this.A01 = new HWG(this);
        A00();
    }

    public VolumeBar(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        super(context, attributeSet);
        this.A01 = new HWG(this);
        A00();
    }
}
