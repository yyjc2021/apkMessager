package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TAF {
    public final U6Q A00;

    /* JADX WARN: Multi-variable type inference failed */
    public TAF(Uri uri, FbUserSession fbUserSession, String str) {
        C58883TeN c58883TeN;
        if (str.equals("Facebook")) {
            C58883TeN c58883TeN2 = new C58883TeN();
            c58883TeN2.A02 = C1Y9.A02;
            c58883TeN2.A03 = C1YE.A01;
            c58883TeN2.A01 = fbUserSession;
            c58883TeN2.A00 = uri;
            c58883TeN = c58883TeN2;
        } else {
            if (!str.equals("Messenger")) {
                throw C18P.A0h(str);
            }
            C58884TeO c58884TeO = new C58884TeO();
            c58884TeO.A02 = C1Y9.A02;
            c58884TeO.A03 = C1YE.A01;
            c58884TeO.A01 = fbUserSession;
            c58884TeO.A00 = uri;
            c58883TeN = c58884TeO;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c58883TeN;
    }
}
