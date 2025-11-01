package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GrX, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35407GrX implements HR2 {
    public final C0M4 A00;

    public C35407GrX(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 49244);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) {
        C24750yX.A0G(platformSearchUserData, 0);
        return AbstractC93734aB.A0y(platformSearchUserData.A05);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        ImmutableList immutableListA00 = C1072752b.A00(ECF.A0f(this.A00), threadSummary, threadSummary.A1B.size() > 1);
        C24750yX.A0C(immutableListA00);
        return immutableListA00;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        C24750yX.A0G(messageSearchMessageModel, 0);
        ImmutableList immutableListA00 = C1072752b.A00(ECF.A0f(this.A00), messageSearchMessageModel.A01, true);
        C24750yX.A0C(immutableListA00);
        return immutableListA00;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        C24750yX.A0G(messageSearchThreadModel, 0);
        ImmutableList immutableListA00 = C1072752b.A00(ECF.A0f(this.A00), messageSearchThreadModel.A02, true);
        C24750yX.A0C(immutableListA00);
        return immutableListA00;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKv(C32998Fgy c32998Fgy) {
        return null;
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKw(User user) {
        C24750yX.A0G(user, 0);
        return AbstractC93734aB.A0y(user.A17);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DL6() {
        return null;
    }
}
