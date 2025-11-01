package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GvX implements InterfaceC36350HPb {
    public final FbUserSession A00;
    public final C31762EsC A01;
    public final InterfaceC36350HPb A02;
    public final /* synthetic */ GLE A03;

    public GvX(FbUserSession fbUserSession, C31762EsC c31762EsC, InterfaceC36350HPb interfaceC36350HPb, GLE gle) {
        this.A03 = gle;
        this.A01 = c31762EsC;
        this.A00 = fbUserSession;
        this.A02 = interfaceC36350HPb;
    }

    @Override // p000X.InterfaceC36350HPb
    public void onFailure(Throwable th) {
        String string = !(th instanceof C36177HHq) ? th.toString() : null;
        GLE gle = this.A03;
        FbUserSession fbUserSession = this.A00;
        C31762EsC c31762EsC = this.A01;
        boolean zA1a = ECK.A1a(gle.A04());
        boolean z = c31762EsC.A08;
        if (zA1a) {
            GLE.A01(c31762EsC, new C36250HLa(fbUserSession, gle, z ? 0 : 1));
        } else {
            new HIt(gle instanceof C32233F6m ? (C34447GSv) ((C32233F6m) gle).A0B.getValue() : ((C32232F6l) gle).A09, z ? 0 : 1).invoke(c31762EsC.A01, c31762EsC.A07, c31762EsC.A05, string, c31762EsC.A02, c31762EsC.A00, c31762EsC.A03, c31762EsC.A04);
        }
        InterfaceC36350HPb interfaceC36350HPb = this.A02;
        if (interfaceC36350HPb != null) {
            interfaceC36350HPb.onFailure(th);
        }
    }

    @Override // p000X.InterfaceC36350HPb
    public void onSuccess() {
        C31762EsC c31762EsC = this.A01;
        GLE gle = this.A03;
        boolean z = gle instanceof C32233F6m;
        if ((z ? (C32966FgA) C273418w.A0D(((C32233F6m) gle).A04) : (C32966FgA) C273418w.A0D(((C32232F6l) gle).A04)).A01(c31762EsC.A01)) {
            (z ? (C32966FgA) C273418w.A0D(((C32233F6m) gle).A04) : (C32966FgA) C273418w.A0D(((C32232F6l) gle).A04)).A00(c31762EsC.A08 ? C0RG.A00 : C0RG.A01, C0RG.A00, c31762EsC.A07);
        }
        FbUserSession fbUserSession = this.A00;
        boolean zA1a = ECK.A1a(gle.A04());
        boolean z2 = c31762EsC.A08;
        if (zA1a) {
            GLE.A01(c31762EsC, new C36250HLa(fbUserSession, gle, z2 ? 2 : 3));
        } else {
            GLE.A02(c31762EsC, new HIs(z ? (C34447GSv) ((C32233F6m) gle).A0B.getValue() : ((C32232F6l) gle).A09, z2 ? 2 : 3));
        }
        InterfaceC36350HPb interfaceC36350HPb = this.A02;
        if (interfaceC36350HPb != null) {
            interfaceC36350HPb.onSuccess();
        }
    }
}
