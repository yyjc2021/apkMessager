package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import java.util.List;

/* renamed from: X.Tfw, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58969Tfw implements E80 {
    public final /* synthetic */ C57198SiY A00;

    public C58969Tfw(C57198SiY c57198SiY) {
        this.A00 = c57198SiY;
    }

    @Override // p000X.E80
    public final void Cec(int i, boolean z) {
        String str;
        TSA tsa = this.A00.A06.A00.A06;
        if (tsa == null) {
            str = "presenter";
        } else {
            List list = tsa.A0D;
            if (i < 0 || i >= list.size()) {
                return;
            }
            PollingPublishedOption pollingPublishedOption = (PollingPublishedOption) list.get(i);
            PollingPublishedOption pollingPublishedOption2 = null;
            if (pollingPublishedOption != null) {
                String str2 = pollingPublishedOption.A03;
                boolean z2 = pollingPublishedOption.A07;
                String str3 = pollingPublishedOption.A04;
                String str4 = pollingPublishedOption.A05;
                pollingPublishedOption2 = new PollingPublishedOption(pollingPublishedOption.A01, pollingPublishedOption.A02, str2, str3, str4, pollingPublishedOption.A00, z, z2);
            }
            list.set(i, pollingPublishedOption2);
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
