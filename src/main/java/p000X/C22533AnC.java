package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.AnC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22533AnC implements HPY {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C44811xz A01;
    public final /* synthetic */ InterfaceC88884Cl A02;

    public C22533AnC(FbUserSession fbUserSession, C44811xz c44811xz, InterfaceC88884Cl interfaceC88884Cl) {
        this.A02 = interfaceC88884Cl;
        this.A01 = c44811xz;
        this.A00 = fbUserSession;
    }

    @Override // p000X.HPY
    public void CA3() {
        this.A01.A03(this.A00, this.A02);
    }

    @Override // p000X.HPY
    public void CeO() {
        this.A01.A02(this.A00, this.A02);
    }
}
