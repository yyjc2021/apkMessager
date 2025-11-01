package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Bn2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24887Bn2 extends C1H4 {
    public final int A00;
    public final FbUserSession A01;

    public C24887Bn2(FbUserSession fbUserSession, int i) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A00 = i;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        int i = this.A00;
        for (int i2 = 0; i2 < i; i2++) {
            C29Y c29y = C29X.A02;
            C29X c29xA0G = AbstractC22362AkN.A0G(null, 8.0d, 0);
            C41681s6 c41681s6 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            int i3 = 0;
            do {
                BZJ bzjA05 = C25379Bvf.A05(c2h4A0V2.A00);
                bzjA05.A0u(4.0f);
                C27773D3j.A00(bzjA05, i3);
                bzjA05.A2R(EnumC25909CJh.A04);
                bzjA05.A0V(0.66871166f);
                bzjA05.A2P(12.0f);
                bzjA05.A0K();
                C25379Bvf c25379BvfA2N = bzjA05.A2N();
                C24750yX.A0C(c25379BvfA2N);
                c2h4A0V2.A00(c25379BvfA2N);
                i3++;
            } while (i3 < 3);
            AbstractC22353AkE.A1J(c41681s6, c2h4A0V2, c2h4A0V, c29xA0G);
        }
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
