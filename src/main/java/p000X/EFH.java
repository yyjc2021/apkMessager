package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* loaded from: classes7.dex */
public final class EFH implements HR2 {
    public final C273418w A00 = C273318u.A00(99236);

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKv(C32998Fgy c32998Fgy) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKw(User user) {
        C24750yX.A0G(user, 0);
        EFI efi = (EFI) C273418w.A0D(this.A00);
        UserKey userKey = user.A0n;
        C24750yX.A0C(userKey);
        return efi.A00(userKey);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DL6() {
        return null;
    }
}
