package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.UserKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.CwZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27517CwZ {
    public Context A00;
    public C0X0 A01;
    public C273418w A02;

    public C27517CwZ(Context context, C0X0 c0x0) {
        C24750yX.A0G(c0x0, 2);
        this.A00 = context;
        this.A01 = c0x0;
        this.A02 = AbstractC165607oQ.A0J();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final void A00(EnumC131656Hr enumC131656Hr, FbUserSession fbUserSession, String str) {
        AbstractC93754aD.A1K(str, fbUserSession);
        UserKey userKeyA0a = C18N.A0a(str);
        C27783D3z c27783D3z = C27783D3z.A00;
        Context context = this.A00;
        C24750yX.A0F(userKeyA0a);
        c27783D3z.A00(context, fbUserSession, userKeyA0a, C29979E3u.A00(enumC131656Hr, fbUserSession, this, userKeyA0a, 29));
    }
}
