package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Ba0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24079Ba0 extends C1H4 {
    public FbUserSession A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A0H, zA1b ? 1 : 0, AbstractC165627oS.A0F());
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        int i = 0;
        do {
            BZJ bzjA05 = C25379Bvf.A05(c2h4A0V.A00);
            bzjA05.A0u(4.0f);
            C27773D3j.A00(bzjA05, i);
            bzjA05.A2R(EnumC25909CJh.A04);
            bzjA05.A0V(0.66871166f);
            bzjA05.A2P(8.0f);
            bzjA05.A0K();
            C25379Bvf c25379BvfA2N = bzjA05.A2N();
            C24750yX.A0C(c25379BvfA2N);
            c2h4A0V.A00(c25379BvfA2N);
            i++;
        } while (i < 3);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0Q);
    }
}
