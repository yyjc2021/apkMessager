package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class GC4 {
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public final void A00(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, C60U c60u, InterfaceC141096ir interfaceC141096ir, C134296Sd c134296Sd, int i, boolean z) {
        C0NH c0nhA06;
        String strA0Z;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22363AkO.A1U(context, interfaceC875145m, c134296Sd, interfaceC141096ir);
        C24750yX.A0G(c60u, 6);
        if (threadKey != null) {
            ThreadSummary threadSummary = c60u.A03;
            User user = c60u.A05;
            if (threadSummary == null || (!ThreadKey.A0m(threadKey) && !ThreadKey.A0o(threadKey) && !ThreadKey.A0a(threadKey) && !ThreadKey.A0v(threadKey) && !ThreadKey.A0b(threadKey))) {
                if (user == null) {
                    c0nhA06 = C273418w.A06(this.A00);
                    strA0Z = "Trying to open thread settings with a null stored user";
                } else {
                    UserKey userKey = user.A0n;
                    UserKey userKeyA0P = ThreadKey.A0q(threadKey) ? AbstractC93744aC.A0P(threadKey.A02) : null;
                    if (!C24750yX.areEqual(userKey, userKeyA0P)) {
                        c0nhA06 = C273418w.A06(this.A00);
                        C24750yX.A0F(userKey);
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Stored user does not match other user in thread.");
                        sbA0k.append(" Thread key is ");
                        sbA0k.append(threadKey);
                        sbA0k.append(". Stored user is ");
                        sbA0k.append(userKey);
                        strA0Z = AnonymousClass001.A0Z(userKeyA0P, ". Other user is ", sbA0k);
                    }
                }
            }
            HO2 ho2A14 = !AbstractC31971Xk.A00(context) ? AbstractC22355AkG.A0H(477).A14(context, fbUserSession, new C35535Gty(c134296Sd, 4)) : AbstractC22355AkG.A0H(684).A13(fbUserSession, interfaceC875145m);
            C24750yX.A0F(ho2A14);
            ho2A14.DAf(threadKey, i, z);
            interfaceC141096ir.AGP();
            return;
        }
        c0nhA06 = C273418w.A06(this.A00);
        strA0Z = "Trying to open thread settings with no thread key";
        c0nhA06.DBI("ThreadViewFragment_ThreadSettings_NoUser", strA0Z);
    }

    public final void A01(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, ThreadKey threadKey, C60U c60u, InterfaceC141096ir interfaceC141096ir, C134296Sd c134296Sd, String str) {
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22363AkO.A1U(context, interfaceC875145m, c134296Sd, interfaceC141096ir);
        C24750yX.A0G(c60u, 6);
        C271918d c271918dA00 = C271918d.A00(634);
        if (threadKey != null) {
            GCK gckA12 = ((HTL) c271918dA00.get()).A12(threadKey);
            String strA0g = C18O.A0g(threadKey);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(gckA12.A00), C18M.A00(1757));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("thread_type", threadKey.A06.name().toLowerCase(Locale.US));
                AbstractC165617oR.A13(c62112rgA0A, strA0g);
            }
            ((HTL) c271918dA00.get()).A12(threadKey).A02(threadKey, str);
        }
        A00(context, fbUserSession, interfaceC875145m, threadKey, c60u, interfaceC141096ir, c134296Sd, 0, false);
    }
}
