package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.7uN */
/* loaded from: classes5.dex */
public final class C168527uN {
    public final C273418w A00;
    public final C1Ae A01;

    public C168527uN(C1Ae c1Ae) {
        this.A01 = c1Ae;
        this.A00 = C273318u.A03(c1Ae.A00.A00, 67097);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C168537uO A00(FbUserSession fbUserSession, ThreadKey threadKey, C112255Nq c112255Nq) {
        C112265Nr c112265Nr;
        C5O7 c5o7;
        if (threadKey != null && (c112265Nr = c112255Nq.A00) != null && (c5o7 = (C5O7) c112265Nr.A04) != null) {
            InterfaceC162797jO interfaceC162797jO = c5o7.A04;
            int iA01 = C5OR.A01(interfaceC162797jO);
            InterfaceC21890AcA interfaceC21890AcA = c5o7.A02;
            InterfaceC161537hH interfaceC161537hH = c5o7.A01;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ECS ecs = (ECS) interfaceC21890AcA;
            int iA04 = C18N.A04(ecs);
            for (int i = 0; i < iA04; i++) {
                if (!((C6D5) C273418w.A0D(this.A00)).A0B(interfaceC161537hH, interfaceC21890AcA, i, -1, iA01)) {
                    arrayListA0t.add(Long.valueOf(ecs.mResultSet.getLong(i, 26)));
                }
            }
            if (arrayListA0t.size() == 1) {
                C130706Cy c130706Cy = (C130706Cy) AbstractC93744aC.A0f(this.A01, 68595);
                HashSet hashSetA0x = AnonymousClass001.A0x();
                long jA07 = AnonymousClass001.A07(AbstractC12100Xa.A0U(arrayListA0t));
                Capabilities capabilitiesA00 = c130706Cy.A00(interfaceC162797jO, ((C6D5) C273418w.A0D(this.A00)).A08(fbUserSession, interfaceC21890AcA, ((ECS) interfaceC162797jO).mResultSet.getInteger(0, 1)));
                C2N6.A07(capabilitiesA00, "capabilities");
                HashSet hashSetA0e = AbstractC93764aE.A0e("capabilities", hashSetA0x, hashSetA0x);
                C168537uO c168537uO = new C168537uO();
                c168537uO.A02 = capabilitiesA00;
                c168537uO.A00 = jA07;
                c168537uO.A01 = threadKey;
                c168537uO.A03 = Collections.unmodifiableSet(hashSetA0e);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c168537uO;
            }
        }
        return null;
    }
}
