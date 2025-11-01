package p000X;

/* renamed from: X.Nqg */
/* loaded from: classes9.dex */
public final class C49565Nqg implements InterfaceC164207ll {
    @Override // p000X.InterfaceC164207ll
    public void BwC() {
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36310808871372264L)) {
            C0Ll c0Ll = C0Ll.A05;
            synchronized (c0Ll) {
                long jNow = c0Ll.A04.now();
                long j = c0Ll.A01;
                if (j > 0) {
                    c0Ll.A03.chatHeadExpandedDuration += jNow - j;
                    c0Ll.A01 = 0L;
                }
                c0Ll.A00 = jNow;
            }
        }
    }

    @Override // p000X.InterfaceC164207ll
    public void C0m() {
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36310808871372264L)) {
            C0Ll c0Ll = C0Ll.A05;
            synchronized (c0Ll) {
                long jNow = c0Ll.A04.now();
                long j = c0Ll.A00;
                if (j > 0) {
                    c0Ll.A03.chatHeadCollapsedDuration += jNow - j;
                }
                long j2 = c0Ll.A01;
                if (j2 > 0) {
                    c0Ll.A03.chatHeadExpandedDuration += jNow - j2;
                }
                c0Ll.A00 = 0L;
                c0Ll.A01 = 0L;
            }
        }
    }

    @Override // p000X.InterfaceC164207ll
    public void C46() {
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36310808871372264L)) {
            C0Ll c0Ll = C0Ll.A05;
            synchronized (c0Ll) {
                long jNow = c0Ll.A04.now();
                long j = c0Ll.A00;
                if (j > 0) {
                    c0Ll.A03.chatHeadCollapsedDuration += jNow - j;
                    c0Ll.A00 = 0L;
                }
                c0Ll.A01 = jNow;
            }
        }
    }
}
