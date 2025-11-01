package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityNewBadgeStatus;

/* renamed from: X.5tg */
/* loaded from: classes4.dex */
public final class C124535tg {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public static final boolean A00(C124535tg c124535tg, CommunityNewBadgeStatus communityNewBadgeStatus, String str, String str2) {
        C24750yX.A0G(str, 0);
        CommunityNewBadgeStatus communityNewBadgeStatus2 = CommunityNewBadgeStatus.A04;
        C52712Wn c52712Wn = (C52712Wn) c124535tg.A01.A00.get();
        return communityNewBadgeStatus == communityNewBadgeStatus2 ? c52712Wn.A00(59, Long.parseLong(str)) : c52712Wn.A00(44, Long.parseLong(str)) && !((C7ZV) C273418w.A0D(c124535tg.A02)).A01(str, str2);
    }
}
