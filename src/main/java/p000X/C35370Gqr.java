package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: X.Gqr */
/* loaded from: classes7.dex */
public final class C35370Gqr implements HPN {
    @Override // p000X.HPN
    public boolean ADR(C32933FfO c32933FfO) {
        C24750yX.A0G(c32933FfO, 0);
        if (c32933FfO.A01 != FLI.MESSENGER) {
            return false;
        }
        C2B8 c2b8 = c32933FfO.A00;
        return c2b8 == C2B8.A0O || c2b8 == C2B8.A0M || c2b8 == C2B8.A0K || c2b8 == C2B8.A0L || c2b8 == C2B8.A0N || c2b8 == C2B8.A0P || c2b8 == C2B8.A0J;
    }

    @Override // p000X.HPN
    public GDU AJm(FbUserSession fbUserSession, C32933FfO c32933FfO) {
        C24750yX.A0G(c32933FfO, 1);
        ArrayList arrayListA1E = AbstractC16250gj.A1E(new GCF(ClientDataSourceIdentifier.A0K, null));
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object[]) new C51b[]{C51b.A07, C51b.A0F, C51b.A0R, C51b.A0U});
        ImmutableList immutableListBuild = builder.build();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new GCF(ClientDataSourceIdentifier.A07, immutableListBuild));
        ImmutableList immutableListA0d = C18N.A0d(AbstractC12100Xa.A0e(arrayListA0t, arrayListA1E));
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        return new GDU(immutableListA0d, c32933FfO.A02, AbstractC93764aE.A0e("selectedUsersFbIds", hashSetA0x, hashSetA0x), false);
    }
}
