package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;

/* renamed from: X.Cdw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26462Cdw {
    public static final List A00(FbUserSession fbUserSession) {
        COD[] codArr;
        COD cod;
        C24750yX.A0G(fbUserSession, 0);
        C272118f.A01(68070);
        char c = 4;
        if (C18N.A1X(C1CO.A08(), 36322976510332499L)) {
            codArr = new COD[8];
            codArr[0] = COD.A08;
            codArr[1] = COD.A07;
            codArr[2] = COD.A05;
            codArr[3] = COD.A03;
            codArr[4] = COD.A02;
            codArr[5] = COD.A0A;
            codArr[6] = COD.A0B;
            c = 7;
            cod = COD.A06;
        } else {
            codArr = new COD[5];
            codArr[0] = COD.A08;
            codArr[1] = COD.A05;
            codArr[2] = COD.A0B;
            codArr[3] = COD.A06;
            cod = COD.A02;
        }
        codArr[c] = cod;
        return AbstractC16250gj.A1H(codArr);
    }
}
