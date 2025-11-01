package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.6nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143906nx implements InterfaceC90574Ko, InterfaceC165497o5 {
    public final InterfaceC90574Ko A00;
    public final C143916ny A01;
    public final C143916ny A02;
    public final FbUserSession A03;
    public final C0K4 A04;
    public final C0K4 A05;

    public C143906nx(FbUserSession fbUserSession, InterfaceC90574Ko interfaceC90574Ko, C143886nv c143886nv) {
        this.A03 = fbUserSession;
        this.A00 = interfaceC90574Ko;
        C143916ny c143916ny = new C143916ny();
        this.A02 = c143916ny;
        this.A01 = c143916ny;
        Integer num = C0RG.A01;
        this.A05 = AnonymousClass016.A00(num, new C186528qB(c143886nv, 8));
        this.A04 = AnonymousClass016.A00(num, new C186528qB(c143886nv, 7));
    }

    @Override // p000X.InterfaceC22187AhG
    public C199689cE AlE() {
        return (C199689cE) this.A04.getValue();
    }

    @Override // p000X.InterfaceC22187AhG
    public InterfaceC22065Af1 AlG() {
        return (InterfaceC22065Af1) this.A05.getValue();
    }

    @Override // p000X.InterfaceC22187AhG
    public C143916ny B4o() {
        return this.A01;
    }

    @Override // p000X.InterfaceC165507o6
    public C143916ny BLg() {
        return this.A02;
    }

    @Override // p000X.InterfaceC90574Ko
    public boolean isEnabled() {
        return this.A00.isEnabled();
    }
}
