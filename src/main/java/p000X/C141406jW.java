package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.plugins.platypustoggle.longpresstoggle.ThreadSettingsLongPressToggle;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6jW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141406jW {
    public ThreadSettingsLongPressToggle A00;
    public Object A01;
    public final FbUserSession A03;
    public final ThreadKey A05;
    public final C4H2 A04 = C1Y9.A02;
    public final C1YE A02 = C1YE.A01;

    public C141406jW(FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A03 = fbUserSession;
        this.A05 = threadKey;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038 A[Catch: Exception -> 0x005e, all -> 0x0064, TryCatch #0 {Exception -> 0x005e, blocks: (B:5:0x0015, B:7:0x001d, B:17:0x003b, B:19:0x0050, B:20:0x005b, B:16:0x0038, B:8:0x0022, B:10:0x0028, B:12:0x002c, B:13:0x0031), top: B:34:0x0015, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C141406jW c141406jW) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c141406jW.A01 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c141406jW.A02;
            c1ye.A02("messaging.msys.thread.platypustoggle.longpresstoggle.ThreadSettingsLongPressToggle");
            try {
                try {
                    Boolean boolBZU = c141406jW.A04.BZU("com.facebook.messaging.msys.thread.plugins.platypustoggle.PlatypusToggleKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC1282662e.A00 != i || (bool = AbstractC1282662e.A01) == null) ? AbstractC1282662e.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = c141406jW.A05;
                        C24750yX.A0G(threadKey, 0);
                        if (((GCC) C272118f.A01(100596)).A01(threadKey)) {
                            c141406jW.A00 = new ThreadSettingsLongPressToggle(c141406jW.A03, threadKey);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c141406jW.A01 = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c141406jW.A01 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c141406jW.A01 != C1Y5.A03;
    }
}
