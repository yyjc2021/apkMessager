package com.facebook.messaging.quicksnap.creation.composer;

import android.content.res.Resources;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import p000X.AbstractC066207a;
import p000X.AbstractC36435HSq;
import p000X.AbstractC81593qX;
import p000X.AbstractC882949k;
import p000X.AbstractC93754aD;
import p000X.C24750yX;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C4O7;
import p000X.C51530Ouu;

/* loaded from: classes10.dex */
public final class MsgrQuicksnapCenterLayoutManager extends LinearLayoutManager {
    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00() {
        float fA01;
        float f;
        float f2;
        float fA012;
        float f3;
        int iA0V = A0V();
        for (int i = 0; i < iA0V; i++) {
            View viewA0g = A0g(i);
            if (viewA0g != null) {
                int i2 = ((AbstractC882949k) this).A03 / 2;
                int left = (viewA0g.getLeft() + viewA0g.getRight()) / 2;
                Resources resources = viewA0g.getResources();
                C24750yX.A0C(resources);
                int iA04 = AbstractC81593qX.A04(resources, 14.0f);
                int iA042 = AbstractC81593qX.A04(resources, 30.0f);
                float fA0D = (left < 0 || left > ((AbstractC882949k) this).A03) ? 0.7f : 1.0f - ((AbstractC36435HSq.A0D(left, i2) / i2) * 0.3f);
                float f4 = iA04;
                float f5 = (1.0f - fA0D) * f4;
                float f6 = left;
                float f7 = i2;
                float f8 = f7 * 0.6f;
                boolean zA1S = AbstractC93754aD.A1S((f6 > f8 ? 1 : (f6 == f8 ? 0 : -1)));
                float f9 = f7 + f8;
                boolean z = f6 > f9;
                if (zA1S) {
                    f = (f8 - f6) / f8;
                } else if (z) {
                    f = (f6 - f9) / (f7 * 0.4f);
                } else {
                    fA01 = 0.0f;
                    float f10 = left >= i2 ? f5 + fA01 : left > i2 ? -(f5 + fA01) : 0.0f;
                    float f11 = ((AbstractC882949k) this).A03;
                    f2 = f11 * 0.08f;
                    float f12 = f11 * 0.92f;
                    if (f6 >= f2) {
                        fA012 = AbstractC066207a.A01(f6 / f2, 0.0f, 1.0f) * fA0D;
                        f3 = fA0D - fA012;
                    } else {
                        if (f6 > f12) {
                            fA012 = AbstractC066207a.A01((r14 - left) / (f11 - f12), 0.0f, 1.0f) * fA0D;
                            f3 = -(fA0D - fA012);
                        }
                        viewA0g.setScaleX(fA0D);
                        viewA0g.setScaleY(fA0D);
                        viewA0g.setTranslationX(f10);
                    }
                    f10 += f3 * iA042;
                    fA0D = fA012;
                    viewA0g.setScaleX(fA0D);
                    viewA0g.setScaleY(fA0D);
                    viewA0g.setTranslationX(f10);
                }
                fA01 = AbstractC066207a.A01(f, 0.0f, 1.0f) * f4;
                if (left >= i2) {
                }
                float f112 = ((AbstractC882949k) this).A03;
                f2 = f112 * 0.08f;
                float f122 = f112 * 0.92f;
                if (f6 >= f2) {
                }
                f10 += f3 * iA042;
                fA0D = fA012;
                viewA0g.setScaleX(fA0D);
                viewA0g.setScaleY(fA0D);
                viewA0g.setTranslationX(f10);
            }
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public int A1C(C43591vq c43591vq, C43651vw c43651vw, int i) {
        int iA1C = super.A1C(c43591vq, c43651vw, i);
        A00();
        return iA1C;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1e(C43651vw c43651vw) {
        super.A1e(c43651vw);
        A00();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1f(C43651vw c43651vw, RecyclerView recyclerView, int i) {
        C24750yX.A0G(recyclerView, 0);
        C51530Ouu c51530Ouu = new C51530Ouu(recyclerView.getContext());
        ((C4O7) c51530Ouu).A00 = i;
        A11(c51530Ouu);
    }
}
