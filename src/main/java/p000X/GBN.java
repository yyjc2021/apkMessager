package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import java.util.List;

/* loaded from: classes7.dex */
public final class GBN {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ Intent A02;
    public final /* synthetic */ Bundle A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ CommunityMessagingNotification A05;
    public final /* synthetic */ GBE A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ List A08;

    public GBN(Context context, Intent intent, Bundle bundle, FbUserSession fbUserSession, CommunityMessagingNotification communityMessagingNotification, GBE gbe, String str, List list, int i) {
        this.A00 = i;
        this.A05 = communityMessagingNotification;
        this.A06 = gbe;
        this.A01 = context;
        this.A07 = str;
        this.A02 = intent;
        this.A03 = bundle;
        this.A08 = list;
        this.A04 = fbUserSession;
    }

    public void A00(boolean z, String str) {
        C24750yX.A0G(str, 1);
        if (z) {
            return;
        }
        GBE gbe = this.A06;
        Context context = this.A01;
        CommunityMessagingNotification communityMessagingNotification = this.A05;
        int i = this.A00;
        String str2 = this.A07;
        Intent intent = this.A02;
        Bundle bundle = this.A03;
        List list = this.A08;
        FbUserSession fbUserSession = this.A04;
        HKI hki = new HKI(gbe, fbUserSession, context, communityMessagingNotification, intent, bundle, list, str2, i, 1);
        String strA09 = communityMessagingNotification.A09();
        if (strA09 == null) {
            hki.invoke(null);
            return;
        }
        C126595xf c126595xf = new C126595xf(fbUserSession, AbstractC93744aC.A0K(gbe.A01), communityMessagingNotification, new GoF(context, gbe, hki), gbe.A06);
        ((C126605xg) C273418w.A0D(gbe.A00)).A00(fbUserSession, c126595xf);
        ((C876846i) C273418w.A0D(gbe.A03)).A0A(c126595xf, strA09);
    }
}
