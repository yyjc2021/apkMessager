package p000X;

/* renamed from: X.Rae */
/* loaded from: classes10.dex */
public final class C55123Rae implements InterfaceC56201Ry2 {
    public boolean A00;
    public final C55495Rip A01;
    public final /* synthetic */ C55117RaY A02;

    public C55123Rae(C55117RaY c55117RaY) {
        this.A02 = c55117RaY;
        C5MT c5mt = C5MT.A03;
        C5MT c5mtDEx = c55117RaY.A05.DEx();
        C55495Rip c55495Rip = new C55495Rip();
        if (c5mtDEx == null) {
            throw AnonymousClass001.A0L("delegate == null");
        }
        c55495Rip.A00 = c5mtDEx;
        this.A01 = c55495Rip;
    }

    @Override // p000X.InterfaceC56201Ry2
    public C5MT DEx() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56201Ry2
    public void DM8(C5MX c5mx, long j) {
        if (this.A00) {
            throw AbstractC50865Og0.A0j();
        }
        long j2 = c5mx.A00;
        byte[] bArr = AbstractC54088QoN.A07;
        if (j < 0 || 0 > j2 || j2 < j) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.A02.A05.DM8(c5mx, j);
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        C55117RaY c55117RaY = this.A02;
        C55495Rip c55495Rip = this.A01;
        C5MT c5mt = c55495Rip.A00;
        c55495Rip.A00 = C5MT.A03;
        c5mt.A01();
        c5mt.A02();
        c55117RaY.A00 = 3;
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Flushable
    public void flush() {
        if (this.A00) {
            return;
        }
        this.A02.A05.flush();
    }
}
