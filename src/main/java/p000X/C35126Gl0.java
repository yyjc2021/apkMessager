package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Gl0 */
/* loaded from: classes7.dex */
public final class C35126Gl0 implements InterfaceC36345HOw {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ F03 A01;

    public C35126Gl0(FbUserSession fbUserSession, F03 f03) {
        this.A01 = f03;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC36345HOw
    public void close() {
        F03.A00(this.A01);
    }

    @Override // p000X.InterfaceC36345HOw
    public void onFinish() {
        F03.A00(this.A01);
    }
}
