package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class AG8 implements InterfaceC22176Ah4 {
    public final /* synthetic */ C8Qg A00;
    public final /* synthetic */ InterfaceC89104Dm A01;

    public AG8(C8Qg c8Qg, InterfaceC89104Dm interfaceC89104Dm) {
        this.A00 = c8Qg;
        this.A01 = interfaceC89104Dm;
    }

    @Override // p000X.InterfaceC22176Ah4
    public void C30(FbUserSession fbUserSession, boolean z) {
        C1E6.A0D(new C191138zB(this.A01, 13), this.A00.A03.AmL());
    }

    @Override // p000X.InterfaceC22176Ah4
    public void C31(Throwable th) {
        this.A01.resumeWith(new C0AK(th));
    }

    @Override // p000X.InterfaceC22176Ah4
    public void C32(Integer num) {
    }
}
