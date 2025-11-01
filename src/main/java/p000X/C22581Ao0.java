package p000X;

/* renamed from: X.Ao0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22581Ao0 extends C0JW implements InterfaceC1519178w {
    public final C6FS A00;

    public C22581Ao0(C6FS c6fs) {
        this.A00 = c6fs;
    }

    @Override // p000X.InterfaceC1519178w
    public C6FS AX7() {
        return this.A00;
    }

    @Override // p000X.InterfaceC1519178w
    public /* synthetic */ int BAW() {
        return this.A00.requiredCapability;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C22581Ao0) && this.A00 == ((C22581Ao0) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public C22581Ao0() {
        this(C6FS.A1W);
    }
}
