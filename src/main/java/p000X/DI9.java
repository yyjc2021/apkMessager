package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.writewithai.service.WriteWithAiService;

/* loaded from: classes6.dex */
public final class DI9 implements C4Z9 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadKey A01;
    public final /* synthetic */ C70z A02;
    public final /* synthetic */ WriteWithAiService A03;
    public final /* synthetic */ InterfaceC89104Dm A04;

    public DI9(FbUserSession fbUserSession, ThreadKey threadKey, C70z c70z, WriteWithAiService writeWithAiService, InterfaceC89104Dm interfaceC89104Dm) {
        this.A04 = interfaceC89104Dm;
        this.A03 = writeWithAiService;
        this.A00 = fbUserSession;
        this.A01 = threadKey;
        this.A02 = c70z;
    }

    @Override // p000X.C4Z9
    public void C4b(String str) {
        C24750yX.A0G(str, 0);
        C18960nH.A0E("WriteWithAiService", AbstractC10760Rg.A0Z("deidentified request provider failure: ", str));
        WriteWithAiService.A09(this.A00, this.A01, this.A02, this.A03, str);
        AbstractC22364AkP.A1A(str, this.A04);
    }

    @Override // p000X.C4Z9
    public void CXj(C92434Tx c92434Tx) {
        C24750yX.A0G(c92434Tx, 0);
        InterfaceC89104Dm interfaceC89104Dm = this.A04;
        if (interfaceC89104Dm.BV1()) {
            interfaceC89104Dm.resumeWith(c92434Tx);
        }
    }
}
