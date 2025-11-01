package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.K3n */
/* loaded from: classes8.dex */
public final class C42334K3n implements InterfaceC44211Kst {
    public final C273418w A00;
    public final FbUserSession A01;

    public C42334K3n(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = C273518x.A00(16661);
    }

    @Override // p000X.InterfaceC44211Kst
    public void Beq(EnumC39814IvL enumC39814IvL, String str, String str2, Throwable th) {
        if (AbstractC22359AkK.A03(enumC39814IvL) >= 4) {
            ((C35261ff) C273418w.A0D(this.A00)).A01("messenger_location_sharing_errors");
        }
    }
}
