package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TAE {
    public final C58573TUz A00;

    public TAE(Context context, FbUserSession fbUserSession, InterfaceC44608KzS interfaceC44608KzS, String str) {
        if (!str.equals("StickerLSKeyboard")) {
            throw C18P.A0h(str);
        }
        C58573TUz c58573TUz = new C58573TUz();
        c58573TUz.A03 = C1Y9.A02;
        c58573TUz.A00 = -1;
        c58573TUz.A04 = C1YE.A01;
        c58573TUz.A01 = context;
        c58573TUz.A02 = fbUserSession;
        c58573TUz.A08 = interfaceC44608KzS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c58573TUz;
    }
}
