package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.R0a, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54306R0a implements InterfaceC164077lX {
    public long A00;
    public C157267Zd A01;

    public C54306R0a(long j) {
        this.A00 = j;
        C53741Qa7 c53741Qa7 = C53741Qa7.A02;
        this.A01 = new C157267Zd(c53741Qa7, c53741Qa7);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC164077lX
    public long Aks() {
        return this.A00;
    }

    @Override // p000X.InterfaceC164077lX
    public C157267Zd BCZ(long j) {
        return this.A01;
    }

    @Override // p000X.InterfaceC164077lX
    public boolean Bb5() {
        return false;
    }
}
