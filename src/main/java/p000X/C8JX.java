package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.8JX */
/* loaded from: classes5.dex */
public final class C8JX implements InterfaceC22023AeL {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C8JX(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A01 = C273318u.A00(66399);
    }

    @Override // p000X.InterfaceC22023AeL
    public void Bld(String str, byte[] bArr) {
        if (!C18N.A1X(C1CO.A08(), 36313136738933559L)) {
            return;
        }
        C273418w.A0G(this.A01);
        AbstractC30253EFc abstractC30253EFcA00 = AbstractC33482FqL.A00(new C58952lF(), bArr);
        abstractC30253EFcA00.A0o();
        Integer numValueOf = null;
        while (true) {
            C58942lE c58942lEA0h = abstractC30253EFcA00.A0h();
            byte b = c58942lEA0h.A00;
            if (b == 0) {
                abstractC30253EFcA00.A0p();
                InterfaceC22288Aj8 interfaceC22288Aj8A0m = AbstractC165627oS.A0m(this.A00);
                String str2 = EnumC175938Jd.A0J.topicName;
                String string = numValueOf.toString();
                AbstractC93754aD.A1N(str2, string, 1);
                AbstractC165637oT.A0n().A01(((C191188zH) interfaceC22288Aj8A0m).A01, new AGK(str2, string), "STATE_SYNC_MESSAGE_RECEIVED");
                return;
            }
            if (c58942lEA0h.A03 == 1 && b == 8) {
                numValueOf = Integer.valueOf(abstractC30253EFcA00.A0f());
            } else {
                TIF.A00(abstractC30253EFcA00, b);
            }
        }
    }
}
