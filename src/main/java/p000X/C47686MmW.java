package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.MmW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47686MmW {
    public final MUo A00;

    public C47686MmW(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("SessionExpiredHandler")) {
            throw C18P.A0h(str);
        }
        MUo mUo = new MUo();
        mUo.A02 = C1Y9.A02;
        mUo.A04 = C1YE.A01;
        mUo.A01 = fbUserSession;
        mUo.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = mUo;
    }
}
