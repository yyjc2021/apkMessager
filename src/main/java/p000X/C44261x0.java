package p000X;

/* renamed from: X.1x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44261x0 {
    public float A00;
    public AnonymousClass050 A01;
    public InterfaceC78173k9 A02;
    public InterfaceC78163k8 A03;
    public EnumC44251wz A04;
    public Boolean A05;
    public Integer A06;
    public boolean A07;
    public boolean A08;

    public C44261x0(C44241wy c44241wy) {
        C24750yX.A0G(c44241wy, 1);
        this.A07 = false;
        this.A03 = c44241wy.A06;
        this.A06 = c44241wy.A09;
        this.A01 = c44241wy.A04;
        this.A00 = 2.0f;
        this.A02 = c44241wy.A05;
        this.A05 = c44241wy.A08;
        this.A08 = false;
        this.A04 = c44241wy.A07;
    }

    public final C44241wy A00() {
        AnonymousClass050 anonymousClass050 = this.A01;
        boolean z = this.A07;
        InterfaceC78163k8 interfaceC78163k8 = this.A03;
        Integer num = this.A06;
        float f = this.A00;
        return new C44241wy(anonymousClass050, this.A02, interfaceC78163k8, this.A04, this.A05, num, f, 0, 0, 0, z, false, false, false, this.A08);
    }

    public final void A01(EnumC44251wz enumC44251wz) {
        C24750yX.A0G(enumC44251wz, 0);
        this.A04 = enumC44251wz;
    }
}
