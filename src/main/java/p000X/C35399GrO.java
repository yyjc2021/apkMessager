package p000X;

import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;

/* renamed from: X.GrO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35399GrO implements HR5 {
    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKi(PlatformSearchUserData platformSearchUserData, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKk(ThreadSummary threadSummary, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        C24750yX.A0G(threadSummary, 0);
        if (c30246EEu == null) {
            return null;
        }
        C51b c51b = c30246EEu.A08;
        C24750yX.A0B(c51b);
        EL0 el0 = EL0.A0a;
        DataSourceIdentifier dataSourceIdentifier = c30246EEu.A07;
        C24750yX.A0B(dataSourceIdentifier);
        return new F2q(c30246EEu.A03, threadSummary, dataSourceIdentifier, c51b, el0);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKl(G3O g3o, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKm(C31757Es4 c31757Es4, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKq(MessageSearchMessageModel messageSearchMessageModel, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKs(MessageSearchThreadModel messageSearchThreadModel, Object obj) {
        return null;
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DKx(User user, Object obj) {
        C30246EEu c30246EEu = (C30246EEu) obj;
        C24750yX.A0G(user, 0);
        if (c30246EEu == null) {
            return null;
        }
        C51b c51b = c30246EEu.A08;
        C24750yX.A0B(c51b);
        EL0 el0 = EL0.A0l;
        DataSourceIdentifier dataSourceIdentifier = c30246EEu.A07;
        C24750yX.A0B(dataSourceIdentifier);
        return new F2s(c30246EEu.A03, dataSourceIdentifier, c51b, el0, user);
    }

    @Override // p000X.HR5
    public /* bridge */ /* synthetic */ Object DL7(C32731FaG c32731FaG) {
        return null;
    }
}
