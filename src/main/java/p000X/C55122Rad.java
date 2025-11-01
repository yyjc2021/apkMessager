package p000X;

/* renamed from: X.Rad */
/* loaded from: classes10.dex */
public final class C55122Rad implements InterfaceC56201Ry2 {
    public boolean A00;
    public final C55495Rip A01;
    public final /* synthetic */ C55117RaY A02;

    public C55122Rad(C55117RaY c55117RaY) {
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
        if (j != 0) {
            InterfaceC56220RyO interfaceC56220RyO = this.A02.A05;
            interfaceC56220RyO.DMN(j);
            interfaceC56220RyO.DMf("\r\n");
            interfaceC56220RyO.DM8(c5mx, j);
            interfaceC56220RyO.DMf("\r\n");
        }
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public synchronized void close() {
        if (!this.A00) {
            this.A00 = true;
            C55117RaY c55117RaY = this.A02;
            c55117RaY.A05.DMf("0\r\n\r\n");
            C55495Rip c55495Rip = this.A01;
            C5MT c5mt = c55495Rip.A00;
            c55495Rip.A00 = C5MT.A03;
            c5mt.A01();
            c5mt.A02();
            c55117RaY.A00 = 3;
        }
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Flushable
    public synchronized void flush() {
        if (!this.A00) {
            this.A02.A05.flush();
        }
    }
}
