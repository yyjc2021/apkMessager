package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* renamed from: X.Gqq */
/* loaded from: classes7.dex */
public final class C35369Gqq implements HPN {
    @Override // p000X.HPN
    public boolean ADR(C32933FfO c32933FfO) {
        C24750yX.A0G(c32933FfO, 0);
        return c32933FfO.A01 == FLI.MESSENGER && c32933FfO.A00 == C2B8.A0E;
    }

    @Override // p000X.HPN
    public GDU AJm(FbUserSession fbUserSession, C32933FfO c32933FfO) {
        C24750yX.A0G(c32933FfO, 1);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) C51b.A07);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        ImmutableList immutableListM414of = ImmutableList.m414of((Object) new GCF(ClientDataSourceIdentifier.A0n, null), (Object) new GCF(ClientDataSourceIdentifier.A0F, null), (Object) new GCF(ClientDataSourceIdentifier.A07, immutableListM411of), (Object) new GCF(ClientDataSourceIdentifier.A08, immutableListM411of));
        C2N6.A07(immutableListM414of, "dataSourceConfigurations");
        return new GDU(immutableListM414of, c32933FfO.A02, AbstractC93764aE.A0e("selectedUsersFbIds", hashSetA0x, hashSetA0x), false);
    }
}
