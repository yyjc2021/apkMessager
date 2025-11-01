package com.facebook.xapp.messaging.threadview.renderer.components.layoutmanager;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC066207a;
import p000X.C0RG;
import p000X.C135906Yv;
import p000X.C186278pj;
import p000X.C18960nH;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C52656Pr4;

/* loaded from: classes10.dex */
public final class ThreadMessageListLayoutManager extends LinearLayoutManager {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C52656Pr4 A03;
    public C135906Yv A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public int A08;

    /* JADX WARN: Removed duplicated region for block: B:33:0x001e A[PHI: r1 r2
      0x001e: PHI (r1v4 int) = (r1v2 int), (r1v6 int) binds: [B:43:0x003f, B:32:0x001c] A[DONT_GENERATE, DONT_INLINE]
      0x001e: PHI (r2v1 int) = (r2v0 int), (r2v2 int) binds: [B:43:0x003f, B:32:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A1D(C43591vq c43591vq, C43651vw c43651vw, int i) {
        int iA1D;
        C18P.A1I(c43591vq, c43651vw);
        if (!this.A07) {
            return super.A1D(c43591vq, c43651vw, i);
        }
        int i2 = this.A00;
        if (i2 == 0 || (iA1D = (iA02 = AbstractC066207a.A02(i2 + i, 0, this.A01)) - i2) == 0) {
            iA1D = super.A1D(c43591vq, c43651vw, i);
            if (iA1D == 0) {
                if (!this.A06) {
                    return 0;
                }
                int i3 = this.A00;
                int iA02 = AbstractC066207a.A02(i + i3, 0, this.A01);
                iA1D = iA02 - i3;
                if (iA1D != 0) {
                    A1R(-iA1D);
                    this.A00 = iA02;
                    this.A06 = iA02 != 0;
                }
            }
        }
        return iA1D;
    }

    @Override // p000X.AbstractC882949k
    public void A1S(int i) {
        this.A08 = i;
        if (i == 1) {
            this.A05 = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0053  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        boolean z;
        boolean z2;
        C186278pj c186278pj;
        C186278pj c186278pj2;
        boolean zA0Q = C24750yX.A0Q(0, c43591vq, c43651vw);
        C52656Pr4 c52656Pr4 = this.A03;
        LinearLayoutManager linearLayoutManager = c52656Pr4.A00;
        View viewA17 = linearLayoutManager.A17(linearLayoutManager.A0W() - (zA0Q ? 1 : 0));
        if (viewA17 != null) {
            Object tag = viewA17.getTag();
            Object obj = null;
            if (C186278pj.A00(7, tag) && (c186278pj2 = (C186278pj) tag) != null) {
                obj = c186278pj2.A00;
            }
            z = obj == C0RG.A00;
        }
        c52656Pr4.A04 = z;
        boolean z3 = this.A07;
        if (!z3) {
            C135906Yv c135906Yv = this.A04;
            c135906Yv.A00 = C135906Yv.A01(c135906Yv);
        }
        this.A00 = 0;
        try {
            super.A1c(c43591vq, c43651vw);
        } catch (IndexOutOfBoundsException e) {
            C18960nH.A0H("ThreadMessageListLayoutManager", "Index out of bounds exception", e);
        }
        int i = this.A08;
        if (!c52656Pr4.A01) {
            z2 = i != 0;
        }
        c52656Pr4.A01 = z2;
        LinearLayoutManager linearLayoutManager2 = c52656Pr4.A00;
        View viewA172 = linearLayoutManager2.A17(linearLayoutManager2.A0W() - (zA0Q ? 1 : 0));
        if (viewA172 != null) {
            Object tag2 = viewA172.getTag();
            Object obj2 = null;
            if (C186278pj.A00(7, tag2) && (c186278pj = (C186278pj) tag2) != null) {
                obj2 = c186278pj.A00;
            }
            if (obj2 != C0RG.A00 || viewA172.getTop() <= 0) {
                if (c52656Pr4.A03 && !c52656Pr4.A01 && c52656Pr4.A04) {
                    linearLayoutManager2.A1D(c43591vq, c43651vw, (-linearLayoutManager2.A1I(c43651vw)) - linearLayoutManager2.A1H(c43651vw));
                    return;
                }
            } else if (c52656Pr4.A02 && linearLayoutManager2.A1t() == linearLayoutManager2.A0W() - (zA0Q ? 1 : 0)) {
                int height = viewA172.getHeight();
                viewA172.setTop(0);
                viewA172.setBottom(height);
            }
        }
        C135906Yv c135906Yv2 = this.A04;
        if (z3) {
            c135906Yv2.A03(c43591vq, c43651vw);
        } else {
            c135906Yv2.A02(c43591vq, c43651vw);
        }
    }
}
