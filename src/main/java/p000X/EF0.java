package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;

/* loaded from: classes7.dex */
public final class EF0 implements HR2 {
    public static final EF0 A00 = new EF0();

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) {
        C24750yX.A0G(platformSearchUserData, 0);
        return platformSearchUserData.A05;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        return threadKeyA0b.A19() ? String.valueOf(threadSummary.A1Y) : C18O.A0g(threadKeyA0b);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        C24750yX.A0G(messageSearchMessageModel, 0);
        String str = messageSearchMessageModel.A0F;
        C24750yX.A0C(str);
        return str;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        C24750yX.A0G(messageSearchThreadModel, 0);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(messageSearchThreadModel.A02);
        return String.valueOf(threadKeyA0b.A15() ? threadKeyA0b.A01 : threadKeyA0b.A0w());
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKv(C32998Fgy c32998Fgy) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKw(User user) {
        C24750yX.A0G(user, 0);
        return ECF.A1H(user);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DL6() {
        return null;
    }
}
