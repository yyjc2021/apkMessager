package com.facebook.messaging.cuckoo.apimanager;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import java.util.List;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC26665ChZ;
import p000X.AbstractC42681u7;
import p000X.AbstractC62092re;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18M;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29006Dkw;
import p000X.C2C2;
import p000X.C43325KdS;
import p000X.C56232Ryg;
import p000X.CBS;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes6.dex */
public final class CuckooApiManager {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;

    public static final CBS A00(CuckooApiManager cuckooApiManager) {
        return (CBS) C273418w.A0D(cuckooApiManager.A02);
    }

    public static final void A01(String str, Integer num, String str2) {
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, C18M.A00(289), "611712727817110");
        C24750yX.A0C(privacyContextNewPrivacyContextNative);
        Long lA0b = num != null ? C18O.A0b(num) : null;
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextNative, 0, false, 3, new Object[]{22, lA0Z, (byte) 0, lA0b, 3, lA0Z, (byte) 0, str2, 3, lA0Z, (byte) 1, str}, AbstractC26665ChZ.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A02(String str, List list, InterfaceC09350Kg interfaceC09350Kg, int i) throws Throwable {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(13, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i2 = c29006DkwA00.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 13);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c29006DkwA00.A00;
        if (i3 == 0) {
            C0AX.A01(objA00);
            AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
            C43325KdS c43325KdS = new C43325KdS(list, this, str, null, i, 0);
            c29006DkwA00.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29006DkwA00, abstractC63382trA14, c43325KdS);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        C24750yX.A0E(objA00);
        return objA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A03(InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(14, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 14);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            CBS cbsA00 = A00(this);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = cbsA00.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C56232Ryg(cbsA00, mailboxFutureImplA04, 7), false);
            c29006DkwA00.A00 = 1;
            objA00 = C2C2.A00(mailboxFutureImplA04, c29006DkwA00);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        return AbstractC22352AkD.A0k(C18P.A03((Number) ((MailboxNullable) objA00).value));
    }
}
