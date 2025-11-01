package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.Set;

/* loaded from: classes7.dex */
public final class F7Y extends AbstractC63362tn {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ThreadSummary A02;
    public final /* synthetic */ HNG A03;
    public final /* synthetic */ C41331rM A04;
    public final /* synthetic */ C1070651d A05;
    public final /* synthetic */ String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F7Y(FbUserSession fbUserSession, ThreadSummary threadSummary, HNG hng, C41331rM c41331rM, C1070651d c1070651d, String str, long j) {
        super("message_search_query_status");
        this.A06 = str;
        this.A05 = c1070651d;
        this.A00 = j;
        this.A04 = c41331rM;
        this.A02 = threadSummary;
        this.A03 = hng;
        this.A01 = fbUserSession;
    }

    @Override // p000X.AbstractC63362tn
    public void A01(Set set) {
        String str;
        C24750yX.A0G(set, 0);
        if (!set.contains("message_search_query_status") || (str = this.A06) == null || str.length() == 0) {
            return;
        }
        C41331rM c41331rM = this.A04;
        ThreadSummary threadSummary = this.A02;
        long j = this.A00;
        this.A05.A04(Long.valueOf(j), str, 2).addResultCallback(new GxU(this.A01, threadSummary, this.A03, c41331rM, str, 3, j));
    }
}
