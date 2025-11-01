package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.PollingInputParams;

/* renamed from: X.Tg0, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58973Tg0 implements UAG {
    public final /* synthetic */ C34820Gfu A00;
    public final /* synthetic */ TSA A01;

    public C58973Tg0(C34820Gfu c34820Gfu, TSA tsa) {
        this.A00 = c34820Gfu;
        this.A01 = tsa;
    }

    @Override // p000X.UAG
    public void Bz7(String str, String str2) {
        this.A00.DDQ();
        TSA tsa = this.A01;
        C56483S9v c56483S9v = tsa.A08;
        if (c56483S9v != null) {
            c56483S9v.A1X(str, str2);
        }
        TTy tTy = (TTy) C273418w.A0D(tsa.A05);
        FbUserSession fbUserSession = tsa.A03;
        PollingInputParams pollingInputParams = tsa.A07;
        if (pollingInputParams == null) {
            C24750yX.A0O("pollingInputParams");
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKey = pollingInputParams.A01;
        C24750yX.A0C(threadKey);
        tTy.A07(fbUserSession, threadKey, str2);
    }

    @Override // p000X.UAG
    public void onFailure(Throwable th) {
        this.A00.DDQ();
        TSA tsa = this.A01;
        C56483S9v c56483S9v = tsa.A08;
        if (AnonymousClass001.A1S(c56483S9v)) {
            if (c56483S9v == null) {
                throw AnonymousClass001.A0O();
            }
            c56483S9v.A1X(null, null);
        }
        TTy tTy = (TTy) C273418w.A0D(tsa.A05);
        FbUserSession fbUserSession = tsa.A03;
        String message = th != null ? th.getMessage() : null;
        PollingInputParams pollingInputParams = tsa.A07;
        if (pollingInputParams == null) {
            C24750yX.A0O("pollingInputParams");
            throw C0RU.createAndThrow();
        }
        ThreadKey threadKey = pollingInputParams.A01;
        C24750yX.A0C(threadKey);
        tTy.A07(fbUserSession, threadKey, message);
    }

    @Override // p000X.UAG
    public void onSuccess() {
        InterfaceC44599KzJ interfaceC44599KzJ;
        this.A00.DDQ();
        TSA tsa = this.A01;
        C56483S9v c56483S9v = tsa.A08;
        if (c56483S9v != null && (interfaceC44599KzJ = c56483S9v.A02) != null) {
            interfaceC44599KzJ.AOh(null, C0RG.A15);
        }
        TTy tTy = (TTy) C273418w.A0D(tsa.A05);
        FbUserSession fbUserSession = tsa.A03;
        PollingInputParams pollingInputParams = tsa.A07;
        if (pollingInputParams == null) {
            C24750yX.A0O("pollingInputParams");
            throw C0RU.createAndThrow();
        }
        EnumC198449Za enumC198449Za = pollingInputParams.A00;
        if (enumC198449Za == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = pollingInputParams.A01;
        C24750yX.A0C(threadKey);
        C56332fO c56332fO = new C56332fO(C18O.A0A(C18P.A0J(fbUserSession), C18M.A00(1260)), 49);
        if (c56332fO.A00.isSampled()) {
            EnumC56823SXl enumC56823SXl = EnumC56823SXl.TEXT_POLL;
            EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey);
            if (threadKey.A15()) {
                C24750yX.A0F(AbstractC22359AkK.A0r(fbUserSession).A01(new C59033Th6(3, enumC198449Za, tTy, c56332fO, enumC56823SXl, enumC77263iLA00), threadKey.A01));
                return;
            }
            String strA00 = TTy.A00(tTy, C18O.A0g(threadKey));
            S9M s9m = new S9M();
            s9m.A07("thread_id", strA00);
            s9m.A01(enumC198449Za, "entry_point");
            AbstractC56225RyY.A1C(enumC56823SXl, enumC77263iLA00, c56332fO, s9m);
        }
    }
}
