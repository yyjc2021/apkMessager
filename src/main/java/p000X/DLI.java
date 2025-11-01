package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.messaging.communitymessaging.notify.analytics.CommunityMessagingNotificationsLoggerModel;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes6.dex */
public final class DLI implements E7T {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ Context A03;
    public final /* synthetic */ Intent A04;
    public final /* synthetic */ ViewGroup A05;
    public final /* synthetic */ C0X0 A06;
    public final /* synthetic */ FbUserSession A07;
    public final /* synthetic */ E9L A08;
    public final /* synthetic */ DB8 A09;
    public final /* synthetic */ boolean A0A;

    public DLI(Context context, Intent intent, ViewGroup viewGroup, C0X0 c0x0, FbUserSession fbUserSession, E9L e9l, DB8 db8, long j, long j2, long j3, boolean z) {
        this.A09 = db8;
        this.A07 = fbUserSession;
        this.A03 = context;
        this.A05 = viewGroup;
        this.A06 = c0x0;
        this.A08 = e9l;
        this.A04 = intent;
        this.A02 = j;
        this.A01 = j2;
        this.A0A = z;
        this.A00 = j3;
    }

    @Override // p000X.E7T
    public void CQG(Community community) {
        String queryParameter;
        if (community == null) {
            AbstractC272018e.A05(163933);
            FbUserSession fbUserSession = this.A07;
            D0A.A00(this.A03, this.A06, Pj8.A0u, fbUserSession, null, CommunityMessagingJoinFlowEntrypoint.A08, null, C29814Dyv.A00).A05(fbUserSession, String.valueOf(this.A01), String.valueOf(this.A02));
            return;
        }
        DB8 db8 = this.A09;
        FbUserSession fbUserSession2 = this.A07;
        boolean z = community.A0a;
        Context context = this.A03;
        ViewGroup viewGroup = this.A05;
        C0X0 c0x0 = this.A06;
        E9L e9l = this.A08;
        if (DB8.A07(viewGroup, db8, z) || !C0A8.A01(c0x0)) {
            return;
        }
        C24750yX.A0C(community.A0W);
        Intent intent = this.A04;
        Uri data = intent.getData();
        String queryParameter2 = data != null ? data.getQueryParameter("parent_surface") : null;
        Uri data2 = intent.getData();
        DB8.A03(context, fbUserSession2, e9l, db8, community, queryParameter2, data2 != null ? data2.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE) : null, false);
        long j = this.A02;
        long j2 = this.A01;
        CommunityMessagingLoggerModel communityMessagingLoggerModel = (CommunityMessagingLoggerModel) intent.getParcelableExtra("logger");
        if (communityMessagingLoggerModel == null) {
            communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, String.valueOf(j2), String.valueOf(j), null, null, null, "messenger", null, null, null, null);
        }
        InterfaceC76673fl interfaceC76673fl = db8.A01.A00.A00;
        ((C22724AqU) AbstractC272018e.A09(interfaceC76673fl, 83048)).A03(communityMessagingLoggerModel);
        CommunityMessagingNotificationsLoggerModel communityMessagingNotificationsLoggerModel = (CommunityMessagingNotificationsLoggerModel) intent.getParcelableExtra("notifications_logger_model");
        if (communityMessagingNotificationsLoggerModel != null) {
            C5JW.A00((C5JW) AbstractC272018e.A09(interfaceC76673fl, 83072), communityMessagingNotificationsLoggerModel);
        }
        Uri data3 = intent.getData();
        String queryParameter3 = data3 != null ? data3.getQueryParameter("parent_surface") : null;
        if (C24750yX.areEqual(queryParameter3, "admin_nux_gc_interstitial") && community.A01 > 0) {
            Uri data4 = intent.getData();
            int chatPrivacy = (data4 == null || (queryParameter = data4.getQueryParameter("type")) == null) ? CommunityChannelPrivacyType.PUBLIC.getChatPrivacy() : Integer.parseInt(queryParameter);
            Uri data5 = intent.getData();
            DB8.A01(context, intent, viewGroup, fbUserSession2, db8, data5 != null ? data5.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE) : null, queryParameter3, chatPrivacy, j, j2, this.A0A);
        }
        long j3 = this.A00;
        if (j3 > 0) {
            ((C21081A4q) C272118f.A01(67852)).A03(context, C0RG.A0C, j3);
        }
    }
}
