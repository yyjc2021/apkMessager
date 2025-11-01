package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.Iterator;

/* renamed from: X.K3x, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42344K3x implements OXY {
    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        Iterator it = ((JO4) C1C7.A04(fbUserSession, 115285)).A00.A0A().iterator();
        int i = 1;
        while (it.hasNext()) {
            C118825ig c118825ig = (C118825ig) AbstractC36438HSt.A0t(it);
            if (c118825ig != null) {
                builderA0O.put(AbstractC10760Rg.A0V("NT Callsite", i), String.valueOf(AbstractC42032JuC.A09(c118825ig)));
                i++;
            }
        }
        return builderA0O.build();
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return RegularImmutableMap.A03;
    }

    @Override // p000X.OXY
    public String getName() {
        return "NTBugReport";
    }
}
