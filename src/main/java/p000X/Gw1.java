package p000X;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.mdotme.model.PlatformRefParams;
import com.facebook.messaging.games.model.InstantGameChannel;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;

/* loaded from: classes7.dex */
public final class Gw1 implements S2B {
    public C28066DKl A00;
    public C6ZG A01;

    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    @Override // p000X.S2B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        CallToAction callToAction;
        AbstractC38141kx abstractC38141kxA0G;
        C77873ja c77873ja;
        GJL gjl;
        User user;
        ImmutableList<String> immutableList;
        C6ZG c6zg = this.A01;
        if (c6zg != null) {
            C28066DKl c28066DKl = this.A00;
            if (c28066DKl == null || (callToAction = c28066DKl.A00) == null) {
                C6SR c6sr = c6zg.A00;
                C6SR.A0Z(c6sr);
                c6sr.A1c();
                c6sr.A0a.A1h();
                return;
            }
            C6SR c6sr2 = c6zg.A00;
            ImmutableSet immutableSet = C6SR.A4C;
            C6XK c6xk = c6sr2.A1G;
            FbUserSession fbUserSession = c6sr2.A0F;
            AnonymousClass066.A00(fbUserSession);
            PlatformRefParams platformRefParams = c6xk.A00;
            NavigationTrigger navigationTrigger = c6xk.A02;
            if (platformRefParams == null) {
                try {
                    C37991kY c37991kYA00 = C37991kY.A00();
                    AnonymousClass066.A00(navigationTrigger);
                    C2L6 c2l6 = (C2L6) c37991kYA00.A0F(navigationTrigger.A05);
                    if (c2l6 != null && (abstractC38141kxA0G = c2l6.A0G("st")) != null && ("MESSENGER_DISCOVERY_BOTS".equalsIgnoreCase(abstractC38141kxA0G.A0L()) || "WORKCHAT_DISCOVERY_BOTS".equalsIgnoreCase(abstractC38141kxA0G.A0L()))) {
                        c77873ja = new C77873ja(callToAction);
                        platformRefParams = new PlatformRefParams(null, "DISCOVER_TAB");
                    }
                } catch (Exception e) {
                    AbstractC19000nL.A04("ThreadViewMessagesFragmentNullStateCallToActionController", "Failed to parse navigation trigger base tag", e);
                }
                gjl = new GJL();
                gjl.A06 = c6xk.A01;
                gjl.A01 = c6xk.A07;
                gjl.A08 = c6xk.A02;
                gjl.A03 = EnumC32459FLb.A0V;
                gjl.A04 = new C35012Gj4(c6xk);
                user = c6xk.A04;
                if (user != null && user.A0Z != null) {
                    Bundle bundleA0G = C18N.A0G();
                    InstantGameChannel instantGameChannel = c6xk.A04.A0Z;
                    bundleA0G.putBoolean("instant_game_bot_welcome_page", true);
                    immutableList = instantGameChannel.permissionList;
                    if (immutableList != null) {
                        bundleA0G.putStringArrayList("instant_games_permission_list", AnonymousClass001.A0v(immutableList));
                    }
                    bundleA0G.putString("cta_text", callToAction.A00());
                    gjl.A00 = bundleA0G;
                }
                ((C34411GQb) C28231Dh.A01(c6xk.A06, 101205)).A03(fbUserSession, new CallToActionContextParams(gjl), callToAction);
                if (c6xk.A04 != null) {
                    c6xk.A09.get();
                    D36.A00(fbUserSession, c6xk.A04.A17);
                }
                ((C6HS) c6xk.A08.get()).A05(fbUserSession, c6xk.A01, c6xk.A04, c6xk.A05, null, true);
            }
            c77873ja = new C77873ja(callToAction);
            c77873ja.A09 = platformRefParams;
            callToAction = new CallToAction(c77873ja);
            gjl = new GJL();
            gjl.A06 = c6xk.A01;
            gjl.A01 = c6xk.A07;
            gjl.A08 = c6xk.A02;
            gjl.A03 = EnumC32459FLb.A0V;
            gjl.A04 = new C35012Gj4(c6xk);
            user = c6xk.A04;
            if (user != null) {
                Bundle bundleA0G2 = C18N.A0G();
                InstantGameChannel instantGameChannel2 = c6xk.A04.A0Z;
                bundleA0G2.putBoolean("instant_game_bot_welcome_page", true);
                immutableList = instantGameChannel2.permissionList;
                if (immutableList != null) {
                }
                bundleA0G2.putString("cta_text", callToAction.A00());
                gjl.A00 = bundleA0G2;
            }
            ((C34411GQb) C28231Dh.A01(c6xk.A06, 101205)).A03(fbUserSession, new CallToActionContextParams(gjl), callToAction);
            if (c6xk.A04 != null) {
            }
            ((C6HS) c6xk.A08.get()).A05(fbUserSession, c6xk.A01, c6xk.A04, c6xk.A05, null, true);
        }
    }
}
