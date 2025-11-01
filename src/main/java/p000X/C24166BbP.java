package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.BbP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24166BbP extends C1H4 {
    public int A00;
    public C29X A01;
    public C27315CsV A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        BZE bzeA05 = C25384Bvk.A05(c41681s6);
        bzeA05.A2P(fbUserSessionA0G);
        bzeA05.A2Q(this.A02);
        bzeA05.A01.A00 = this.A00;
        AbstractC49322Fi.A00(bzeA05, this.A01);
        C25384Bvk c25384BvkA2N = bzeA05.A2N();
        C24750yX.A0C(c25384BvkA2N);
        return c25384BvkA2N;
    }
}
