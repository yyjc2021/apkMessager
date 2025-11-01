package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.2SM */
/* loaded from: classes2.dex */
public final class C2SM implements C44B {
    public C2SN A00;
    public String A01;
    public final FbUserSession A02;

    public C2SM(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A00 = (C2SN) C1C7.A01(null, null, fbUserSession, 67890);
    }

    @Override // p000X.C44B
    public synchronized Map Ail() {
        ImmutableMap immutableMapBuild;
        ImmutableMap.Builder builderA0O = C18O.A0O();
        String str = this.A01;
        if (str == null) {
            str = "";
        }
        builderA0O.put("latestRankingUpdate", str);
        StringBuilder sbA0o = AnonymousClass001.A0o("{ \n");
        String str2 = ((FbUserSessionImpl) this.A02).A00;
        for (C28061Ce c28061Ce : AbstractC16250gj.A1H(C2SN.A0B, C2SN.A09, C2SN.A05, C2SN.A02, C2SN.A06, C2SN.A04, C2SN.A03, C2SN.A01, C2SN.A0E, C2SN.A0D, C2SN.A08, C2SN.A0C, C2SN.A07)) {
            sbA0o.append("   ");
            sbA0o.append(c28061Ce);
            sbA0o.append(": ");
            C2SN c2sn = this.A00;
            C24750yX.A0G(c28061Ce, 1);
            sbA0o.append(C2SN.A00(c2sn).BMb(c28061Ce.A06(str2)));
            sbA0o.append("\n");
        }
        sbA0o.append("   Refresh Time in Seconds: ");
        sbA0o.append(TimeUnit.MILLISECONDS.toSeconds(C18O.A06(C2SN.A00(this.A00), C2SN.A0A.A06(str2))));
        sbA0o.append("\n");
        sbA0o.append("   vm_weight_source: ");
        sbA0o.append("GraphQL");
        String strA0e = AnonymousClass001.A0e("\n}", sbA0o);
        C24750yX.A0C(strA0e);
        builderA0O.put("VALUE_MODEL_WEIGHTS", strA0e);
        immutableMapBuild = builderA0O.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }
}
