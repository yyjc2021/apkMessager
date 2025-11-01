package p000X;

import android.content.pm.PackageManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sup.plugins.videocalling.impl.SUPVideoCallingImpl;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.4dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95544dg {
    public Object A00;
    public final FbUserSession A02;
    public final C4H2 A03 = C1Y9.A02;
    public final C1YE A01 = C1YE.A01;

    public C95544dg(FbUserSession fbUserSession) {
        this.A02 = fbUserSession;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:28|(1:62)(2:61|32)|24|25|58) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C95544dg c95544dg) {
        boolean zBooleanValue;
        Boolean bool;
        boolean z;
        if (c95544dg.A00 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c95544dg.A01;
            c1ye.A02("messaging.sup.videocalling.impl.SUPVideoCallingImpl");
            try {
                try {
                    Boolean boolBZU = c95544dg.A03.BZU("com.facebook.messaging.sup.plugins.videocalling.SUPVideoCallingKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC95564di.A00;
                        if (i2 != i || (bool = AbstractC95564di.A01) == null) {
                            if (AbstractC95564di.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.sup.videocalling.SUPVideoCallingKillSwitch");
                                try {
                                    try {
                                        C272118f.A01(98308);
                                        AbstractC95744e2.A01.A00("sup:SUPVideoCallingKillSwitch", AbstractC10760Rg.A1D("Sup Video Calling via MSS enabled : ", false));
                                        AbstractC95564di.A01 = false;
                                        AbstractC95564di.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC95564di.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C95754e3 c95754e3 = AbstractC95744e2.A01;
                        PackageManager packageManager = SUPVideoCallingImpl.A00.getPackageManager();
                        if (packageManager != null) {
                            String[] strArr = {"com.facebook.stella", "com.facebook.stella_debug"};
                            int i3 = 0;
                            while (packageManager.getPackageInfo(strArr[i3], 0) == null) {
                                i3++;
                                if (i3 >= 2) {
                                    z = false;
                                    break;
                                }
                            }
                            z = true;
                            c95754e3.A00("SUPVideoCallingImpl", AbstractC10760Rg.A1D("isMwaInstalled: ", z));
                            c95754e3.A00("SUPVideoCallingImpl", AbstractC10760Rg.A1D("Use MSS Plugin: ", false));
                        } else {
                            z = false;
                            c95754e3.A00("SUPVideoCallingImpl", AbstractC10760Rg.A1D("isMwaInstalled: ", z));
                            c95754e3.A00("SUPVideoCallingImpl", AbstractC10760Rg.A1D("Use MSS Plugin: ", false));
                        }
                    }
                    c95544dg.A00 = C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c95544dg.A00 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c95544dg.A00 != C1Y5.A03;
    }
}
