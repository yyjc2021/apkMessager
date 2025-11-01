package com.facebook.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C1CI;
import p000X.C271818c;
import p000X.ECG;
import p000X.KTL;

/* loaded from: classes8.dex */
public class FacebookProgressCircleViewAnimated extends FacebookProgressCircleView {
    public float A00;
    public long A01;
    public C0M4 A02;
    public boolean A03;
    public final Handler A04;
    public final Runnable A05;

    public FacebookProgressCircleViewAnimated(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet);
        this.A00 = 0.0f;
        this.A04 = AnonymousClass001.A09();
        this.A03 = false;
        this.A05 = new KTL(this);
        this.A02 = C271818c.A00(16424);
    }

    @Override // com.facebook.widget.FacebookProgressCircleView
    public void setProgress(long j) {
        ((C1CI) ECG.A0t(this.A02)).A01();
        this.A01 = j;
        if (j > 99) {
            super.A00 = 0.0d;
            this.A01 = 0L;
        } else {
            if (this.A03) {
                return;
            }
            this.A04.postDelayed(this.A05, 20L);
        }
    }

    public FacebookProgressCircleViewAnimated(Context context) {
        super(context);
        this.A00 = 0.0f;
        this.A04 = AnonymousClass001.A09();
        this.A03 = false;
        this.A05 = new KTL(this);
        this.A02 = C271818c.A00(16424);
    }

    @Override // com.facebook.widget.FacebookProgressCircleView
    public void setProgress(double d) {
        setProgress((long) d);
    }

    public FacebookProgressCircleViewAnimated(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A00 = 0.0f;
        this.A04 = AnonymousClass001.A09();
        this.A03 = false;
        this.A05 = new KTL(this);
        this.A02 = C271818c.A00(16424);
    }
}
