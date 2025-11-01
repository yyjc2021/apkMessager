package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtO, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33660FtO {
    public final G4x A00;

    public C33660FtO(Context context, FbUserSession fbUserSession, C92394Ts c92394Ts, String str) {
        if (!str.equals("AllChats")) {
            throw C18P.A0h(str);
        }
        G4x g4x = new G4x();
        g4x.A02 = C1Y9.A02;
        g4x.A05 = C1YE.A01;
        g4x.A00 = context;
        g4x.A01 = fbUserSession;
        g4x.A03 = c92394Ts;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = g4x;
    }
}
