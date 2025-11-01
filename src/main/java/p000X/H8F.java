package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class H8F implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C140926iV A02;

    public H8F(FbUserSession fbUserSession, C140926iV c140926iV, long j) {
        this.A02 = c140926iV;
        this.A01 = fbUserSession;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        GDK gdkA04 = C140926iV.A04(this.A02);
        AbstractC93744aC.A0O(gdkA04.A01).flowEndFail(this.A00, AbstractC33134FkX.A00(C0RG.A01), th.getMessage());
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }
}
