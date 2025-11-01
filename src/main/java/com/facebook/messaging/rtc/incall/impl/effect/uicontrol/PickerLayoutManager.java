package com.facebook.messaging.rtc.incall.impl.effect.uicontrol;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import p000X.AbstractC36435HSq;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C43591vq;
import p000X.C43651vw;

/* loaded from: classes10.dex */
public final class PickerLayoutManager extends LinearLayoutManager {
    public int A00;
    public int A01;

    private final void A00() {
        int iA0V = A0V();
        for (int i = 0; i < iA0V; i++) {
            View viewA0g = A0g(i);
            if (viewA0g != null) {
                float fA01 = AbstractC36435HSq.A01(A0d(viewA0g) + A0c(viewA0g));
                int i2 = this.A00;
                float f = i2;
                float fMax = (fA01 >= f || i2 <= 0) ? 1.0f : Math.max(0.0f, fA01) / f;
                viewA0g.setScaleX(fMax);
                viewA0g.setScaleY(fMax);
                viewA0g.setAlpha(fMax);
                viewA0g.setVisibility(fMax < 0.2f ? 8 : 0);
            }
        }
    }

    @Override // p000X.AbstractC882949k
    public int A0Y() {
        return this.A00;
    }

    @Override // p000X.AbstractC882949k
    public int A0Z() {
        return this.A01;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1C(C43591vq c43591vq, C43651vw c43651vw, int i) {
        C18P.A1I(c43591vq, c43651vw);
        if (((LinearLayoutManager) this).A01 != 0) {
            return 0;
        }
        A00();
        return super.A1C(c43591vq, c43651vw, i);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1e(C43651vw c43651vw) {
        C24750yX.A0G(c43651vw, 0);
        super.A1e(c43651vw);
        A00();
    }
}
