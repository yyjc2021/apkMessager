package p000X;

/* loaded from: classes8.dex */
public final class K94 implements C4K8 {
    public final C0K4 A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public K94(C3OZ c3oz) {
        Integer num = C0RG.A00;
        this.A01 = AnonymousClass016.A00(num, new C50366OOc(c3oz, 38));
        this.A03 = AnonymousClass016.A00(num, new HTR(29, this, c3oz));
        this.A05 = AnonymousClass016.A00(num, new C50366OOc(c3oz, 39));
        this.A04 = AnonymousClass016.A00(num, new HTR(30, this, c3oz));
        this.A00 = AnonymousClass016.A00(num, new HTR(28, c3oz, this));
        this.A02 = AnonymousClass016.A00(num, new HTR(27, this, c3oz));
    }

    @Override // p000X.C4K8
    public C52792Wy Akw() {
        return (C52792Wy) C18N.A0q(this.A02);
    }

    @Override // p000X.C4K8
    public C52292Tj Axj() {
        return (C52292Tj) this.A03.getValue();
    }

    @Override // p000X.C4K8
    public C52292Tj BEQ() {
        return (C52292Tj) this.A04.getValue();
    }

    @Override // p000X.C4K8
    public InterfaceC76643fi BER() {
        return (InterfaceC76643fi) this.A05.getValue();
    }
}
