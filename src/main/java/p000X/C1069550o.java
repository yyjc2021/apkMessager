package p000X;

/* renamed from: X.50o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1069550o implements InterfaceC163277kB {
    public final /* synthetic */ C1069450n A00;

    public C1069550o(C1069450n c1069450n) {
        this.A00 = c1069450n;
    }

    @Override // p000X.InterfaceC163277kB
    public Object DFb(Object[] objArr) {
        TLR tlr = (TLR) objArr[0];
        C57261Sjt c57261Sjt = (C57261Sjt) objArr[1];
        if (c57261Sjt == null || tlr == null || System.currentTimeMillis() - (tlr.A03 * 1000) >= c57261Sjt.A01) {
            return null;
        }
        return c57261Sjt;
    }
}
