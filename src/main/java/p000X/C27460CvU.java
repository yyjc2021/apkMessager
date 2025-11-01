package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.CvU */
/* loaded from: classes6.dex */
public final class C27460CvU {
    public final C273418w A00 = C273518x.A00(68070);

    public final List A00(FbUserSession fbUserSession, List list) {
        C24750yX.A0G(fbUserSession, 1);
        C0M4 c0m4 = this.A00.A00;
        boolean zA1X = C18N.A1X(C1CO.A09(c0m4), 36322976513543794L);
        boolean zA1X2 = C18N.A1X(C1CO.A09(c0m4), 36322976513609331L);
        ArrayList<EAW> arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (!C24750yX.areEqual(((EAW) obj).BLV(), COD.A03.type) || !zA1X2) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        for (EAW eaw : arrayListA0t) {
            String strBLV = eaw.BLV();
            COD cod = COD.A07;
            if (C24750yX.areEqual(strBLV, cod.type) && zA1X) {
                eaw = cod;
            }
            arrayListA1R.add(eaw);
        }
        return arrayListA1R;
    }
}
