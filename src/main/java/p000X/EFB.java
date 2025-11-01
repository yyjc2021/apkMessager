package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.MessageSearchMessageModel;
import com.facebook.messaging.search.lists.model.MessageSearchThreadModel;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EFB implements HR2 {
    public final C0M4 A00;

    public EFB(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A00 = AbstractC29061Hl.A00(context, fbUserSession, 49244);
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKh(PlatformSearchUserData platformSearchUserData) {
        return C18N.A0g();
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKj(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        return Boolean.valueOf(ECF.A0f(this.A00).A04(threadSummary));
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKp(MessageSearchMessageModel messageSearchMessageModel) {
        return C18N.A0g();
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKr(MessageSearchThreadModel messageSearchThreadModel) {
        return C18N.A0g();
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKv(C32998Fgy c32998Fgy) {
        return C18N.A0g();
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DKw(User user) {
        C24750yX.A0G(user, 0);
        return Boolean.valueOf(ECF.A0f(this.A00).A05(ImmutableList.m411of((Object) user)));
    }

    @Override // p000X.HR2
    public /* bridge */ /* synthetic */ Object DL6() {
        return C18N.A0g();
    }
}
