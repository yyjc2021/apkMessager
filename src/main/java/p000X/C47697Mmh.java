package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47697Mmh {
    public final C46884MUq A00;

    public C47697Mmh(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals(C18M.A00(856))) {
            throw C18P.A0h(str);
        }
        C46884MUq c46884MUq = new C46884MUq();
        c46884MUq.A02 = C1Y9.A02;
        c46884MUq.A04 = C1YE.A01;
        c46884MUq.A01 = fbUserSession;
        c46884MUq.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46884MUq;
    }
}
