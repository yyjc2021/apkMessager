package com.facebook.messaging.invites.settingsurface;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.settings.surface.MessengerSettingActivity;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.io.Serializable;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22360AkL;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C1E6;
import p000X.C22554AnZ;
import p000X.C23619BFg;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28510Dc0;
import p000X.C2AA;
import p000X.C35961H8z;
import p000X.C41681s6;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.CJZ;

/* loaded from: classes6.dex */
public final class InviteFriendSettingActivity extends MessengerSettingActivity {
    public FbUserSession A00;
    public CJZ A01;
    public ListenableFuture A02;
    public final ExecutorService A04 = (ExecutorService) C272118f.A01(16421);
    public final C273418w A03 = AbstractC22354AkF.A0C();

    @Override // com.facebook.messaging.settings.surface.MessengerSettingActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String str;
        super.A31(bundle);
        setTitle(getString(2132024419));
        Context contextA00 = C41681s6.A00(AbstractC22352AkD.A0L(this));
        this.A00 = AbstractC22360AkL.A0J(this, this.A03);
        Serializable serializableExtra = getIntent().getSerializableExtra("invite_link_entry_point");
        C24750yX.A0K(serializableExtra, "null cannot be cast to non-null type com.facebook.messaging.users.username.view.UsernameFormatUtil.ShareInviteLinkEntryPoint");
        this.A01 = (CJZ) serializableExtra;
        A3F();
        CJZ cjz = this.A01;
        if (cjz == null) {
            str = "inviteEntryPoint";
        } else {
            int iOrdinal = cjz.ordinal();
            String str2 = iOrdinal != 2 ? iOrdinal != 1 ? "https://play.google.com/store/apps/details?id=com.facebook.orca&listing=msgr_contact_share_invite" : "https://play.google.com/store/apps/details?id=com.facebook.orca&listing=contact_invite_fb_promotion" : "https://play.google.com/store/apps/details?id=com.facebook.orca&listing=msgr_hare_invite_notification";
            FbUserSession fbUserSession = this.A00;
            str = "fbUserSession";
            if (fbUserSession != null) {
                String str3 = ((FbUserSessionImpl) fbUserSession).A00;
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("user_id", str3);
                String string = cjz.toString();
                C24750yX.A0G(string, 0);
                graphQlQueryParamSetA0U.A06(AbstractC76793hO.A00(1), string);
                graphQlQueryParamSetA0U.A06("platform_type", "android");
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C23619BFg.class, null, "RetrieveVietnamInviteUrl", null, "fbandroid", null, -535219678, 0, 1882794404L, 1882794404L, false, true));
                FbUserSession fbUserSession2 = this.A00;
                if (fbUserSession2 != null) {
                    SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession2, c84793wtA0F);
                    C28510Dc0 c28510Dc0 = new C28510Dc0((Function1) new C22554AnZ(this, 7), 9);
                    ExecutorService executorService = this.A04;
                    this.A02 = C2AA.A02(c28510Dc0, settableFutureA0T, executorService);
                    C1E6.A0E(new C35961H8z(contextA00, BH4(), this, str2, 1), this.A02, executorService);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(-1723288415);
        super.onDestroy();
        AbstractC22356AkH.A1W(this.A02);
        this.A02 = null;
        C0DX.A07(-1581498267, iA00);
    }
}
