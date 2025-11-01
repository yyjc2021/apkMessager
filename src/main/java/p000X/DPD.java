package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityNewBadgeStatus;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DPD implements InterfaceC30116E9c {
    public Context A00;
    public FbUserSession A01;
    public AnonymousClass289 A02;

    @Override // p000X.InterfaceC30116E9c
    public AnonymousClass289 Auy() {
        return this.A02;
    }

    @Override // p000X.InterfaceC30116E9c
    public /* bridge */ /* synthetic */ InterfaceC30046E6j B0F(C33901cz c33901cz, int i) {
        C24750yX.A0G(c33901cz, 1);
        Community community = (Community) c33901cz.A01(Community.class);
        if (community == null) {
            return null;
        }
        FbUserSession fbUserSession = this.A01;
        C124535tg c124535tg = (C124535tg) AbstractC29061Hl.A06(fbUserSession, 98634);
        String str = community.A0U;
        C24750yX.A0C(str);
        String str2 = ((FbUserSessionImpl) fbUserSession).A00;
        CommunityNewBadgeStatus communityNewBadgeStatusA02 = community.A02();
        C24750yX.A0C(communityNewBadgeStatusA02);
        if (!C124535tg.A00(c124535tg, communityNewBadgeStatusA02, str, str2)) {
            return null;
        }
        AnonymousClass289 anonymousClass289 = C23974BVp.A01;
        String strA0t = C18N.A0t(this.A00, 2132029066);
        C23974BVp c23974BVp = new C23974BVp();
        c23974BVp.A00 = strA0t;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23974BVp;
    }
}
