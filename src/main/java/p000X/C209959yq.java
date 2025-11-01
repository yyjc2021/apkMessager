package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9yq */
/* loaded from: classes5.dex */
public final class C209959yq {
    public static C176268Kv A00(Context context, FbUserSession fbUserSession, String str) {
        int iA0A = AbstractC165627oS.A0A(fbUserSession, context, 2);
        C176268Kv c176268Kv = new C176268Kv(str);
        c176268Kv.A01 = fbUserSession;
        c176268Kv.A00 = context;
        c176268Kv.A03 = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        c176268Kv.A05 = AbstractC165607oQ.A0R(context, fbUserSession);
        c176268Kv.A02 = AbstractC29061Hl.A00(context, fbUserSession, 66419);
        c176268Kv.A06 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        c176268Kv.A04 = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        c176268Kv.A07 = new C9RL(c176268Kv, 0);
        c176268Kv.A09 = new C1917191o(c176268Kv, 5);
        c176268Kv.A0A = new C1920493h(c176268Kv, 1);
        c176268Kv.A08 = new C190518y8(c176268Kv, iA0A);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c176268Kv;
    }
}
