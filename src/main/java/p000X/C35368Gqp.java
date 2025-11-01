package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: X.Gqp */
/* loaded from: classes7.dex */
public final class C35368Gqp implements HPN {
    @Override // p000X.HPN
    public boolean ADR(C32933FfO c32933FfO) {
        C24750yX.A0G(c32933FfO, 0);
        return c32933FfO.A01 == FLI.MESSENGER && c32933FfO.A00 == C2B8.A0H;
    }

    @Override // p000X.HPN
    public GDU AJm(FbUserSession fbUserSession, C32933FfO c32933FfO) {
        ImmutableList.Builder builderA0j = ECG.A0j(c32933FfO, 1);
        builderA0j.add((Object) new GCF(ClientDataSourceIdentifier.A0K, null));
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object[]) new C51b[]{C51b.A07, C51b.A0R});
        ImmutableList immutableListBuild = builder.build();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new GCF(ClientDataSourceIdentifier.A07, immutableListBuild));
        builderA0j.addAll(arrayListA0t);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        ImmutableList immutableListBuild2 = builderA0j.build();
        C2N6.A07(immutableListBuild2, "dataSourceConfigurations");
        return new GDU(immutableListBuild2, c32933FfO.A02, AbstractC93764aE.A0e("selectedUsersFbIds", hashSetA0x, hashSetA0x), false);
    }
}
