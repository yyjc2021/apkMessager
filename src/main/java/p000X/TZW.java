package p000X;

/* loaded from: classes11.dex */
public final class TZW implements U7S {
    public float A00;

    @Override // p000X.U7S
    public float DFB(InterfaceC60178UCi interfaceC60178UCi, long j) {
        return interfaceC60178UCi.DFA(this.A00);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof TZW) && C59565TsU.A01(this.A00, ((TZW) obj).A00));
    }

    public int hashCode() {
        return Float.floatToIntBits(this.A00);
    }

    public String toString() {
        float f = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("CornerSize(size = ");
        sbA0n.append(f);
        return AnonymousClass001.A0e(".dp)", sbA0n);
    }
}
