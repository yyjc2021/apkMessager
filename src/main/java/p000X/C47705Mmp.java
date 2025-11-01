package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmp */
/* loaded from: classes9.dex */
public final class C47705Mmp {
    public final MTT A00;

    public C47705Mmp(Context context, FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        MTT mtt = new MTT();
        mtt.A02 = C1Y9.A02;
        mtt.A03 = C1YE.A01;
        mtt.A00 = context;
        mtt.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = mtt;
    }
}
