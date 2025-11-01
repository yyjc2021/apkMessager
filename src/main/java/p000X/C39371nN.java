package p000X;

/* renamed from: X.1nN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C39371nN extends C96504fY {
    public final C38551lc A00;

    public C39371nN(C38551lc c38551lc, C39311nH c39311nH) {
        super(c39311nH);
        this.A00 = c38551lc;
    }

    @Override // p000X.C96504fY
    public void A0A(int i) throws C79403mW {
        int i2 = this.A00._maxStringLen;
        if (i <= i2) {
            return;
        }
        C38551lc.A00("String value length (%d) exceeds the maximum allowed (%d, from %s)", C18P.A1a(Integer.valueOf(i), Integer.valueOf(i2), "getMaxStringLength"));
        throw C0RU.createAndThrow();
    }
}
