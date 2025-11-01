package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.9kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203349kd {
    public static final boolean A00(Context context, FbUserSession fbUserSession, PfT pfT) {
        InterfaceC90164Io interfaceC90164IoA09;
        long j;
        C24750yX.A0G(fbUserSession, 0);
        C271918d c271918dA00 = C271918d.A00(69409);
        C141476jd c141476jd = (C141476jd) AbstractC272018e.A05(68347);
        int iOrdinal = pfT.ordinal();
        if (iOrdinal == 0) {
            interfaceC90164IoA09 = C273418w.A09(c141476jd.A00);
            j = 36325987282017139L;
        } else if (iOrdinal == 3) {
            interfaceC90164IoA09 = C273418w.A09(c141476jd.A00);
            j = 36325987282279287L;
        } else if (iOrdinal == 1) {
            interfaceC90164IoA09 = C273418w.A09(c141476jd.A00);
            j = 36325987282082676L;
        } else if (iOrdinal == 2) {
            interfaceC90164IoA09 = C273418w.A09(c141476jd.A00);
            j = 36325987282344824L;
        } else {
            if (iOrdinal != 4) {
                throw C18N.A16();
            }
            interfaceC90164IoA09 = C273418w.A09(c141476jd.A00);
            j = 36325987282213750L;
        }
        if (!C18N.A1X(interfaceC90164IoA09, j) || !C141476jd.A00(fbUserSession, c141476jd)) {
            return false;
        }
        C207139s6 c207139s6 = (C207139s6) c271918dA00.get();
        String strA0t = C18N.A0t(context, 2132022728);
        String strA0t2 = C18N.A0t(context, 2132022727);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C273418w.A0G(c207139s6.A01);
        C24750yX.A0I(context, migColorSchemeA0Y);
        C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0Y);
        c23061AwO.A0M(2132022730);
        c23061AwO.A05(2132022729);
        c23061AwO.A0G(new DialogInterfaceOnClickListenerC21085A6j(1, context, pfT, c207139s6, fbUserSession), strA0t);
        c23061AwO.A0E(new A6e(pfT, c207139s6, 4), strA0t2);
        c23061AwO.A03();
        ((C209249xD) AbstractC272018e.A05(69346)).A00(pfT.loggerEntryPointValue, C9ZZ.IMPRESSION);
        return true;
    }
}
