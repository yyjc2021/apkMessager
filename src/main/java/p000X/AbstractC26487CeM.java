package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.CeM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26487CeM {
    public static final C1GB A00(FbUserSession fbUserSession, C1GB c1gb, C41681s6 c41681s6, C23923BRa c23923BRa) {
        C24750yX.A0G(fbUserSession, 2);
        String str = c23923BRa.A03;
        String str2 = null;
        C6Xc c6Xc = (C6Xc) C1C7.A02(null, fbUserSession, 81973);
        BRZ brz = c23923BRa.A00;
        String str3 = null;
        if (brz != null) {
            str2 = brz.A00;
            str3 = brz.A01;
        }
        C24750yX.A0G(str, 1);
        C28542DcW c28542DcW = new C28542DcW();
        c28542DcW.A01 = str;
        c28542DcW.A02 = str2;
        c28542DcW.A00 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC177768Ww.A00(fbUserSession, c1gb, c41681s6, c6Xc, c28542DcW, "msgr_reels", str);
    }
}
