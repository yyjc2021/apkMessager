package p000X;

import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphservice.interfaces.Summary;

/* loaded from: classes8.dex */
public final class JW4 {
    public InterfaceC140006gt A00;
    public C44101wk A01;

    public void A00(GraphQLResult graphQLResult) {
        C44101wk c44101wk;
        synchronized (this) {
            c44101wk = this.A01;
        }
        if (c44101wk != null) {
            Object obj = ((AbstractC1519679d) graphQLResult).A03;
            int iOrdinal = ((AbstractC1519679d) graphQLResult).A01.ordinal();
            EnumC36982HgW enumC36982HgW = iOrdinal != 0 ? iOrdinal != 2 ? EnumC36982HgW.FROM_LOCAL_CACHE : EnumC36982HgW.FROM_LOCAL_STALE_CACHE : EnumC36982HgW.FROM_NETWORK;
            EnumC46569MFw enumC46569MFw = EnumC46569MFw.IDLE_STATE;
            Summary summary = ((AbstractC1519679d) graphQLResult).A02;
            if (c44101wk.A0V() != null) {
                c44101wk.A0T(AbstractC22352AkD.A0U(new Object[]{enumC46569MFw, obj, enumC36982HgW, summary, null}, 0), "updateState:GraphQLRootQuerySection.updateState");
            }
            AbstractC90174Ip.A0L(c44101wk, C0RG.A0C, null, false);
        }
    }
}
