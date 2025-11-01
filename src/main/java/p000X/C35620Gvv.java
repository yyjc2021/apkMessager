package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.service.model.NewMessageResult;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;

/* renamed from: X.Gvv */
/* loaded from: classes7.dex */
public final class C35620Gvv implements InterfaceC36352HPd {
    @Override // p000X.InterfaceC36352HPd
    public EnumC32462FLe AEk(FbUserSession fbUserSession, NewMessageResult newMessageResult) {
        C24750yX.A0G(newMessageResult, 1);
        ImmutableMap immutableMap = newMessageResult.A01.A1B;
        if (immutableMap != null) {
            Iterator itA15 = ECH.A15(immutableMap);
            while (itA15.hasNext()) {
                String strA0j = AnonymousClass001.A0j(AnonymousClass001.A13(itA15));
                if (strA0j != null) {
                    int iHashCode = strA0j.hashCode();
                    if (iHashCode != 134674414) {
                        if (iHashCode != 601899204) {
                            if (iHashCode == 2110180056 && strA0j.equals("no_push")) {
                                return EnumC32462FLe.A05;
                            }
                        } else if (strA0j.equals(C18M.A00(244))) {
                            return EnumC32462FLe.A04;
                        }
                    } else if (strA0j.equals("force_push")) {
                        return EnumC32462FLe.A03;
                    }
                }
            }
        }
        return EnumC32462FLe.A02;
    }

    @Override // p000X.InterfaceC36352HPd
    public String name() {
        return "TagRule";
    }
}
