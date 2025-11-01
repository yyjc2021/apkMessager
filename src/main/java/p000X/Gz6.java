package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class Gz6 implements InterfaceC36355HPg {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ GAR A01;

    public Gz6(FbUserSession fbUserSession, GAR gar) {
        this.A01 = gar;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC36355HPg
    public void C4R() {
        ((C48286Myd) C273418w.A0D(this.A01.A01)).A00(C0RG.A1O);
    }

    @Override // p000X.InterfaceC36355HPg
    public void onSuccess() {
        ((C48286Myd) C273418w.A0D(this.A01.A01)).A00(C0RG.A0u);
    }
}
