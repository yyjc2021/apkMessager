package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.65x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1289965x {
    public int A00;
    public int A01;
    public int A02;
    public int A03;

    public final void A00(int i) {
        A03(i);
        A04(i);
        A01(i);
        A02(i);
    }

    @NeverInline
    public final void A01(int i) {
        if (i < 0) {
            throw C18N.A0k();
        }
        this.A00 = i;
    }

    @NeverInline
    public final void A02(int i) {
        if (i < 0) {
            throw C18N.A0k();
        }
        this.A01 = i;
    }

    @NeverInline
    public final void A03(int i) {
        if (i < 0) {
            throw C18N.A0k();
        }
        this.A02 = i;
    }

    @NeverInline
    public final void A04(int i) {
        if (i < 0) {
            throw C18N.A0k();
        }
        this.A03 = i;
    }
}
