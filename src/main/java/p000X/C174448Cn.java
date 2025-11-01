package p000X;

/* renamed from: X.8Cn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174448Cn implements InterfaceC22122Ag4 {
    public final C174458Co A02 = new C174458Co();
    public final C174458Co A01 = new C174458Co();
    public final C174458Co A00 = new C174458Co();
    public volatile String A03 = null;
    public volatile boolean A04 = false;

    public static C208219ua A00(C174448Cn c174448Cn) {
        C208219ua c208219uaA01 = A01(c174448Cn);
        c174448Cn.A02.A00();
        c174448Cn.A01.A00();
        c174448Cn.A00.A00();
        return c208219uaA01;
    }

    public static C208219ua A01(C174448Cn c174448Cn) {
        C208219ua c208219ua = new C208219ua();
        c208219ua.A0F = c174448Cn.A03;
        c208219ua.A0G = c174448Cn.A04;
        C174458Co c174458Co = c174448Cn.A02;
        double[] dArrA01 = c174458Co.A01.A01();
        double[] dArrA012 = c174458Co.A03.A01();
        c208219ua.A0D = (long) dArrA01[2];
        c208219ua.A0B = ((int) dArrA01[3]) + ((int) dArrA012[3]);
        c208219ua.A01 = (float) dArrA01[0];
        c208219ua.A09 = (float) dArrA01[1];
        c208219ua.A00 = (float) dArrA012[0];
        c208219ua.A08 = (float) dArrA012[1];
        C174458Co c174458Co2 = c174448Cn.A01;
        double[] dArrA013 = c174458Co2.A01.A01();
        double[] dArrA014 = c174458Co2.A03.A01();
        c208219ua.A0E = (long) dArrA013[2];
        c208219ua.A0A = ((int) dArrA013[3]) + ((int) dArrA014[3]);
        c208219ua.A05 = (float) dArrA013[0];
        c208219ua.A07 = (float) dArrA013[1];
        c208219ua.A04 = (float) dArrA014[0];
        c208219ua.A06 = (float) dArrA014[1];
        double[] dArrA015 = c174448Cn.A00.A02.A01();
        c208219ua.A0C = (long) dArrA015[2];
        c208219ua.A02 = (float) dArrA015[0];
        c208219ua.A03 = (float) dArrA015[1];
        return c208219ua;
    }

    @Override // p000X.InterfaceC22122Ag4
    public C208219ua AQF() {
        C208219ua c208219uaA00 = A00(this);
        this.A03 = null;
        return c208219uaA00;
    }

    @Override // p000X.InterfaceC22122Ag4
    public C208219ua AQG(String str) {
        C208219ua c208219uaA00 = A00(this);
        this.A03 = str;
        return c208219uaA00;
    }
}
