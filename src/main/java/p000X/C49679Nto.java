package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Nto */
/* loaded from: classes9.dex */
public final class C49679Nto implements OY7 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC50567OZc A01;
    public final /* synthetic */ C48164Mv3 A02;
    public final /* synthetic */ String A03;

    public C49679Nto(FbUserSession fbUserSession, InterfaceC50567OZc interfaceC50567OZc, C48164Mv3 c48164Mv3, String str) {
        this.A02 = c48164Mv3;
        this.A00 = fbUserSession;
        this.A01 = interfaceC50567OZc;
        this.A03 = str;
    }

    @Override // p000X.OY7
    public void CHk() {
    }

    @Override // p000X.OY7
    public void CHl(String str) {
        ((N2D) this.A02.A02.get()).A00(this.A00, true);
        this.A01.AGi(str);
    }

    @Override // p000X.OY7
    public void CjU() {
    }

    @Override // p000X.OY7
    public void onCancel() {
        this.A01.AGE(-1, this.A03);
    }
}
