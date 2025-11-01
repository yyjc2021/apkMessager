package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes8.dex */
public final class KIP implements InterfaceC44474KxG {
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C41851JqW A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KIP(FbUserSession fbUserSession, C41851JqW c41851JqW, String str, String str2, String str3, int i) {
        this.A02 = c41851JqW;
        this.A01 = fbUserSession;
        this.A00 = i;
        this.A04 = str;
        this.A05 = str2;
        this.A03 = str3;
    }

    @Override // p000X.InterfaceC44474KxG
    public void onFailure(Throwable th) {
        C41851JqW.A00(this.A02, this.A04, this.A05, null, this.A03, this.A00, (short) 3);
    }

    @Override // p000X.InterfaceC44474KxG
    public void onSuccess(String str) {
        C41851JqW c41851JqW = this.A02;
        ((C41771sF) C273418w.A0D(c41851JqW.A00)).A0K(this.A01, "optin");
        C41851JqW.A00(c41851JqW, this.A04, this.A05, str, this.A03, this.A00, (short) 2);
    }
}
