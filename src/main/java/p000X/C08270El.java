package p000X;

import android.view.WindowInsets;

/* renamed from: X.0El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C08270El extends AbstractC09330Kc {
    public final WindowInsets.Builder A00;

    @Override // p000X.AbstractC09330Kc
    public C0A1 A00() {
        if (super.A00 != null) {
            A01();
        }
        C0A1 c0a1A01 = C0A1.A01(null, this.A00.build());
        c0a1A01.A00.A0H(super.A00);
        return c0a1A01;
    }

    @Override // p000X.AbstractC09330Kc
    public void A02(C0PO c0po) {
        this.A00.setMandatorySystemGestureInsets(c0po.A03());
    }

    @Override // p000X.AbstractC09330Kc
    public void A03(C0PO c0po) {
        this.A00.setSystemGestureInsets(c0po.A03());
    }

    @Override // p000X.AbstractC09330Kc
    public void A04(C0PO c0po) {
        this.A00.setTappableElementInsets(c0po.A03());
    }

    @Override // p000X.AbstractC09330Kc
    public void A05(C0PO c0po) {
        this.A00.setStableInsets(c0po.A03());
    }

    @Override // p000X.AbstractC09330Kc
    public void A06(C0PO c0po) {
        this.A00.setSystemWindowInsets(c0po.A03());
    }

    public C08270El(C0A1 c0a1) {
        super(c0a1);
        WindowInsets windowInsetsA02 = c0a1.A02();
        this.A00 = windowInsetsA02 != null ? new WindowInsets.Builder(windowInsetsA02) : new WindowInsets.Builder();
    }

    public C08270El() {
        this.A00 = new WindowInsets.Builder();
    }
}
