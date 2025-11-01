package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.KDx */
/* loaded from: classes8.dex */
public final class C42603KDx implements C45J {

    /* renamed from: $t */
    public final int f2399$t;
    public final Object A00;

    public C42603KDx(Object obj, int i) {
        this.f2399$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C45J
    public final void Buc() {
        C37744Hvw c37744Hvw;
        switch (this.f2399$t) {
            case 0:
                c37744Hvw = ((C37786HxS) this.A00).A05;
                if (c37744Hvw == null) {
                    C24750yX.A0O("locationSharingPresenter");
                    throw C0RU.createAndThrow();
                }
                break;
            case 1:
                c37744Hvw = ((C37785HxR) this.A00).A06;
                break;
            default:
                C40732JQb c40732JQb = ((C37507Hs2) this.A00).A02;
                if (c40732JQb != null) {
                    FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c40732JQb.A00);
                    C39196Iiu c39196Iiu = c40732JQb.A01;
                    C39196Iiu.A06(fbUserSessionA0M, c39196Iiu, true);
                    c39196Iiu.A0G.A02.callOnClick();
                    return;
                }
                return;
        }
        c37744Hvw.A0D();
    }
}
