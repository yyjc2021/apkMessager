package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.tray.plugins.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35721gT {
    public PlatformedTrayInboxUnitItemSupplierStrategyImpl A00;
    public Object A01;
    public final Context A03;
    public final FbUserSession A04;
    public final C4H2 A05 = C1Y9.A02;
    public final C1YE A02 = C1YE.A01;

    public C35721gT(FbUserSession fbUserSession, Context context) {
        this.A03 = context;
        this.A04 = fbUserSession;
    }

    public static boolean A00(C35721gT c35721gT) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c35721gT.A01 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c35721gT.A02;
            c1ye.A02("messaging.tray.strategy.itemsupplier.PlatformedTrayInboxUnitItemSupplierStrategyImpl");
            try {
                try {
                    Boolean boolBZU = c35721gT.A05.BZU("com.facebook.messaging.tray.plugins.strategy.TrayStrategyKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC35741gV.A00;
                        if (i2 != i || (bool = AbstractC35741gV.A01) == null) {
                            if (AbstractC35741gV.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.tray.strategy.TrayStrategyKillSwitch");
                                try {
                                    try {
                                        AbstractC35741gV.A01 = true;
                                        AbstractC35741gV.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC35741gV.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c35721gT.A00 = new PlatformedTrayInboxUnitItemSupplierStrategyImpl(c35721gT.A04, c35721gT.A03);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c35721gT.A01 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c35721gT.A01 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c35721gT.A01 != C1Y5.A03;
    }
}
