package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Set;

/* loaded from: classes7.dex */
public final class F7X extends AbstractC63362tn {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C0M4 A01;
    public final /* synthetic */ C144996pk A02;
    public final /* synthetic */ C41331rM A03;
    public final /* synthetic */ C70063Ja A04;
    public final /* synthetic */ String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F7X(FbUserSession fbUserSession, C0M4 c0m4, C144996pk c144996pk, C41331rM c41331rM, C70063Ja c70063Ja, String str) {
        super("VerifyOpenMessageExists");
        this.A03 = c41331rM;
        this.A00 = fbUserSession;
        this.A05 = str;
        this.A02 = c144996pk;
        this.A04 = c70063Ja;
        this.A01 = c0m4;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        C24750yX.A0G(set, 0);
        if (set.contains("VerifyOpenMessageExists")) {
            C41331rM.A01(this.A03);
            FbUserSession fbUserSession = this.A00;
            boolean zA1X = C18N.A1X(C1CO.A03(), 72342685377176599L);
            C144996pk c144996pk = this.A02;
            String str = this.A05;
            C41331rM.A09(fbUserSession, new GxG(c144996pk, this, this.A04, this.A01, str, zA1X ? 2 : 3), str);
        }
    }
}
