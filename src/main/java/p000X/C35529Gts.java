package p000X;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channellist.communityinviteentrypoint.CommunityInviteEntrypointImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;

/* renamed from: X.Gts, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35529Gts implements E8E {
    public final /* synthetic */ C273418w A00;
    public final /* synthetic */ CommunityInviteEntrypointImplementation A01;
    public final /* synthetic */ String A02;

    public C35529Gts(C273418w c273418w, CommunityInviteEntrypointImplementation communityInviteEntrypointImplementation, String str) {
        this.A01 = communityInviteEntrypointImplementation;
        this.A02 = str;
        this.A00 = c273418w;
    }

    @Override // p000X.E8E
    public final boolean CAQ(View view) {
        C24750yX.A0G(view, 0);
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A00);
        CommunityInviteEntrypointImplementation communityInviteEntrypointImplementation = this.A01;
        FbUserSession fbUserSession = communityInviteEntrypointImplementation.A01;
        InterfaceC875145m interfaceC875145m = communityInviteEntrypointImplementation.A02;
        ThreadKey threadKey = communityInviteEntrypointImplementation.A04;
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ParcelableSecondaryData parcelableSecondaryData = communityInviteEntrypointImplementation.A05;
        Parcelable parcelableA01 = ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
        if (parcelableA01 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String str = ((CommunityExtraData) parcelableA01).A07;
        String str2 = this.A02;
        CLR clr = CLR.A04;
        Pj8 pj8 = Pj8.A0u;
        DAA.A03(fbUserSession, interfaceC875145m, clr, threadKey, str, str2);
        c0m4A0I.get();
        Context context = communityInviteEntrypointImplementation.A00;
        String strA0g = C18O.A0g(threadKey);
        Parcelable parcelableA012 = ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
        if (parcelableA012 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        DAA.A01(context, pj8, fbUserSession, threadKey, strA0g, ((CommunityExtraData) parcelableA012).A07, str2, "messenger", "channel_list", AbstractC76793hO.A00(73), AbstractC22351AkC.A00(183));
        return true;
    }
}
