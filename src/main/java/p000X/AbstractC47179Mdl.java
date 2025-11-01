package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.psi.appjob.M4APsiIndexingWorker;

/* renamed from: X.Mdl, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47179Mdl {
    public static final void A00(MYO myo, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C101784pC c101784pC = new C101784pC();
        c101784pC.A07 = true;
        if (C18N.A1X(interfaceC90164IoA08, 36325665161304776L)) {
            c101784pC.A06 = true;
        }
        C101894pN c101894pN = new C101894pN(M4APsiIndexingWorker.class);
        c101894pN.A00.A0B = c101784pC.A00();
        myo.A02((C118465hl) c101894pN.A00(), C0RG.A00, "m4a_psi_indexing");
    }
}
