package p000X;

import android.content.Context;
import com.facebook.messaging.threadview.plugins.rolemetadataprovider.threadparticipantrolemetadataprovider.ThreadParticipantRoleMetadataProviderImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5SR */
/* loaded from: classes4.dex */
public final class C5SR {
    public ThreadParticipantRoleMetadataProviderImplementation A01;
    public Object A02;
    public final Context A04;
    public final C4H2 A05 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A03 = C1YE.A01;

    public C5SR(Context context) {
        this.A04 = context;
    }

    public static boolean A00(C5SR c5sr) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c5sr.A02 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c5sr.A03;
            c1ye.A02("messaging.threadview.rolemetadataprovider.threadparticipantrolemetadataprovider.ThreadParticipantRoleMetadataProviderImplementation");
            try {
                try {
                    Boolean boolBZU = c5sr.A05.BZU("com.facebook.messaging.threadview.plugins.rolemetadataprovider.ThreadviewRolemetadataproviderKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C5ST.A00;
                        if (i2 != i || (bool = C5ST.A01) == null) {
                            if (C5ST.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadview.rolemetadataprovider.ThreadviewRolemetadataproviderKillSwitch");
                                try {
                                    try {
                                        C5ST.A01 = true;
                                        C5ST.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C5ST.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c5sr.A01 = new ThreadParticipantRoleMetadataProviderImplementation();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c5sr.A02 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c5sr.A02 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c5sr.A02 != C1Y5.A03;
    }
}
