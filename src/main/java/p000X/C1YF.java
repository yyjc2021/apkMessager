package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presence.plugins.msyswritepath.msyspresenceupdate.MsysPresenceUpdateImplementation;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1YF, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1YF {
    public final C1Y6 A00;

    public C1YF(C1Y6 c1y6) {
        this.A00 = c1y6;
    }

    public void A00(boolean z) {
        C1Y7 c1y7 = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c1y7.A02;
        c1ye.A05("presence.presenceupdate.PresenceUpdateInterfaceSpec", "updateAppState");
        try {
            if (C1Y7.A00(c1y7)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.presence.msyswritepath.msyspresenceupdate.MsysPresenceUpdateImplementation", "updateAppState");
                try {
                    try {
                        MsysPresenceUpdateImplementation msysPresenceUpdateImplementation = c1y7.A00;
                        FbUserSession fbUserSession = msysPresenceUpdateImplementation.A01;
                        C2OJ c2oj = (C2OJ) AbstractC29061Hl.A06(fbUserSession, 65695);
                        PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "FBLegacyBroker", Long.toString(681066249448173L));
                        C24750yX.A0C(privacyContextNewPrivacyContextNative);
                        String strA0i = C18P.A0i();
                        c2oj.A00(new C71973Si(0, msysPresenceUpdateImplementation, z), privacyContextNewPrivacyContextNative, strA0i, z ? 1 : 0);
                        Integer num = C0RG.A0C;
                        if (z) {
                            num = C0RG.A01;
                        }
                        ((C58162j1) C273418w.A0D(msysPresenceUpdateImplementation.A02)).A01(fbUserSession, num, strA0i, true);
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
