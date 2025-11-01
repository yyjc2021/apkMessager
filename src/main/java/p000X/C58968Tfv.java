package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.datamodels.PollingDraftOption;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.Tfv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58968Tfv implements E80 {
    public final /* synthetic */ C57198SiY A00;

    public C58968Tfv(C57198SiY c57198SiY) {
        this.A00 = c57198SiY;
    }

    @Override // p000X.E80
    public final void Cec(int i, boolean z) {
        String str;
        TSA tsa = this.A00.A06.A00.A06;
        if (tsa == null) {
            str = "presenter";
        } else {
            List list = tsa.A0C;
            if (i < 0 || i >= list.size()) {
                return;
            }
            PollingDraftOption pollingDraftOption = (PollingDraftOption) list.get(i);
            C2N6.A06(pollingDraftOption);
            long j = pollingDraftOption.A02;
            int i2 = pollingDraftOption.A00;
            String str2 = pollingDraftOption.A04;
            boolean z2 = pollingDraftOption.A07;
            boolean z3 = pollingDraftOption.A08;
            String str3 = pollingDraftOption.A05;
            list.set(i, new PollingDraftOption(pollingDraftOption.A03, str2, str3, new HashSet(pollingDraftOption.A06), i2, pollingDraftOption.A01, j, z2, z3, z));
            tsa.A03();
            TTy tTy = (TTy) C273418w.A0D(tsa.A05);
            FbUserSession fbUserSession = tsa.A03;
            PollingInputParams pollingInputParams = tsa.A07;
            if (pollingInputParams != null) {
                ThreadKey threadKey = pollingInputParams.A01;
                C24750yX.A0C(threadKey);
                tTy.A06(fbUserSession, threadKey);
                return;
            }
            str = "pollingInputParams";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
