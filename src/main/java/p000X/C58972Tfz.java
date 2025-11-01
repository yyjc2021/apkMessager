package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Tfz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58972Tfz implements UAG {
    public final /* synthetic */ C34820Gfu A00;
    public final /* synthetic */ TG3 A01;

    public C58972Tfz(C34820Gfu c34820Gfu, TG3 tg3) {
        this.A00 = c34820Gfu;
        this.A01 = tg3;
    }

    @Override // p000X.UAG
    public void Bz7(String str, String str2) {
        this.A00.DDQ();
        TG3 tg3 = this.A01;
        C56482S9u c56482S9u = tg3.A05;
        if (c56482S9u != null) {
            c56482S9u.A1X(str, str2);
        }
        TTy tTy = (TTy) C273418w.A0D(tg3.A03);
        FbUserSession fbUserSession = tg3.A02;
        EnumC198449Za enumC198449Za = tg3.A01;
        ThreadKey threadKey = tg3.A04;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        tTy.A03(enumC198449Za, fbUserSession, threadKey, str2);
    }

    @Override // p000X.UAG
    public void onFailure(Throwable th) {
        this.A00.DDQ();
        TG3 tg3 = this.A01;
        C56482S9u c56482S9u = tg3.A05;
        if (c56482S9u != null) {
            c56482S9u.A1X(null, null);
        }
        TTy tTy = (TTy) C273418w.A0D(tg3.A03);
        FbUserSession fbUserSession = tg3.A02;
        EnumC198449Za enumC198449Za = tg3.A01;
        String message = th == null ? "" : th.getMessage();
        ThreadKey threadKey = tg3.A04;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        tTy.A03(enumC198449Za, fbUserSession, threadKey, message);
    }

    @Override // p000X.UAG
    public void onSuccess() {
        InterfaceC44599KzJ interfaceC44599KzJ;
        this.A00.DDQ();
        TG3 tg3 = this.A01;
        C56482S9u c56482S9u = tg3.A05;
        if (c56482S9u != null && (interfaceC44599KzJ = c56482S9u.A02) != null) {
            interfaceC44599KzJ.AOh(null, C0RG.A15);
        }
        TTy tTy = (TTy) C273418w.A0D(tg3.A03);
        FbUserSession fbUserSession = tg3.A02;
        EnumC198449Za enumC198449Za = tg3.A01;
        ThreadKey threadKey = tg3.A04;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        C56332fO c56332fO = new C56332fO(C18O.A0A(C18P.A0J(fbUserSession), C18M.A00(1902)), 177);
        if (c56332fO.A00.isSampled()) {
            EnumC56823SXl enumC56823SXl = EnumC56823SXl.TEXT_POLL;
            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
            if (enumC198449Za == null) {
                enumC198449Za = EnumC198449Za.UNKNOWN;
            }
            if (threadKey.A15()) {
                C24750yX.A0F(AbstractC22359AkK.A0r(fbUserSession).A01(new C59033Th6(4, enumC198449Za, tTy, c56332fO, enumC56823SXl, enumC77263iLA00), threadKey.A01));
                return;
            }
            String strA00 = TTy.A00(tTy, C18O.A0g(threadKey));
            S9Q s9q = new S9Q();
            AbstractC56224RyX.A0s(enumC198449Za, s9q, strA00);
            AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iLA00, c56332fO, s9q);
        }
    }
}
