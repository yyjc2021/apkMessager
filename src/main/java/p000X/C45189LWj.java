package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.LWj */
/* loaded from: classes9.dex */
public final class C45189LWj extends C45I {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ InterfaceC50527OWy A01;
    public final /* synthetic */ InterfaceC50473OUk A02;
    public final /* synthetic */ C48377N0v A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ boolean A06;

    public C45189LWj(FbUserSession fbUserSession, InterfaceC50527OWy interfaceC50527OWy, InterfaceC50473OUk interfaceC50473OUk, C48377N0v c48377N0v, String str, String str2, boolean z) {
        this.A01 = interfaceC50527OWy;
        this.A04 = str;
        this.A05 = str2;
        this.A03 = c48377N0v;
        this.A00 = fbUserSession;
        this.A06 = z;
        this.A02 = interfaceC50473OUk;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        N3O n3o = (N3O) obj;
        InterfaceC50527OWy interfaceC50527OWy = this.A01;
        if (interfaceC50527OWy != null) {
            if (n3o == null) {
                interfaceC50527OWy.C7M(ECF.A1I("fetch result is null"));
            } else {
                interfaceC50527OWy.C7K(n3o, this.A05);
            }
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        C24750yX.A0G(th, 0);
        InterfaceC50527OWy interfaceC50527OWy = this.A01;
        if (interfaceC50527OWy != null) {
            C48377N0v c48377N0v = this.A03;
            MRK mrk = c48377N0v.A07;
            if (mrk == null) {
                C46853MSy c46853MSy = new C46853MSy();
                c46853MSy.A00 = 3;
                c46853MSy.A02 = 300L;
                c46853MSy.A01 = 2L;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C273318u.A06(c48377N0v.A02.A00.A00, 132808);
                mrk = new MRK();
                mrk.A01 = c46853MSy;
                mrk.A00 = 1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c48377N0v.A07 = mrk;
            }
            if (mrk.A00 > mrk.A01.A00) {
                interfaceC50527OWy.C7M(th);
                return;
            }
            C1CI c1ciA07 = C273418w.A07(c48377N0v.A03);
            RunnableC50189OFx runnableC50189OFx = new RunnableC50189OFx(this.A00, interfaceC50527OWy, this.A02, c48377N0v, this.A04, this.A05, this.A06);
            MRK mrk2 = c48377N0v.A07;
            C24750yX.A0F(mrk2);
            int i = mrk2.A00;
            C46853MSy c46853MSy2 = mrk2.A01;
            if (i > c46853MSy2.A00) {
                throw AnonymousClass001.A0P("Cannot retry anymore");
            }
            mrk2.A00 = i + 1;
            c1ciA07.A08(runnableC50189OFx, c46853MSy2.A02 * ((long) Math.pow(c46853MSy2.A01, i - 1)));
        }
    }
}
