package p000X;

import com.facebook.messaging.groups.plugins.core.threadsettingssecondarydata.showmemberrequestsdata.ShowMemberRequestsDataImplementation;
import java.util.Map;
import java.util.Set;

/* loaded from: classes9.dex */
public final class LCY implements InterfaceC76223ei {

    /* renamed from: $t */
    public final int f2689$t;
    public final Object A00;

    public LCY(Object obj, int i) {
        this.f2689$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76223ei
    public final void CXC(Set set) {
        switch (this.f2689$t) {
            case 0:
                if (set.contains("events_for_thread")) {
                    N3J n3j = (N3J) this.A00;
                    synchronized (n3j) {
                        N3J.A00(n3j.A01, n3j, n3j.A00);
                    }
                    return;
                }
                return;
            case 1:
                if (set.contains(AbstractC22351AkC.A00(152))) {
                    ShowMemberRequestsDataImplementation.A00((ShowMemberRequestsDataImplementation) this.A00);
                    return;
                }
                return;
            case 2:
                if (set.contains("in_thread_banners_list") || set.contains("pinned_messages_banners_list") || set.contains("gcu_countdown_banner")) {
                    LBl lBl = (LBl) this.A00;
                    if (lBl.A0C.isEmpty()) {
                        return;
                    }
                    LBl.A01(lBl.A04, lBl);
                    return;
                }
                return;
            case 3:
                if (set.contains("get_reactions_v2_details_range")) {
                    C45040LLi.A01((C45040LLi) this.A00);
                    return;
                }
                if (set.contains("get_reactions_v2_details")) {
                    C45040LLi c45040LLi = (C45040LLi) this.A00;
                    C46117Lql c46117Lql = c45040LLi.A06;
                    C45040LLi.A00(new C46117Lql(c46117Lql.A00, c46117Lql.A01, 1, c46117Lql.A03, c46117Lql.A02), c45040LLi);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
