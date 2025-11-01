package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* renamed from: X.Gqv */
/* loaded from: classes7.dex */
public final class C35374Gqv implements HPN {
    public final C0M4 A00 = C271818c.A00(66086);

    @Override // p000X.HPN
    public boolean ADR(C32933FfO c32933FfO) {
        if (c32933FfO.A01 != FLI.MESSENGER) {
            return false;
        }
        C2B8 c2b8 = c32933FfO.A00;
        return c2b8 == C2B8.A0S || c2b8 == C2B8.A0W;
    }

    @Override // p000X.HPN
    public GDU AJm(FbUserSession fbUserSession, C32933FfO c32933FfO) {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(ImmutableList.m411of((Object) new GCF(ClientDataSourceIdentifier.A0K, null)));
        ImmutableList.Builder builder2 = ImmutableList.builder();
        C41321rL c41321rLA0u = ECF.A0u(this.A00);
        C24750yX.A0G(fbUserSession, 0);
        C41321rL.A00(c41321rLA0u);
        if (C18N.A1X(C1CO.A08(), 36321052377498782L)) {
            builder2.add((Object) new GCF(ClientDataSourceIdentifier.A0u, null));
        }
        ImmutableList immutableListA02 = C1C4.A02(builder, ECF.A14(builder2, new GCF(ClientDataSourceIdentifier.A07, null)));
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        C2N6.A07(immutableListA02, "dataSourceConfigurations");
        return new GDU(immutableListA02, c32933FfO.A02, AbstractC93764aE.A0e("selectedUsersFbIds", hashSetA0x, hashSetA0x), false);
    }
}
