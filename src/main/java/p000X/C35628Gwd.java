package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxCallback;
import java.util.Map;
import java.util.Set;

/* renamed from: X.Gwd */
/* loaded from: classes7.dex */
public final class C35628Gwd implements InterfaceC76223ei {

    /* renamed from: $t */
    public final int f1951$t = 1;
    public final Object A00;
    public final Object A01;

    public C35628Gwd(G7g g7g, G5p g5p) {
        this.A01 = g5p;
        this.A00 = EDK.A01(g7g, g5p, 17);
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        G5p g5p;
        String str;
        if (this.f1951$t == 0) {
            if (set.contains("get_pending_member_chat_suggestion_requests")) {
                D3L.A00((FbUserSession) this.A00, (D3L) this.A01);
                return;
            }
            return;
        }
        C24750yX.A0G(set, 0);
        if (!set.contains("load_status_for_query") || (str = (g5p = (G5p) this.A01).A0A) == null) {
            return;
        }
        ((C1070651d) AbstractC29061Hl.A04(g5p.A01, g5p.A02, 99116)).A0A((MailboxCallback) this.A00, AbstractC22361AkM.A0c(g5p.A03), Integer.valueOf(AbstractC33070FjS.A00(g5p.A08)), str);
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }

    public C35628Gwd(FbUserSession fbUserSession, D3L d3l) {
        this.A01 = d3l;
        this.A00 = fbUserSession;
    }
}
