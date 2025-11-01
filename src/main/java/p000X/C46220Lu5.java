package p000X;

/* renamed from: X.Lu5, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46220Lu5 extends L9W {
    public final int A00;

    public C46220Lu5(L9W l9w, int i) {
        super(l9w.A00);
        this.A00 = i;
    }

    @Override // p000X.L9W, p000X.MZ9
    public InterfaceC90034Hy A00() {
        return new L7M(AbstractC10760Rg.A0V(super.A00().BMF(), this.A00));
    }

    @Override // p000X.L9W, p000X.MZ9
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C46220Lu5)) {
                C46220Lu5 c46220Lu5 = (C46220Lu5) obj;
                if (this.A00 != c46220Lu5.A00 || !C24750yX.areEqual(super.A00, ((L9W) c46220Lu5).A00)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.L9W, p000X.MZ9
    public int hashCode() {
        return ((super.hashCode() + 31) * 31) + this.A00;
    }
}
