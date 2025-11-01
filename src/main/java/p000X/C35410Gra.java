package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;

/* renamed from: X.Gra, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35410Gra implements HR2 {
    public static final C35410Gra A00 = new C35410Gra();

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) {
        C24750yX.A0G(platformSearchUserData, 0);
        return platformSearchUserData.A05;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        ThreadKey threadKey = threadSummary.A0i;
        return threadKey.A19() ? String.valueOf(threadSummary.A1Y) : C18O.A0g(threadKey);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        C24750yX.A0G(messageSearchMessageModel, 0);
        return messageSearchMessageModel.A0F;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        C24750yX.A0G(messageSearchThreadModel, 0);
        return C18O.A0g(messageSearchThreadModel.A02.A0i);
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
