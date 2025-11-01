package p000X;

import android.content.Intent;
import android.view.View;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.channellist.communityinfoentrypoint.CommunityInfoEntrypointImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes7.dex */
public final class ENE implements E8E {
    public final /* synthetic */ long A00;
    public final /* synthetic */ CommunityInfoEntrypointImplementation A01;

    public ENE(CommunityInfoEntrypointImplementation communityInfoEntrypointImplementation, long j) {
        this.A01 = communityInfoEntrypointImplementation;
        this.A00 = j;
    }

    @Override // p000X.E8E
    public final boolean CAQ(View view) {
        C24750yX.A0G(view, 0);
        CommunityInfoEntrypointImplementation communityInfoEntrypointImplementation = this.A01;
        C22724AqU c22724AqUA0S = AbstractC22357AkI.A0S(communityInfoEntrypointImplementation.A03);
        long j = this.A00;
        c22724AqUA0S.A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j), null, null, null, "community_settings_button", "channel_list", "render_community_settings", "messenger", null, null));
        Intent intentA00 = ((G6x) AbstractC272018e.A05(69331)).A00(communityInfoEntrypointImplementation.A00, ThreadKey.A09(j), communityInfoEntrypointImplementation.A04, null, null, 0, false);
        AbstractC10740Re abstractC10740Re = communityInfoEntrypointImplementation.A01;
        if (abstractC10740Re == null) {
            return true;
        }
        abstractC10740Re.A01(intentA00);
        return true;
    }
}
