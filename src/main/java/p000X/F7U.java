package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Set;

/* loaded from: classes7.dex */
public final class F7U extends AbstractC63362tn {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C113665Uw A01;
    public final /* synthetic */ ThreadKey A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F7U(FbUserSession fbUserSession, C113665Uw c113665Uw, ThreadKey threadKey) {
        super("CutoverFetchFromOpenThreadId");
        this.A02 = threadKey;
        this.A01 = c113665Uw;
        this.A00 = fbUserSession;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        ThreadKey threadKey = this.A02;
        long jA0x = threadKey.A0x();
        C113665Uw c113665Uw = this.A01;
        C112695Px c112695Px = (C112695Px) C273418w.A0D(c113665Uw.A05);
        FbUserSession fbUserSessionA05 = C273418w.A05(c113665Uw.A02);
        EDN edn = new EDN(17, threadKey, this.A00, c113665Uw);
        C24750yX.A0G(fbUserSessionA05, 1);
        C112695Px.A00(fbUserSessionA05, c112695Px).A00(null, jA0x).Cwv(C112695Px.A01(c112695Px)).D4A(edn);
    }
}
