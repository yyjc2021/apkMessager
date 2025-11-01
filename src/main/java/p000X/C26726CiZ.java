package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26726CiZ {
    public final C22738Aqm A00;

    public C26726CiZ(Context context, FbUserSession fbUserSession, C22598AoH c22598AoH, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C22738Aqm c22738Aqm = new C22738Aqm();
        c22738Aqm.A02 = C1Y9.A02;
        c22738Aqm.A03 = C1YE.A01;
        c22738Aqm.A00 = context;
        c22738Aqm.A05 = c22598AoH;
        c22738Aqm.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c22738Aqm;
    }
}
