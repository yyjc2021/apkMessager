package p000X;

/* renamed from: X.1up, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43081up implements C4D0 {
    public final InterfaceC09530Lf A00;

    public C43081up(InterfaceC09530Lf interfaceC09530Lf) {
        this.A00 = interfaceC09530Lf;
    }

    @Override // p000X.C4D0
    public InterfaceC09530Lf getCoroutineContext() {
        return this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoroutineScope(coroutineContext=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
