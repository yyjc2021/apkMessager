package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class GBE {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C1ZI A06;
    public final Context A07;

    public GBE() {
        Context contextA00 = FbInjector.A00();
        this.A07 = contextA00;
        C24750yX.A0C(contextA00);
        this.A05 = C273318u.A01(contextA00, 100503);
        this.A04 = C273318u.A00(83052);
        this.A01 = C273518x.A00(82986);
        this.A03 = C273518x.A00(32937);
        this.A00 = C273518x.A00(49732);
        this.A02 = C273318u.A01(contextA00, 100516);
        this.A06 = AbstractC93764aE.A0M();
    }

    public void A00(Context context, Intent intent, Bundle bundle, FbUserSession fbUserSession, CommunityMessagingNotification communityMessagingNotification, String str, List list, int i) {
        AbstractC22360AkL.A1O(str, intent);
        if (((GRf) C273418w.A0D(this.A05)).A06(communityMessagingNotification.A04())) {
            return;
        }
        C27757D2s c27757D2s = (C27757D2s) C273418w.A0D(this.A04);
        GBN gbn = new GBN(context, intent, bundle, fbUserSession, communityMessagingNotification, this, str, list, i);
        int iOrdinal = ((MessagingNotification) communityMessagingNotification).A02.ordinal();
        if (iOrdinal != 51 && iOrdinal != 52 && iOrdinal != 57 && iOrdinal != 71 && iOrdinal != 76) {
            gbn.A00(false, "not_suppressed");
            return;
        }
        C03G c03g = new C03G();
        c03g.element = "not_suppressed";
        C0BN c0bn = new C0BN();
        ThreadKey threadKeyA04 = communityMessagingNotification.A04();
        if (threadKeyA04 == null) {
            C27757D2s.A00(communityMessagingNotification, c27757D2s, gbn, "not_suppressed", c0bn.element);
        } else {
            C273418w.A07(c27757D2s.A00).A06(new HFS(fbUserSession, communityMessagingNotification, c27757D2s, gbn, AbstractC22359AkK.A0Z(), threadKeyA04, c0bn, c03g));
        }
    }
}
