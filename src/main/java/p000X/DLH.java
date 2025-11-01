package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes6.dex */
public final class DLH implements E7T {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ Context A02;
    public final /* synthetic */ Intent A03;
    public final /* synthetic */ ViewGroup A04;
    public final /* synthetic */ C0X0 A05;
    public final /* synthetic */ FbUserSession A06;
    public final /* synthetic */ E9L A07;
    public final /* synthetic */ DB8 A08;
    public final /* synthetic */ boolean A09;

    public DLH(Context context, Intent intent, ViewGroup viewGroup, C0X0 c0x0, FbUserSession fbUserSession, E9L e9l, DB8 db8, long j, long j2, boolean z) {
        this.A08 = db8;
        this.A06 = fbUserSession;
        this.A02 = context;
        this.A04 = viewGroup;
        this.A05 = c0x0;
        this.A07 = e9l;
        this.A03 = intent;
        this.A01 = j;
        this.A00 = j2;
        this.A09 = z;
    }

    @Override // p000X.E7T
    public void CQG(Community community) {
        String queryParameter;
        if (community != null) {
            DB8 db8 = this.A08;
            FbUserSession fbUserSession = this.A06;
            Context context = this.A02;
            ViewGroup viewGroup = this.A04;
            E9L e9l = this.A07;
            Intent intent = this.A03;
            long j = this.A01;
            long j2 = this.A00;
            boolean z = this.A09;
            if (DB8.A07(viewGroup, db8, community.A0a)) {
                return;
            }
            Uri data = intent.getData();
            String queryParameter2 = data != null ? data.getQueryParameter("parent_surface") : null;
            if (!C24750yX.areEqual(queryParameter2, "admin_autocreate_chat_interstitial")) {
                C24750yX.A0C(community.A0W);
                DB8.A03(context, fbUserSession, e9l, db8, community, null, null, false);
            }
            Uri data2 = intent.getData();
            int chatPrivacy = (data2 == null || (queryParameter = data2.getQueryParameter("type")) == null) ? CommunityChannelPrivacyType.PUBLIC.getChatPrivacy() : Integer.parseInt(queryParameter);
            Uri data3 = intent.getData();
            DB8.A01(context, intent, viewGroup, fbUserSession, db8, data3 != null ? data3.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE) : null, queryParameter2, chatPrivacy, j, j2, z);
        }
    }
}
