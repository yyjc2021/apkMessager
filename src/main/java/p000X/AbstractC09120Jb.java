package p000X;

import android.view.WindowInsets;

/* renamed from: X.0Jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC09120Jb extends C0NR {
    public C0PO A00;

    @Override // p000X.C08290Eo
    public final C0PO A02() {
        C0PO c0po = this.A00;
        if (c0po != null) {
            return c0po;
        }
        WindowInsets windowInsets = this.A04;
        C0PO c0poA00 = C0PO.A00(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        this.A00 = c0poA00;
        return c0poA00;
    }

    @Override // p000X.C08290Eo
    public C0A1 A07() {
        return C0A1.A01(null, this.A04.consumeStableInsets());
    }

    @Override // p000X.C08290Eo
    public C0A1 A08() {
        return C0A1.A01(null, this.A04.consumeSystemWindowInsets());
    }

    @Override // p000X.C08290Eo
    public boolean A0A() {
        return this.A04.isConsumed();
    }

    @Override // p000X.C08290Eo
    public void A09(C0PO c0po) {
        this.A00 = c0po;
    }
}
