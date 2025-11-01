package com.facebook.messaging.graph.plugins.sharecontact.xmactahandler.viewprofilectahandler;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import p000X.AbstractC165627oS;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C34410GQa;
import p000X.InterfaceC21952AdB;

/* loaded from: classes5.dex */
public final class ShareContactViewProfileCtaHandler {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public InterfaceC21952AdB A07;

    public static final void A00(FbUserSession fbUserSession, ShareContactViewProfileCtaHandler shareContactViewProfileCtaHandler, User user) {
        Context context = shareContactViewProfileCtaHandler.A00;
        C273418w c273418wA00 = C27791Ba.A00(context, 100121);
        FragmentActivity fragmentActivityA0K = AbstractC165627oS.A0K(context);
        if (fragmentActivityA0K != null) {
            ((C34410GQa) C273418w.A0D(c273418wA00)).A04(fragmentActivityA0K.BH4(), fbUserSession, user, new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "share_contact_xma_view_profile", "button", true));
        }
    }
}
