package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ft9, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33645Ft9 {
    public final C32768FbF A00;

    public C33645Ft9(FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32768FbF c32768FbF = new C32768FbF();
        c32768FbF.A01 = C1Y9.A02;
        c32768FbF.A03 = C1YE.A01;
        c32768FbF.A00 = fbUserSession;
        c32768FbF.A02 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32768FbF;
    }
}
