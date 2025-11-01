package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Map;

/* loaded from: classes6.dex */
public final class DLJ implements E7T {
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ long A03;
    public final /* synthetic */ Context A04;
    public final /* synthetic */ Intent A05;
    public final /* synthetic */ ViewGroup A06;
    public final /* synthetic */ C0X0 A07;
    public final /* synthetic */ FbUserSession A08;
    public final /* synthetic */ E9L A09;
    public final /* synthetic */ DB8 A0A;
    public final /* synthetic */ ThreadKey A0B;
    public final /* synthetic */ String A0C;

    public DLJ(Context context, Intent intent, ViewGroup viewGroup, C0X0 c0x0, FbUserSession fbUserSession, E9L e9l, DB8 db8, ThreadKey threadKey, String str, int i, int i2, long j, long j2) {
        this.A0A = db8;
        this.A08 = fbUserSession;
        this.A05 = intent;
        this.A03 = j;
        this.A02 = j2;
        this.A04 = context;
        this.A06 = viewGroup;
        this.A07 = c0x0;
        this.A09 = e9l;
        this.A00 = i;
        this.A0B = threadKey;
        this.A0C = str;
        this.A01 = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00e4  */
    @Override // p000X.E7T
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CQG(Community community) {
        if (community == null) {
            DB8 db8 = this.A0A;
            AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C272118f.A01(67199);
            AbstractC63092tJ abstractC63092tJ2 = (AbstractC63092tJ) C272118f.A01(67200);
            abstractC63092tJ.A0G("community_not_found");
            abstractC63092tJ2.A0G("community_not_found");
            FbUserSession fbUserSession = this.A08;
            DB8.A06(this.A05, db8, "community_not_found");
            ((D8z) C273418w.A0D(db8.A02)).A02(this.A04, fbUserSession, String.valueOf(this.A03), String.valueOf(this.A02));
            return;
        }
        DB8 db82 = this.A0A;
        FbUserSession fbUserSession2 = this.A08;
        Context context = this.A04;
        ViewGroup viewGroup = this.A06;
        C0X0 c0x0 = this.A07;
        E9L e9l = this.A09;
        Intent intent = this.A05;
        int i = this.A00;
        ThreadKey threadKey = this.A0B;
        long j = this.A03;
        long j2 = this.A02;
        String str = this.A0C;
        int i2 = this.A01;
        if (DB8.A07(viewGroup, db82, community.A0a) || !C0A8.A01(c0x0)) {
            return;
        }
        Uri data = intent.getData();
        String queryParameter = data != null ? data.getQueryParameter("parent_surface") : null;
        boolean zA1R = AbstractC93754aD.A1R(i);
        if (C24750yX.areEqual(queryParameter, "admin_autocreate_chat_interstitial")) {
            if (zA1R) {
            }
        } else if (zA1R) {
            e9l.D9f(AbstractC26426CdH.A00(context, fbUserSession2));
        } else if (!intent.getBooleanExtra(ECE.A00(86), false)) {
            C24750yX.A0C(community.A0W);
            DB8.A03(context, fbUserSession2, e9l, db82, community, null, null, true);
            CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) intent.getParcelableExtra("notifications_logger_model");
            if (communityMessagingNotificationsLoggerModel != null) {
                C5JW c5jw = (C5JW) AbstractC93744aC.A0f(db82.A01, 83072);
                Long l = communityMessagingNotificationsLoggerModel.A04;
                Long l2 = communityMessagingNotificationsLoggerModel.A05;
                Long l3 = communityMessagingNotificationsLoggerModel.A07;
                String str2 = communityMessagingNotificationsLoggerModel.A0B;
                String str3 = communityMessagingNotificationsLoggerModel.A0C;
                String str4 = communityMessagingNotificationsLoggerModel.A08;
                String str5 = communityMessagingNotificationsLoggerModel.A0A;
                Long l4 = communityMessagingNotificationsLoggerModel.A06;
                Map map = communityMessagingNotificationsLoggerModel.A00;
                C5JW.A00(c5jw, new CommunityMessagingNotificationsLoggerModel(CNC.TAP, CNX.MESSENGER, null, l, l3, l2, l4, AbstractC93724aA.A00(1057), "notification", str2, str4, str3, str5, map));
            }
        }
        DB8.A02(context, intent, c0x0, fbUserSession2, e9l, db82, AbstractC181028fT.A00(Integer.valueOf(community.A05)), threadKey, str, i2, j, j2);
    }
}
