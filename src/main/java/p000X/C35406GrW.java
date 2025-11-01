package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;

/* renamed from: X.GrW, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35406GrW implements HR2 {
    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) {
        C24750yX.A0G(platformSearchUserData, 0);
        return platformSearchUserData.A05;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        String string;
        C24750yX.A0G(threadSummary, 0);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (!threadKeyA0b.A15()) {
            return threadKeyA0b.A19() ? String.valueOf(threadSummary.A1Y) : C18O.A0g(threadKeyA0b);
        }
        Long l = threadSummary.A1Y;
        return (l == null || (string = l.toString()) == null) ? AbstractC93734aB.A14(threadKeyA0b) : string;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        C24750yX.A0G(messageSearchMessageModel, 0);
        return messageSearchMessageModel.A09;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        C24750yX.A0G(messageSearchThreadModel, 0);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(messageSearchThreadModel.A02);
        return AbstractC10760Rg.A0Z("message_multiple:", String.valueOf(threadKeyA0b.A15() ? threadKeyA0b.A01 : threadKeyA0b.A0w()));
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
