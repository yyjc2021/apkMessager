package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2Ex */
/* loaded from: classes2.dex */
public final class C49212Ex implements InterfaceC49092El {
    public final String A00;
    public final C49102Em A01;
    public final InterfaceC880148d A02;
    public final C49112En A04;
    public volatile int A05 = 1;
    public final C49202Ew A03 = new C49202Ew(this, null);

    @NeverInline
    public C49212Ex(C49102Em c49102Em, InterfaceC880148d interfaceC880148d, C49112En c49112En, String str) {
        this.A01 = c49102Em;
        this.A04 = c49112En;
        this.A00 = str;
        this.A02 = interfaceC880148d;
    }

    @Override // p000X.InterfaceC49092El
    public int AYx() {
        int i = this.A05;
        this.A05 = Math.min(i * 10, 1000000);
        return i;
    }

    @Override // p000X.InterfaceC49092El
    public C110295Eu[] AgW() {
        return null;
    }

    @Override // p000X.InterfaceC49092El
    public C110295Eu[] B0x() {
        return null;
    }

    @Override // p000X.InterfaceC49092El
    public int B4K(String str) {
        return -1;
    }

    @Override // p000X.InterfaceC49092El
    public String B6X() {
        String str;
        C49112En c49112En = this.A04;
        return (c49112En == null || (str = c49112En.A05) == null) ? "error" : str;
    }

    @Override // p000X.InterfaceC49092El
    public C49102Em B8V() {
        return this.A01;
    }

    @Override // p000X.InterfaceC49092El
    public long BF0() {
        C49112En c49112En = this.A04;
        if (c49112En != null) {
            return c49112En.A00;
        }
        return -1L;
    }

    @Override // p000X.InterfaceC49092El
    public String BN1() {
        String str;
        C49112En c49112En = this.A04;
        if (c49112En == null || (str = c49112En.A03) == null) {
            return "error";
        }
        Integer num = c49112En.A02;
        return num != null ? AnonymousClass001.A0Z(num, ":", AnonymousClass001.A0n(str)) : str;
    }

    @Override // p000X.InterfaceC49092El
    public void Cqz(String str, String str2) {
        this.A02.ClV(this, AbstractC10760Rg.A0x("PARAM ACCESS ERROR - ", str2, ": ", str), AYx());
    }

    @Override // p000X.InterfaceC49092El
    public C49202Ew CsB(InterfaceC162097iB interfaceC162097iB) {
        this.A02.ClV(this, this.A00, AYx());
        return this.A03;
    }

    @Override // p000X.InterfaceC49092El
    public String getName() {
        String str;
        C49112En c49112En = this.A04;
        return (c49112En == null || (str = c49112En.A04) == null) ? "error" : str;
    }
}
