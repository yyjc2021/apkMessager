package p000X;

/* renamed from: X.2bJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54192bJ extends C2D2 {
    public C54192bJ(InterfaceC90704Lc interfaceC90704Lc, C4AP c4ap, Object obj) {
        super(interfaceC90704Lc, c4ap, obj, true);
    }

    @Override // p000X.C2D2
    public C2D2 A07() {
        boolean zA0A = A0A();
        if (zA0A) {
            return new C54192bJ(this.A01, this.A02, this.A03 != null ? new Throwable() : null);
        }
        C0CO.A04(zA0A);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C2D2
    public /* bridge */ /* synthetic */ Object clone() {
        return A07();
    }

    public void finalize() {
        int i;
        int iA03 = C0DX.A03(1827872410);
        try {
            synchronized (this) {
                try {
                    if (this.A00) {
                        i = -2130142634;
                    } else {
                        C54202bK c54202bK = this.A02;
                        Object objA00 = c54202bK.A00();
                        AbstractC17300kB.A0B("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(c54202bK)), objA00 == null ? null : objA00.getClass().getName());
                        InterfaceC90704Lc interfaceC90704Lc = this.A01;
                        if (interfaceC90704Lc != null) {
                            interfaceC90704Lc.Cqq(c54202bK, this.A03);
                        }
                        close();
                        i = 2055837155;
                    }
                } catch (Throwable th) {
                    C0DX.A09(1885024887, iA03);
                    throw th;
                }
            }
            C0DX.A09(i, iA03);
        } catch (Throwable th2) {
            C0DX.A09(-871414249, iA03);
            throw th2;
        }
    }

    public C54192bJ(InterfaceC90704Lc interfaceC90704Lc, C54202bK c54202bK, Throwable th) {
        super(interfaceC90704Lc, c54202bK, th);
    }
}
