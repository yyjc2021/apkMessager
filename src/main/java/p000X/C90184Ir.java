package p000X;

/* renamed from: X.4Ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C90184Ir extends C4DU {
    public final int A00;
    public final AnonymousClass441 A01;
    public final Object A02;
    public volatile InterfaceC89394Ex A03 = ConcurrentMapC31751Wg.A0M;

    public C90184Ir(AnonymousClass441 key, Object hash, int next) {
        this.A02 = hash;
        this.A00 = next;
        this.A01 = key;
    }

    @Override // p000X.C4DU, p000X.AnonymousClass441
    public int ArC() {
        return this.A00;
    }

    @Override // p000X.C4DU, p000X.AnonymousClass441
    public InterfaceC89394Ex BMl() {
        return this.A03;
    }

    @Override // p000X.C4DU, p000X.AnonymousClass441
    public void D65(InterfaceC89394Ex valueReference) {
        this.A03 = valueReference;
    }

    @Override // p000X.C4DU, p000X.AnonymousClass441
    public Object getKey() {
        return this.A02;
    }
}
