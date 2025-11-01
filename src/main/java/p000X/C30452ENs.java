package p000X;

/* renamed from: X.ENs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30452ENs implements InterfaceC88884Cl {
    public final BRJ A00;
    public final long A01;

    public C30452ENs(BRJ brj) {
        this.A01 = brj.A03.hashCode();
        this.A00 = brj;
    }

    @Override // p000X.InterfaceC88884Cl
    public long Auf() {
        return this.A01;
    }
}
