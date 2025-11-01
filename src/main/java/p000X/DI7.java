package p000X;

import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;

/* loaded from: classes6.dex */
public final class DI7 implements C4Z9 {
    public final /* synthetic */ MetaAiThreadSummaryRepository A00;
    public final /* synthetic */ InterfaceC89104Dm A01;

    public DI7(MetaAiThreadSummaryRepository metaAiThreadSummaryRepository, InterfaceC89104Dm interfaceC89104Dm) {
        this.A01 = interfaceC89104Dm;
        this.A00 = metaAiThreadSummaryRepository;
    }

    @Override // p000X.C4Z9
    public void C4b(String str) {
        C24750yX.A0G(str, 0);
        InterfaceC89104Dm interfaceC89104Dm = this.A01;
        if (interfaceC89104Dm.BV1()) {
            D8O.A00(this.A00.A08, "acs_token_end");
            AbstractC22364AkP.A1A(str, interfaceC89104Dm);
        }
    }

    @Override // p000X.C4Z9
    public void CXj(C92434Tx c92434Tx) {
        C24750yX.A0G(c92434Tx, 0);
        InterfaceC89104Dm interfaceC89104Dm = this.A01;
        if (interfaceC89104Dm.BV1()) {
            D8O d8o = this.A00.A08;
            D8O.A00(d8o, "acs_token_end");
            D8O.A00(d8o, "acs_token_retrieved");
            interfaceC89104Dm.resumeWith(c92434Tx);
        }
    }
}
