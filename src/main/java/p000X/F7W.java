package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mci.PrivacyContext;
import java.util.Set;

/* loaded from: classes7.dex */
public final class F7W extends AbstractC63362tn {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ HND A02;
    public final /* synthetic */ C41331rM A03;
    public final /* synthetic */ PrivacyContext A04;
    public final /* synthetic */ String A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F7W(FbUserSession fbUserSession, HND hnd, C41331rM c41331rM, PrivacyContext privacyContext, String str, long j) {
        super("FTSACTMessageSearchLoadClientMessagePk");
        this.A03 = c41331rM;
        this.A00 = j;
        this.A05 = str;
        this.A04 = privacyContext;
        this.A02 = hnd;
        this.A01 = fbUserSession;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        C24750yX.A0G(set, 0);
        if (set.contains("FTSACTMessageSearchLoadClientMessagePk")) {
            C41331rM c41331rM = this.A03;
            long j = this.A00;
            String str = this.A05;
            PrivacyContext privacyContext = this.A04;
            HND hnd = this.A02;
            FbUserSession fbUserSession = this.A01;
            ((C1070651d) AbstractC29061Hl.A06(fbUserSession, 99116)).A03(privacyContext, str, j).addResultCallback(new C35646Gwv(21, j, c41331rM, hnd, AbstractC29061Hl.A02(fbUserSession, 16585)));
        }
    }
}
