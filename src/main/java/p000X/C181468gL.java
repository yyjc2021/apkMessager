package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.adminmessages.plugins.transform.collapse.CollapseTransform;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.8gL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C181468gL {
    public CollapseTransform A01;
    public int[] A02;
    public Object A03;
    public final C181248fy A05;
    public final Context A06;
    public final FbUserSession A07;
    public final C181298g4 A09;
    public final C4H2 A08 = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A04 = C1YE.A01;

    public C181468gL(Context context, FbUserSession fbUserSession, C181248fy c181248fy, C181298g4 c181298g4) {
        this.A07 = fbUserSession;
        this.A06 = context;
        this.A05 = c181248fy;
        this.A09 = c181298g4;
    }

    public static boolean A00(C181468gL c181468gL) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c181468gL.A03 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c181468gL.A04;
            c1ye.A02("messaging.adminmessages.transform.collapse.CollapseTransform");
            try {
                try {
                    Boolean boolBZU = c181468gL.A08.BZU("com.facebook.messaging.adminmessages.plugins.transform.AdminmessagesTransformKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC181478gM.A00;
                        if (i2 != i || (bool = AbstractC181478gM.A01) == null) {
                            if (AbstractC181478gM.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.adminmessages.transform.AdminmessagesTransformKillSwitch");
                                try {
                                    try {
                                        AbstractC181478gM.A01 = true;
                                        AbstractC181478gM.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC181478gM.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c181468gL.A01 = new CollapseTransform(c181468gL.A07, c181468gL.A06);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c181468gL.A03 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c181468gL.A03 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c181468gL.A03 != C1Y5.A03;
    }
}
