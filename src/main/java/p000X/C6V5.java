package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.quickreply.plugins.quickreplyvisibility.composereligibility.QuickReplyVisibilityImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6V5 */
/* loaded from: classes4.dex */
public final class C6V5 {
    public QuickReplyVisibilityImplementation A00;
    public Object A01;
    public final Context A03;
    public final FbUserSession A04;
    public final C4H2 A05 = C1Y9.A02;
    public final C1YE A02 = C1YE.A01;

    public C6V5(FbUserSession fbUserSession, Context context) {
        this.A04 = fbUserSession;
        this.A03 = context;
    }

    public static boolean A00(C6V5 c6v5) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c6v5.A01 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c6v5.A02;
            c1ye.A02("messaging.composer.quickreply.quickreplyvisibility.composereligibility.QuickReplyVisibilityImplementation");
            try {
                try {
                    Boolean boolBZU = c6v5.A05.BZU("com.facebook.messaging.composer.quickreply.plugins.quickreplyvisibility.ComposerQuickreplyQuickreplyvisibilityKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC182248hp.A00;
                        if (i2 != i || (bool = AbstractC182248hp.A01) == null) {
                            if (AbstractC182248hp.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.composer.quickreply.quickreplyvisibility.ComposerQuickreplyQuickreplyvisibilityKillSwitch");
                                try {
                                    try {
                                        AbstractC182248hp.A01 = true;
                                        AbstractC182248hp.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC182248hp.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c6v5.A00 = new QuickReplyVisibilityImplementation(c6v5.A03);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c6v5.A01 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c6v5.A01 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c6v5.A01 != C1Y5.A03;
    }
}
