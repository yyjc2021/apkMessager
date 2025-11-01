package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.D3z */
/* loaded from: classes6.dex */
public final class C27783D3z {
    public static final C27783D3z A00 = new C27783D3z();

    public final void A00(Context context, FbUserSession fbUserSession, UserKey userKey, Function1 function1) {
        C24750yX.A0G(context, 0);
        C51S c51s = (C51S) C28231Dh.A01(context, 65901);
        C273418w c273418wA0A = AbstractC22354AkF.A0A();
        C24750yX.A0G(userKey, 0);
        ThreadKey threadKeyA00 = C51S.A00(c51s, userKey);
        if (threadKeyA00 == null) {
            throw AnonymousClass001.A0O();
        }
        C273418w c273418wA01 = C273318u.A01(context, 82912);
        C2BT c2btA00 = ((C2BR) AbstractC272018e.A07(context, 66826)).A00(context, fbUserSession, userKey);
        C2BK c2bk = (C2BK) C1C7.A05(fbUserSession, 66825);
        C2BW c2bw = (C2BW) C1C7.A05(fbUserSession, 69180);
        C2BX c2bx = C2BX.A00;
        C180828f0 c180828f0A00 = c2bk.A00(c2bw.A00(c2bw.A01(c2bx)));
        C24750yX.A0G(c2bx, 1);
        c2btA00.A01 = new C187188rL(new C2BZ(c180828f0A00, c2bx), c2bk, 0);
        c2btA00.A02(new C35089GkP(2, c273418wA0A, userKey, function1, c273418wA01, threadKeyA00, fbUserSession));
    }
}
