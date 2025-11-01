package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33652FtG {
    public final C32821Fcj A00;

    public C33652FtG(Context context, FbUserSession fbUserSession, C5qI c5qI, MigColorScheme migColorScheme, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32821Fcj c32821Fcj = new C32821Fcj();
        c32821Fcj.A02 = C1Y9.A02;
        c32821Fcj.A07 = C1YE.A01;
        c32821Fcj.A01 = fbUserSession;
        c32821Fcj.A00 = context;
        c32821Fcj.A08 = migColorScheme;
        c32821Fcj.A03 = c5qI;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32821Fcj;
    }
}
