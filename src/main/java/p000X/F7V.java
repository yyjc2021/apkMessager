package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* loaded from: classes7.dex */
public final class F7V extends AbstractC63362tn {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ HNF A01;
    public final /* synthetic */ C41331rM A02;
    public final /* synthetic */ C1070651d A03;
    public final /* synthetic */ String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F7V(FbUserSession fbUserSession, HNF hnf, C41331rM c41331rM, C1070651d c1070651d, String str) {
        super("message_search_query_status");
        this.A04 = str;
        this.A03 = c1070651d;
        this.A02 = c41331rM;
        this.A01 = hnf;
        this.A00 = fbUserSession;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        String str;
        C24750yX.A0G(set, 0);
        if (!set.contains("message_search_query_status") || (str = this.A04) == null || str.length() == 0) {
            return;
        }
        this.A03.A04(null, str, 1).addResultCallback(new C35650Gwz(this.A02, this.A01, this.A00, str, 5));
    }
}
