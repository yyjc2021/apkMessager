package p000X;

import android.view.View;

/* renamed from: X.6dS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138106dS {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public final View A06;
    public boolean A05 = true;
    public boolean A04 = true;

    public C138106dS(View view) {
        this.A06 = view;
    }

    public void A00() {
        View view = this.A06;
        view.offsetTopAndBottom(this.A03 - (view.getTop() - this.A01));
        view.offsetLeftAndRight(this.A02 - (view.getLeft() - this.A00));
    }
}
