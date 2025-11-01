package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tkj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59240Tkj implements OYE {
    public final C59239Tki A00;

    public C59240Tkj() {
        OXq oXq = (OXq) C271918d.A00(132546).get();
        N1b n1b = new N1b();
        C59239Tki c59239Tki = new C59239Tki();
        c59239Tki.A00 = oXq;
        c59239Tki.A01 = n1b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c59239Tki;
    }

    @Override // p000X.OYE
    public List Amo() {
        List listAmo = this.A00.Amo();
        C24750yX.A0C(listAmo);
        return listAmo;
    }

    @Override // p000X.OYE
    public OXq B2A() {
        OXq oXq = this.A00.A00;
        C24750yX.A0C(oXq);
        return oXq;
    }

    @Override // p000X.OYE
    public C48383N1o B2B() {
        return this.A00.B2B();
    }

    @Override // p000X.OYE
    public N1b B5D() {
        N1b n1b = this.A00.A01;
        C24750yX.A0C(n1b);
        return n1b;
    }
}
