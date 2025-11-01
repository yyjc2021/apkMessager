package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47691Mmb {
    public final C48638NDq A00;

    public C47691Mmb(Context context, FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C48638NDq c48638NDq = new C48638NDq();
        c48638NDq.A02 = C1Y9.A02;
        c48638NDq.A05 = C1YE.A01;
        c48638NDq.A00 = context;
        c48638NDq.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c48638NDq;
    }
}
