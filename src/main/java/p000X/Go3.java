package p000X;

import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.List;

/* loaded from: classes7.dex */
public final class Go3 implements HQ7 {
    public HQ7 A00;

    @Override // p000X.HQ7
    public boolean Bxo(C32689FWt c32689FWt, GroupInviteLinkData groupInviteLinkData, ThreadSummary threadSummary, C51b c51b, EnumC28021Bz enumC28021Bz, User user, String str, int i, int i2) {
        C18O.A1N(c32689FWt, 1, enumC28021Bz);
        HQ7 hq7 = this.A00;
        return hq7 != null && hq7.Bxo(c32689FWt, groupInviteLinkData, threadSummary, c51b, enumC28021Bz, user, str, i, i2);
    }

    @Override // p000X.HQ7
    public void C6Y(ThreadSummary threadSummary) {
        HQ7 hq7 = this.A00;
        if (hq7 != null) {
            hq7.C6Y(threadSummary);
        }
    }

    @Override // p000X.HQ7
    public void CfR(EnumC28021Bz enumC28021Bz, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, List list, List list2) {
        C24750yX.A0G(enumC28021Bz, 10);
        HQ7 hq7 = this.A00;
        if (hq7 != null) {
            hq7.CfR(enumC28021Bz, str, str2, str3, str4, str5, str6, str7, str8, list, list2);
        }
    }
}
