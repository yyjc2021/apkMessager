package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmo */
/* loaded from: classes9.dex */
public final class C47704Mmo {
    public final C46885MUr A00;

    public C47704Mmo(Context context, FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C46885MUr c46885MUr = new C46885MUr();
        c46885MUr.A02 = C1Y9.A02;
        c46885MUr.A03 = C1YE.A01;
        c46885MUr.A00 = context;
        c46885MUr.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46885MUr;
    }
}
