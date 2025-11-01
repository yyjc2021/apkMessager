package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.67o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1293767o implements InterfaceC163167k0 {
    public static final C1293767o A02 = new C1293767o();
    public static final C273418w A01 = C273518x.A00(65574);
    public static final C273418w A00 = C273518x.A00(68559);

    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) throws Resources.NotFoundException {
        C4A5 c4a5A05;
        long j;
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(c6d4, 4);
        Integer numBAB = interfaceC165077nI.BAB(i);
        if (numBAB == null) {
            throw AnonymousClass001.A0O();
        }
        int iIntValue = numBAB.intValue();
        if (iIntValue != 4 && iIntValue != 2 && iIntValue != 3) {
            return null;
        }
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C131206Fh c131206Fh = new C131206Fh();
        String strBA4 = interfaceC165077nI.BA4(i);
        if (strBA4 == null) {
            Resources resourcesA06 = AbstractC93744aC.A06(A01);
            int i2 = c6d4.A01;
            if (16 == i2 || 15 == i2) {
                C273418w.A0G(A00);
                c4a5A05 = C1CO.A05(fbUserSessionA06);
                j = 72340851426138120L;
            } else {
                if (C5OR.A05(i2)) {
                    C273418w.A0G(A00);
                    c4a5A05 = C1CO.A05(fbUserSessionA06);
                    j = 72340851426465805L;
                }
                strBA4 = AbstractC93744aC.A0k(resourcesA06, i);
            }
            int i3 = C18N.A1X(c4a5A05, j) ? 2132025883 : 2132025888;
            strBA4 = AbstractC93744aC.A0k(resourcesA06, i3);
        }
        c131206Fh.A00 = strBA4;
        return c131206Fh;
    }
}
