package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.BitSet;
import java.util.HashMap;

/* loaded from: classes5.dex */
public final class AIS implements InterfaceC22036AeY {
    public FbUserSession A00;
    public ThreadKey A01;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        boolean zA0U = C24750yX.A0U(context, interfaceC1519178w);
        if (interfaceC1519178w instanceof C9IC) {
            C9IC c9ic = (C9IC) interfaceC1519178w;
            if (c9ic.f679$t == zA0U && c9ic.A00 == C6FS.A0C) {
                Object obj = c9ic.A01;
                ThreadKey threadKey = this.A01;
                C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
                HashMap mapA0w = AnonymousClass001.A0w();
                HashMap mapA0w2 = AnonymousClass001.A0w();
                HashMap mapA0w3 = AnonymousClass001.A0w();
                new BitSet(zA0U ? 1 : 0);
                mapA0w.put("consumer_id", String.valueOf(threadKey.A05));
                String strA15 = AbstractC93734aB.A15(threadKey);
                if (obj != null) {
                    mapA0w.put("business_id", strA15);
                    mapA0w.put("ad_id", obj);
                } else {
                    mapA0w.put("business_id", strA15);
                }
                AbstractC204359mu.A00(context, c49946O5fA0M, mapA0w3, mapA0w2, mapA0w);
            }
        }
    }
}
