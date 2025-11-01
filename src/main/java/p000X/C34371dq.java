package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.capability.plugins.accountcapability.msysaccountcapabilitiesstore.MsysAccountCapabilitiesStoreImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1dq */
/* loaded from: classes2.dex */
public final class C34371dq {
    public MsysAccountCapabilitiesStoreImplementation A00;
    public Object A01;
    public final long A02;
    public final Context A04;
    public final FbUserSession A05;
    public final C4H2 A06 = C1Y9.A02;
    public final C1YE A03 = C1YE.A01;

    public C34371dq(Context context, FbUserSession fbUserSession, long j) {
        this.A05 = fbUserSession;
        this.A04 = context;
        this.A02 = j;
    }

    public static boolean A00(C34371dq c34371dq) {
        boolean zBooleanValue;
        Boolean bool;
        if (c34371dq.A01 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c34371dq.A03;
            c1ye.A02("messaging.capability.accountcapability.msysaccountcapabilitiesstore.MsysAccountCapabilitiesStoreImplementation");
            try {
                try {
                    Boolean boolBZU = c34371dq.A06.BZU("com.facebook.messaging.capability.plugins.accountcapability.AccountCapabilityKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC34391ds.A00;
                        if (i2 != i || (bool = AbstractC34391ds.A01) == null) {
                            if (AbstractC34391ds.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.capability.accountcapability.AccountCapabilityKillSwitch");
                                try {
                                    try {
                                        AbstractC272018e.A05(68495);
                                        AbstractC34391ds.A01 = Boolean.valueOf(C34341dn.A00());
                                        AbstractC34391ds.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC34391ds.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c34371dq.A00 = new MsysAccountCapabilitiesStoreImplementation(c34371dq.A05);
                        c34371dq.A01 = C1Y5.A02;
                    } else {
                        c34371dq.A01 = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c34371dq.A01 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c34371dq.A01 != C1Y5.A03;
    }
}
