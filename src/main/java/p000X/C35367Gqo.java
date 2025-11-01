package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;

/* renamed from: X.Gqo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35367Gqo implements HPN {
    @Override // p000X.HPN
    public boolean ADR(C32933FfO c32933FfO) {
        C24750yX.A0G(c32933FfO, 0);
        return c32933FfO.A01 == FLI.MESSENGER && c32933FfO.A00 == C2B8.A0F;
    }

    @Override // p000X.HPN
    public GDU AJm(FbUserSession fbUserSession, C32933FfO c32933FfO) {
        HashSet hashSetA12 = ECH.A12();
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(new GCF(ClientDataSourceIdentifier.A0F, null));
        ClientDataSourceIdentifier clientDataSourceIdentifier = ClientDataSourceIdentifier.A07;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object[]) new C51b[]{C51b.A07, C51b.A0R});
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0e(AbstractC93734aB.A0y(new GCF(clientDataSourceIdentifier, C1C4.A01(builder))), immutableListA0y));
        C2N6.A07(immutableListCopyOf, "dataSourceConfigurations");
        return new GDU(immutableListCopyOf, null, hashSetA12, false);
    }
}
