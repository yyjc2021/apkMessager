package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.systrace.Systrace;
import com.facebook.tigon.tigonhuc.HucClient;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.52y */
/* loaded from: classes4.dex */
public final class C1074652y {
    public final C1074452w A00;

    public C1074652y(C1074452w c1074452w) {
        this.A00 = c1074452w;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0099 A[Catch: all -> 0x00fb, TRY_LEAVE, TryCatch #3 {all -> 0x00fb, blocks: (B:80:0x0014, B:82:0x0019, B:114:0x0085, B:116:0x008d, B:111:0x0079, B:138:0x00f2, B:139:0x00f5, B:117:0x0093, B:119:0x0099, B:127:0x00d2, B:129:0x00da, B:135:0x00e7, B:120:0x00a2, B:123:0x00ab, B:125:0x00b1, B:133:0x00e5, B:83:0x0025, B:85:0x002d, B:99:0x0063, B:101:0x0068, B:100:0x0066, B:86:0x0032, B:88:0x0038, B:90:0x003c, B:91:0x0041, B:97:0x005b, B:94:0x0047, B:96:0x0058, B:105:0x006e, B:106:0x0071, B:108:0x0073, B:109:0x0077), top: B:149:0x0014, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A00(ThreadKey threadKey) {
        long j;
        int i;
        int i2;
        boolean zBooleanValue;
        Boolean bool;
        C1074552x c1074552x = this.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1074552x.A02;
        c1ye.A05("messaging.notify.notificationbuilder.NewMessageNotificationBuilderSpec", "getNewMessageNotificationId");
        try {
            if (c1074552x.A00 == null) {
                atomicInteger.getAndIncrement();
                c1ye.A02("messaging.notify.notificationbuilder.mobile.impl.UseOrcaNotificationIdsImpl");
                try {
                    try {
                        Boolean boolBZU = c1074552x.A01.BZU("com.facebook.messaging.notify.plugins.notificationbuilder.mobile.NotifyNotificationbuilderMobileKillSwitch");
                        if (boolBZU != null) {
                            zBooleanValue = boolBZU.booleanValue();
                        } else {
                            int i3 = C1Y5.A00;
                            int i4 = AbstractC1074752z.A00;
                            if (i4 != i3 || (bool = AbstractC1074752z.A01) == null) {
                                if (AbstractC1074752z.A01 == null || i4 != i3) {
                                    atomicInteger.getAndIncrement();
                                    c1ye.A03("messaging.notify.notificationbuilder.mobile.NotifyNotificationbuilderMobileKillSwitch");
                                    try {
                                        try {
                                            AbstractC1074752z.A01 = true;
                                            AbstractC1074752z.A00 = i3;
                                        } finally {
                                            c1ye.A01();
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                                zBooleanValue = AbstractC1074752z.A01.booleanValue();
                            } else {
                                zBooleanValue = bool.booleanValue();
                            }
                        }
                        c1074552x.A00 = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, -1763805368);
                        }
                        if (c1074552x.A00 != C1Y5.A03) {
                            c1ye.A00();
                            return 0;
                        }
                        atomicInteger.getAndIncrement();
                        c1ye.A04("messaging.notify.notificationbuilder.mobile.impl.UseOrcaNotificationIdsImpl", "getNewMessageNotificationId");
                        try {
                            try {
                                if (ThreadKey.A0v(threadKey)) {
                                    i2 = 10072;
                                } else if (ThreadKey.A0l(threadKey)) {
                                    C53222Yx c53222Yx = (C53222Yx) C272118f.A01(68618);
                                    C1BN.A0A();
                                    ((MobileConfigUnsafeContext) C53222Yx.A00(c53222Yx)).AcD(C1DO.A09, 36318990786640712L);
                                    i2 = 10110;
                                } else {
                                    i2 = HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS;
                                }
                                long j3 = c1ye.A00;
                                if (Systrace.A0F(j3)) {
                                    C0CT.A00(j3, 820237276);
                                }
                                return i2;
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    } catch (Exception e3) {
                        c1074552x.A00 = C1Y5.A03;
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                }
            } else if (c1074552x.A00 != C1Y5.A03) {
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
