package p000X;

import android.view.WindowInsets;

/* renamed from: X.0En, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C08280En extends C09260Jr {
    public C0PO A00;
    public C0PO A01;
    public C0PO A02;

    @Override // p000X.C08290Eo
    public C0PO A01() {
        C0PO c0po = this.A00;
        if (c0po != null) {
            return c0po;
        }
        C0PO c0poA01 = C0PO.A01(this.A04.getMandatorySystemGestureInsets());
        this.A00 = c0poA01;
        return c0poA01;
    }

    @Override // p000X.C08290Eo
    public C0PO A03() {
        C0PO c0po = this.A01;
        if (c0po != null) {
            return c0po;
        }
        C0PO c0poA01 = C0PO.A01(this.A04.getSystemGestureInsets());
        this.A01 = c0poA01;
        return c0poA01;
    }

    @Override // p000X.C08290Eo
    public C0PO A04() {
        C0PO c0po = this.A02;
        if (c0po != null) {
            return c0po;
        }
        C0PO c0poA01 = C0PO.A01(this.A04.getTappableElementInsets());
        this.A02 = c0poA01;
        return c0poA01;
    }

    @Override // p000X.C0NR, p000X.C08290Eo
    public C0A1 A0E(int i, int i2, int i3, int i4) {
        return C0A1.A01(null, this.A04.inset(i, i2, i3, i4));
    }

    public C08280En(C0A1 c0a1, WindowInsets windowInsets) {
        super(c0a1, windowInsets);
        ((AbstractC09120Jb) this).A00 = null;
        this.A01 = null;
        this.A00 = null;
        this.A02 = null;
    }

    @Override // p000X.AbstractC09120Jb, p000X.C08290Eo
    public void A09(C0PO c0po) {
    }
}
