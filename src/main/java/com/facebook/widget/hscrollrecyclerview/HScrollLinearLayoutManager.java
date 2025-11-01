package com.facebook.widget.hscrollrecyclerview;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Deprecated;
import p000X.AbstractC882949k;
import p000X.AnonymousClass675;
import p000X.C02M;
import p000X.C24750yX;
import p000X.C43591vq;
import p000X.C43651vw;
import p000X.C4O7;

@Deprecated(message = "")
/* loaded from: classes10.dex */
public class HScrollLinearLayoutManager extends LinearLayoutManager {
    public Context A00;
    public AnonymousClass675 A01;

    @Override // p000X.AbstractC882949k
    public void A0n(View view) {
        C24750yX.A0G(view, 0);
        C02M.A05("HScrollLinearLayoutManager.addView", 1984016728);
        try {
            A0q(view, -1);
            C02M.A00(-600435195);
        } catch (Throwable th) {
            C02M.A00(308297469);
            throw th;
        }
    }

    @Override // p000X.AbstractC882949k
    public void A0o(View view) {
        C02M.A05("HScrollLinearLayoutManager.measureChildWithMargins", 888679902);
        try {
            super.A0o(view);
            C02M.A00(1911196367);
        } catch (Throwable th) {
            C02M.A00(-1827836387);
            throw th;
        }
    }

    @Override // p000X.AbstractC882949k
    public void A10(C43591vq c43591vq, C43651vw c43651vw, int i, int i2) {
        C24750yX.A0I(c43591vq, c43651vw);
        try {
            C02M.A05("HScrollLinearLayoutManager.onMeasure", -664191741);
            ((AbstractC882949k) this).A07.A11(i, i2);
            C02M.A00(907194816);
        } catch (Throwable th) {
            C02M.A00(-1873754334);
            throw th;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1T(int i) {
        super.CuE(i, 0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1c(C43591vq c43591vq, C43651vw c43651vw) {
        C24750yX.A0I(c43591vq, c43651vw);
        C02M.A05("HScrollLinearLayoutManager.onLayoutChildren", -469010184);
        try {
            super.A1c(c43591vq, c43651vw);
            C02M.A00(-1010094456);
        } catch (Throwable th) {
            C02M.A00(2066958938);
            throw th;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, p000X.AbstractC882949k
    public void A1f(C43651vw c43651vw, RecyclerView recyclerView, int i) {
        AnonymousClass675 anonymousClass675 = this.A01;
        ((C4O7) anonymousClass675).A00 = i;
        A11(anonymousClass675);
    }
}
