package p000X;

/* loaded from: classes10.dex */
public abstract class R0D implements InterfaceC163397kO {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final C132756Mc A04;
    public final C6OB A05;
    public final C133246Nz A06;
    public final Object A07;

    public R0D(C132756Mc c132756Mc, InterfaceC56106Rw6 interfaceC56106Rw6, C6OB c6ob, Object obj, int i, int i2, long j, long j2) {
        this.A06 = new C133246Nz(interfaceC56106Rw6);
        AbstractC116205dI.A01(c6ob);
        this.A05 = c6ob;
        this.A01 = i;
        this.A04 = c132756Mc;
        this.A00 = i2;
        this.A07 = obj;
        this.A03 = j;
        this.A02 = j2;
        C6O1.A03.getAndIncrement();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(", Bytes Loaded: ");
        sbA0k.append(this.A06.A00);
        sbA0k.append(", Chunk Type: ");
        sbA0k.append(this.A01);
        AnonymousClass001.A1G(sbA0k);
        AnonymousClass001.A1H(sbA0k, this.A05);
        return sbA0k.toString();
    }
}
