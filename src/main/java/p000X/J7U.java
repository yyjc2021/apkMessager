package p000X;

/* loaded from: classes8.dex */
public final class J7U {
    public int A00;
    public int A01;
    public long A02;
    public InterfaceC44572Kys A03;
    public InterfaceC44553KyZ A04;

    public boolean A00() {
        int i = this.A01;
        InterfaceC44553KyZ interfaceC44553KyZ = this.A04;
        if (i >= interfaceC44553KyZ.getCount() - 1) {
            return false;
        }
        int i2 = this.A01 + 1;
        this.A01 = i2;
        InterfaceC44572Kys interfaceC44572KysAsJ = interfaceC44553KyZ.AsJ(i2);
        this.A03 = interfaceC44572KysAsJ;
        this.A02 = interfaceC44572KysAsJ.Aij();
        return true;
    }
}
