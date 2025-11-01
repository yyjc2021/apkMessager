package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;

/* renamed from: X.Gqt */
/* loaded from: classes7.dex */
public final class C35372Gqt implements HPN {
    @Override // p000X.HPN
    public boolean ADR(C32933FfO c32933FfO) {
        C24750yX.A0G(c32933FfO, 0);
        return c32933FfO.A01 == FLI.MESSENGER && c32933FfO.A00 == C2B8.A02;
    }

    @Override // p000X.HPN
    public GDU AJm(FbUserSession fbUserSession, C32933FfO c32933FfO) {
        HashSet hashSetA12 = ECH.A12();
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) new GCF(ClientDataSourceIdentifier.A0F, null), (Object) new GCF(ClientDataSourceIdentifier.A0I, null), (Object) new GCF(ClientDataSourceIdentifier.A0H, null));
        C24750yX.A0C(immutableListM413of);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object[]) new C51b[]{C51b.A07, C51b.A0R});
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0e(AbstractC93734aB.A0y(new GCF(ClientDataSourceIdentifier.A07, C1C4.A01(builder))), immutableListM413of));
        C2N6.A07(immutableListCopyOf, "dataSourceConfigurations");
        return new GDU(immutableListCopyOf, null, hashSetA12, false);
    }
}
