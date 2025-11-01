package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33692Ftu {
    public final C32769FbG A00;

    @NeverInline
    public C33692Ftu(Context context, FbUserSession fbUserSession, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32769FbG c32769FbG = new C32769FbG();
        c32769FbG.A02 = C1Y9.A02;
        c32769FbG.A03 = C1YE.A01;
        c32769FbG.A01 = fbUserSession;
        c32769FbG.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32769FbG;
    }
}
