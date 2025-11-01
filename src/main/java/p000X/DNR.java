package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DNR implements InterfaceC30066E7d {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C25136Br3 A01;

    public DNR(FbUserSession fbUserSession, C25136Br3 c25136Br3) {
        this.A00 = fbUserSession;
        this.A01 = c25136Br3;
    }

    @Override // p000X.InterfaceC30066E7d
    public void C6W(C122265pH c122265pH) throws NumberFormatException {
        C24750yX.A0G(c122265pH, 0);
        C22833AsR c22833AsRA0V = AbstractC22359AkK.A0V();
        long j = Long.parseLong(c122265pH.A06);
        C25136Br3 c25136Br3 = this.A01;
        c22833AsRA0V.A02(j, c25136Br3.A0A.indexOf(c122265pH));
        c22833AsRA0V.A07(c25136Br3.A01, C2KN.A07, C2KO.A0i, C2KS.A12);
    }
}
