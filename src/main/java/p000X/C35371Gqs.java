package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;

/* renamed from: X.Gqs */
/* loaded from: classes7.dex */
public final class C35371Gqs implements HPN {
    @Override // p000X.HPN
    public boolean ADR(C32933FfO c32933FfO) {
        C24750yX.A0G(c32933FfO, 0);
        return c32933FfO.A01 == FLI.MESSENGER && c32933FfO.A00 == C2B8.A03;
    }

    @Override // p000X.HPN
    public GDU AJm(FbUserSession fbUserSession, C32933FfO c32933FfO) {
        ImmutableList immutableListA0r = AbstractC22358AkJ.A0r(ECG.A0j(c32933FfO, 1), new GCF(ClientDataSourceIdentifier.A0K, null));
        boolean z = c32933FfO.A04;
        boolean z2 = c32933FfO.A05;
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        builderA0x.addAll(ImmutableList.m413of((Object) C51b.A07, (Object) C51b.A0F, (Object) C51b.A0R));
        if (z2) {
            builderA0x.add((Object) C51b.A05);
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) new GCF(ClientDataSourceIdentifier.A07, immutableListA01));
        HashSet hashSetA12 = ECH.A12();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0e(C1C4.A01(builder), immutableListA0r));
        C2N6.A07(immutableListCopyOf, "dataSourceConfigurations");
        return new GDU(immutableListCopyOf, null, hashSetA12, z);
    }
}
