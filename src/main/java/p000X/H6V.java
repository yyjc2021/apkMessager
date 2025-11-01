package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H6V implements C2YB {
    public FbUserSession A00;
    public MigColorScheme A01;

    @Override // p000X.C2YB
    public /* bridge */ /* synthetic */ C1GB Cpm(C41681s6 c41681s6, Object obj, Object obj2) {
        C31782EtI c31782EtI = (C31782EtI) obj;
        C18O.A1K(c41681s6, 0, c31782EtI);
        LightColorScheme.A00();
        long jA06 = AbstractC165607oQ.A06(new C08O(C5A8.class));
        ImmutableList immutableListA00 = AbstractC07670Bu.A00(c31782EtI.A01);
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(migColorScheme, 0);
        C5A8 c5a8 = new C5A8();
        c5a8.A00 = jA06;
        c5a8.A02 = immutableListA00;
        c5a8.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22359AkK.A0R(c41681s6, c5a8);
    }
}
