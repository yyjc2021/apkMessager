package com.facebook.messaging.notify.backgroundaccount.manager;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.accountswitch.model.MessengerAccountInfo;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;
import java.util.Arrays;
import java.util.Iterator;
import p000X.AbstractC33526Fr5;
import p000X.AbstractC33548FrS;
import p000X.AbstractC76803hP;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C273418w;
import p000X.C28061Ce;
import p000X.C28081Cg;
import p000X.C32943Ffd;
import p000X.ECH;
import p000X.HIJ;
import p000X.HIK;
import p000X.InterfaceC36412HRm;

/* loaded from: classes7.dex */
public final class AccountStatusHandler {
    public final C273418w A00 = AbstractC93754aD.A0Q(99528);

    public final void A00() throws NumberFormatException {
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C32943Ffd c32943Ffd = (C32943Ffd) C273418w.A0D(this.A00);
        if (fbUserSessionA0K == null || !C18N.A1X(C1CO.A08(), 36323925696795525L)) {
            return;
        }
        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(252356926025912L));
        boolean z = false;
        HIK hik = new HIK(Arrays.asList(new HIJ[0]));
        Iterator itA14 = ECH.A14((InterfaceC36412HRm) c32943Ffd.A04.get());
        while (itA14.hasNext()) {
            String str = ((MessengerAccountInfo) itA14.next()).A0A;
            if (str != null) {
                try {
                    long j = Long.parseLong(str);
                    boolean zEquals = ((FbUserSessionImpl) fbUserSessionA0K).A00.equals(str);
                    if (zEquals) {
                        z = true;
                    }
                    hik.add(new HIJ(Arrays.asList(Long.valueOf(j), Boolean.valueOf(zEquals), Double.valueOf(r4.A01))));
                } catch (NumberFormatException unused) {
                }
            }
        }
        if (!z) {
            try {
                hik.add(new HIJ(Arrays.asList(Long.valueOf(AbstractC76803hP.A01(fbUserSessionA0K)), true, Double.valueOf(0.0d))));
            } catch (NumberFormatException unused2) {
            }
        }
        boolean zA03 = c32943Ffd.A07.A03();
        Double dValueOf = Double.valueOf(C18P.A0D(c32943Ffd.A00));
        String str2 = ((FbUserSessionImpl) fbUserSessionA0K).A00;
        C28081Cg c28081Cg = C28061Ce.A01;
        C28061Ce c28061Ce = C1DM.A5N;
        C28061Ce c28061CeA0N = AbstractC93744aC.A0N(c28081Cg, c28061Ce, "nux_displayed", str2);
        C0M4 c0m4 = AbstractC33526Fr5.A00.A00;
        Boolean boolValueOf = Boolean.valueOf(C18N.A0R(c0m4).Ac7(c28061CeA0N, false));
        Boolean boolValueOf2 = Boolean.valueOf(C18N.A0R(c0m4).Ac7(AbstractC93744aC.A0N(c28081Cg, c28061Ce, "setting", str2), false));
        Boolean boolValueOf3 = Boolean.valueOf(zA03);
        Long lA0Z = C18O.A0Z();
        TransportAgnosticLogging.logTalEventToPipe(privacyContextNewPrivacyContextNative, 0, false, 5, new Object[]{23, lA0Z, (byte) 0, dValueOf, 24, lA0Z, (byte) 0, boolValueOf, 24, lA0Z, (byte) 0, boolValueOf2, 24, lA0Z, (byte) 0, boolValueOf3, 9, lA0Z, (byte) 1, hik}, AbstractC33548FrS.A00);
    }
}
