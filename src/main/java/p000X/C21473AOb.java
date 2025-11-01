package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.AOb */
/* loaded from: classes5.dex */
public final class C21473AOb implements InterfaceC22272Ais {
    public static final /* synthetic */ C21473AOb A00 = new C21473AOb();

    public void A00(Context context, AnonymousClass473 anonymousClass473, Integer num, Integer num2, String str) {
        ThreadKey threadKeyA0K;
        C24750yX.A0G(context, 0);
        C18Q.A0J(1, anonymousClass473, str, num, num2);
        C271918d c271918dA00 = C271918d.A00(66261);
        GQO gqo = (GQO) AbstractC272018e.A05(69385);
        if (num.intValue() == 1) {
            EnumC93794aH enumC93794aHA00 = C21474AOc.A00(num2);
            ((GTB) AbstractC272018e.A05(101283)).A0D(context, C0C4.A04(str), AbstractC93764aE.A08(context), enumC93794aHA00);
            return;
        }
        Uri uriA0F = AbstractC93734aB.A0F(str);
        FbUserSession fbUserSession = (FbUserSession) anonymousClass473;
        if (gqo.A02(context, uriA0F, fbUserSession, C0RG.A0O, null)) {
            return;
        }
        C272118f.A01(67762);
        Long lA0g = AbstractC18180ln.A0g(C34781ei.A0E(fbUserSession));
        if (lA0g != null) {
            threadKeyA0K = ThreadKey.A0K(lA0g.longValue(), AbstractC76803hP.A01(fbUserSession));
            if (C0l9.A00.A05(context, threadKeyA0K, C24750yX.A03(uriA0F), "MsgFoaLinkHandler")) {
                return;
            }
        } else {
            threadKeyA0K = null;
        }
        ((C187228rQ) c271918dA00.get()).A03(context, uriA0F, fbUserSession, threadKeyA0K, C21474AOc.A00(num2), null, null);
    }
}
