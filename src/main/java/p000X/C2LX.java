package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.2LX */
/* loaded from: classes2.dex */
public final class C2LX implements C4K8 {
    public final C0K4 A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C273418w A03;
    public final C0K4 A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;

    public C2LX(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = C273518x.A00(32783);
        Integer num = C0RG.A00;
        this.A01 = AnonymousClass016.A00(num, new C2r6(fbUserSession, 3));
        this.A02 = AnonymousClass016.A00(num, new C2r6(this, 5));
        this.A05 = AnonymousClass016.A00(num, new C2r6(this, 4));
        this.A07 = AnonymousClass016.A00(num, new C2r6(this, 7));
        this.A06 = AnonymousClass016.A00(num, new C2r6(this, 6));
        this.A00 = AnonymousClass016.A00(num, new C2r6(this, 2));
        this.A04 = AnonymousClass016.A00(num, new C2r6(this, 1));
    }

    public static final C2BC A00(C2LX c2lx) {
        return (C2BC) c2lx.A03.A00.get();
    }

    @Override // p000X.C4K8
    public C52792Wy Akw() {
        Object value = this.A04.getValue();
        C24750yX.A0C(value);
        return (C52792Wy) value;
    }

    @Override // p000X.C4K8
    public C52292Tj Axj() {
        return (C52292Tj) this.A05.getValue();
    }

    @Override // p000X.C4K8
    public C52292Tj BEQ() {
        return (C52292Tj) this.A06.getValue();
    }

    @Override // p000X.C4K8
    public InterfaceC76643fi BER() {
        return (InterfaceC76643fi) this.A07.getValue();
    }
}
