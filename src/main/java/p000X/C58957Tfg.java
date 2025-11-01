package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Tfg, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58957Tfg implements HP2 {
    public C4G2 A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public AnonymousClass644 A05;
    public U9Y A06;

    @Override // p000X.HP2
    public void BeH() {
        throw AnonymousClass001.A0q("GqlMontageListFetcher does not support loadMore");
    }

    @Override // p000X.HP2
    public AnonymousClass644 DC7(FbUserSession fbUserSession, U9Y u9y, EnumC476227t enumC476227t) {
        C24750yX.A0H(enumC476227t, 0, fbUserSession);
        this.A06 = u9y;
        if (this.A00 == null) {
            this.A00 = new C56487SAb(this, 0);
        }
        ((C4EX) C273418w.A0D(this.A03)).Cwp(this.A00);
        ((C4EX) C273418w.A0D(this.A03)).DCN(new C476327u(fbUserSession, enumC476227t, false, false));
        return this.A05;
    }
}
