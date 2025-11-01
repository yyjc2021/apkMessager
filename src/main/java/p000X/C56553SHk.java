package p000X;

/* renamed from: X.SHk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56553SHk extends C0JW implements InterfaceC60068U6d {
    public final InterfaceC60216UDy A00;

    public C56553SHk(C56555SHm... c56555SHmArr) {
        InterfaceC60216UDy interfaceC60216UDyA00 = TSj.A00(AbstractC061004r.A0D(c56555SHmArr));
        C24750yX.A0G(interfaceC60216UDyA00, 1);
        this.A00 = interfaceC60216UDyA00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C56553SHk) && C24750yX.areEqual(this.A00, ((C56553SHk) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
