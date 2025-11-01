package p000X;

import com.facebook.payments.p2p.service.model.sync.FetchIrisSequenceIdResult;
import java.util.ArrayList;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nom */
/* loaded from: classes9.dex */
public final class C49466Nom implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "FetchIrisSequenceIdMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C864640t c864640tA0M = ECK.A0M(new BasicNameValuePair("q", "viewer() { peer_to_peer_payments { iris_sequence_id } }"), arrayListA0t);
        AbstractC44810L6p.A1F(c864640tA0M, "fetchIrisSequenceId");
        c864640tA0M.A0F = "graphql";
        return AbstractC44812L6r.A0V(c864640tA0M, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC78133k5 abstractC78133k5A0e = AbstractC44814L6t.A0e(c867842a);
        do {
            abstractC78133k5A0e.A22();
            if (!abstractC78133k5A0e.A1U()) {
                FetchIrisSequenceIdResult fetchIrisSequenceIdResult = new FetchIrisSequenceIdResult();
                fetchIrisSequenceIdResult.mIrisSequenceId = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return fetchIrisSequenceIdResult;
            }
        } while (abstractC78133k5A0e.A1q() != "peer_to_peer_payments");
        abstractC78133k5A0e.A22();
        return abstractC78133k5A0e.A1G(FetchIrisSequenceIdResult.class);
    }
}
