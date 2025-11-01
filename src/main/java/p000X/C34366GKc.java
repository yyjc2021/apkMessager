package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mobileconfig.init.MobileConfigSessionlessInit;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.GKc */
/* loaded from: classes7.dex */
public final class C34366GKc {
    public static final void A00(Context context, FbUserSession fbUserSession, C26795Cjg c26795Cjg, ThreadKey threadKey, C35454GsY c35454GsY, String str, String str2, long j, boolean z, boolean z2) {
        String strA00;
        C51R c51r;
        Uri uri;
        A6P a6p = (A6P) AbstractC165627oS.A12(context, 69572);
        C5QQ c5qq = (C5QQ) AbstractC29061Hl.A06(fbUserSession, 49653);
        Message messageA0J = a6p.A0J(fbUserSession, threadKey, str);
        boolean zA0c = ThreadKey.A0c(threadKey);
        if (zA0c && (uri = c35454GsY.A00) != null) {
            C5QF c5qfA0k = ECF.A0k(messageA0J);
            String strValueOf = String.valueOf(uri);
            String str3 = c35454GsY.A04;
            c5qfA0k.A0S = GF5.A00(null, null, new SendTamXMAMessageParams(null, null, null, null, "none", str2, null, null, null, strValueOf, str3, c35454GsY.A03, str3, null, null, null, null, null, null, null, null, 0, MobileConfigSessionlessInit.SYNC_UPDATE_WAIT_TIME_MS, false));
            messageA0J = AbstractC93734aB.A0g(c5qfA0k);
        }
        if (z) {
            strA00 = AbstractC93724aA.A00(1056);
            c51r = C51R.A0j;
        } else {
            strA00 = "community_invite";
            c51r = C51R.A0l;
        }
        NavigationTrigger navigationTriggerA00 = NavigationTrigger.A00(c51r, strA00);
        C24750yX.A0F(navigationTriggerA00);
        C1E6.A0E(new H8X(fbUserSession, AbstractC22354AkF.A0S(), c26795Cjg, threadKey, zA0c ? "encrypted" : "open", z ? "chat" : "community", j), c5qq.A0O(z2 ? C5QV.A07 : C5QV.A08, messageA0J, navigationTriggerA00, "community_messaging_invite"), AbstractC22358AkJ.A10());
    }

    public void A01(Context context, FbUserSession fbUserSession, C26795Cjg c26795Cjg, C35454GsY c35454GsY, String str, String str2, List list, long j, boolean z, boolean z2, boolean z3) {
        String str3 = str2;
        C24750yX.A0G(str, 3);
        String strA00 = GSl.A00(Pj8.A04, str3);
        if (strA00 != null) {
            str3 = strA00;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ThreadKey threadKey = (ThreadKey) it.next();
            String strA0b = str;
            if (!z2) {
                strA0b = AbstractC10760Rg.A0b(str, str3, ' ');
            }
            A00(context, fbUserSession, c26795Cjg, threadKey, c35454GsY, strA0b, str3, j, z, z3);
        }
    }

    public void A02(Context context, FbUserSession fbUserSession, C35454GsY c35454GsY, String str, String str2, List list, long j, boolean z) {
        C112695Px c112695Px = (C112695Px) AbstractC272018e.A07(context, 82912);
        Executor executorA10 = AbstractC22358AkJ.A10();
        String strA00 = GSl.A00(Pj8.A03, str2);
        if (strA00 == null) {
            strA00 = str2;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1E6.A0E(new C35941H8f(context, fbUserSession, this, c35454GsY, str, strA00, j, z), c112695Px.A04(fbUserSession, (User) it.next(), false), executorA10);
        }
    }
}
