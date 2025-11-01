package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0L {
    public static final C27859DAp A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C27859DAp c27859DAp = new C27859DAp();
        c27859DAp.A05 = context;
        c27859DAp.A09 = fbUserSession;
        c27859DAp.A0G = threadKey;
        c27859DAp.A0C = AbstractC29061Hl.A02(fbUserSession, 66896);
        c27859DAp.A0B = C273318u.A00(147729);
        c27859DAp.A0D = C273518x.A00(65894);
        c27859DAp.A0A = AbstractC22354AkF.A0F();
        c27859DAp.A0E = AbstractC165607oQ.A0K();
        c27859DAp.A0J = AnonymousClass016.A01(new C22475AmF(c27859DAp, 48));
        c27859DAp.A04 = Long.MIN_VALUE;
        c27859DAp.A0I = "";
        c27859DAp.A08 = AbstractC22352AkD.A0A();
        c27859DAp.A06 = AbstractC22352AkD.A0A();
        c27859DAp.A07 = AbstractC22352AkD.A0A();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27859DAp;
    }
}
