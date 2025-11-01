package p000X;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class O6O implements Runnable {
    public static final String __redex_internal_original_name = "SystemAlarmDispatcher$DequeueAndCheckForCompletion";
    public C48920NdM A00;

    /* JADX WARN: Removed duplicated region for block: B:42:0x009f A[Catch: all -> 0x00b4, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x000f, B:8:0x0021, B:50:0x00ad, B:51:0x00b3, B:9:0x0024, B:10:0x002e, B:14:0x003a, B:16:0x0040, B:17:0x0042, B:21:0x004e, B:23:0x0055, B:24:0x0063, B:26:0x0069, B:27:0x006a, B:28:0x006e, B:30:0x0074, B:32:0x0084, B:34:0x008a, B:35:0x0095, B:37:0x009a, B:45:0x00a8, B:42:0x009f, B:44:0x00a5, B:25:0x0064), top: B:55:0x000b, inners: #1 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        boolean z2;
        C48920NdM c48920NdM = this.A00;
        C101804pE.A01();
        C48920NdM.A00();
        List list = c48920NdM.A0A;
        synchronized (list) {
            if (c48920NdM.A01 != null) {
                C101804pE.A01();
                if (!((Intent) list.remove(0)).equals(c48920NdM.A01)) {
                    throw AnonymousClass001.A0P("Dequeue-d command is not the first.");
                }
                c48920NdM.A01 = null;
            }
            ExecutorC102054pd executorC102054pd = ((C102044pc) c48920NdM.A09).A01;
            C48921NdN c48921NdN = c48920NdM.A06;
            synchronized (c48921NdN.A03) {
                try {
                    z = !c48921NdN.A04.isEmpty();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z && list.isEmpty()) {
                synchronized (executorC102054pd.A01) {
                    try {
                        z2 = !executorC102054pd.A02.isEmpty();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (!z2) {
                    C101804pE.A01();
                    ORD ord = c48920NdM.A07;
                    if (ord != null) {
                        SystemAlarmService systemAlarmService = (SystemAlarmService) ord;
                        systemAlarmService.A00 = true;
                        C101804pE.A01();
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        synchronized (NBS.A00) {
                            try {
                                linkedHashMapA10.putAll(NBS.A01);
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entryA13.getKey();
                            String strA0i = AnonymousClass001.A0i(entryA13);
                            if (wakeLock != null && wakeLock.isHeld()) {
                                C101804pE.A01();
                                AbstractC10760Rg.A1F("WakeLock held for ", strA0i, AbstractC48474N6r.A00);
                            }
                        }
                        systemAlarmService.stopSelf();
                    }
                }
            } else if (!list.isEmpty()) {
                C48920NdM.A01(c48920NdM);
            }
        }
    }
}
