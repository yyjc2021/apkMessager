package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* renamed from: X.Gqm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35365Gqm implements HPN {
    @Override // p000X.HPN
    public boolean ADR(C32933FfO c32933FfO) {
        C24750yX.A0G(c32933FfO, 0);
        return c32933FfO.A01 == FLI.MESSENGER && c32933FfO.A00 == C2B8.A08;
    }

    @Override // p000X.HPN
    public GDU AJm(FbUserSession fbUserSession, C32933FfO c32933FfO) {
        GCF gcf = new GCF(ClientDataSourceIdentifier.A0F, null);
        HashSet hashSetA12 = ECH.A12();
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) gcf);
        C2N6.A07(immutableListM411of, "dataSourceConfigurations");
        return new GDU(immutableListM411of, null, hashSetA12, false);
    }
}
