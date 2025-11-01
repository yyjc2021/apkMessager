package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.CiP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26716CiP {
    public final CW4 A00;

    public C26716CiP(FbUserSession fbUserSession, C41681s6 c41681s6, C27440Cv9 c27440Cv9, MigColorScheme migColorScheme, String str, List list, long j) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        CW4 cw4 = new CW4();
        cw4.A02 = C1Y9.A02;
        cw4.A07 = C1YE.A01;
        cw4.A01 = fbUserSession;
        cw4.A03 = c41681s6;
        cw4.A08 = migColorScheme;
        cw4.A0B = list;
        cw4.A06 = c27440Cv9;
        cw4.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = cw4;
    }
}
