package p000X;

import android.content.Context;
import androidx.work.multiprocess.RemoteExecuteKt;
import androidx.work.multiprocess.RemoteWorkManagerClient;
import com.facebook.advancedcryptotransport.backgroundsync.worker.BackgroundSyncCoroutineWorker;
import com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.service.MsgrBackgroundSyncWorkerService;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONObject;

/* renamed from: X.MyF */
/* loaded from: classes9.dex */
public final class C48263MyF {
    public final C273418w A00 = C273518x.A00(148153);

    public void A00(Context context, String str, Map map) {
        C24750yX.A0G(context, 1);
        String name = MsgrBackgroundSyncWorkerService.class.getName();
        C24750yX.A0C(name);
        String packageName = context.getPackageName();
        C24750yX.A0C(packageName);
        int iA08 = C18N.A08(C273418w.A09(this.A00), 36601440714692339L);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("is_notif_trigger", true);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (map != null) {
            linkedHashMapA10.put("payload", C24750yX.A03(new JSONObject(map)));
        }
        linkedHashMapA10.put("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", packageName);
        linkedHashMapA10.put("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", name);
        linkedHashMapA10.put("userId", str);
        C18N.A1N("retries_count", linkedHashMapA10, iA08);
        linkedHashMapA10.put("requestLoggingContext", C24750yX.A03(new JSONObject(mapA0w)));
        C101854pJ c101854pJ = new C101854pJ(linkedHashMapA10);
        AbstractC101874pL.A01(c101854pJ);
        C101894pN c101894pN = new C101894pN(BackgroundSyncCoroutineWorker.class);
        c101894pN.A02.add(str);
        c101894pN.A00.A0C = c101854pJ;
        C79V c79vA00 = c101894pN.A00();
        RemoteWorkManagerClient remoteWorkManagerClientA01 = RemoteWorkManagerClient.A01(context);
        C48927NdW c48927NdW = new C48927NdW(remoteWorkManagerClientA01, Collections.singletonList(c79vA00));
        C45055LMw c45055LMwA00 = RemoteWorkManagerClient.A00(remoteWorkManagerClientA01);
        O9v o9v = new O9v(remoteWorkManagerClientA01, c45055LMwA00);
        Executor executor = remoteWorkManagerClientA01.A07;
        c45055LMwA00.addListener(o9v, executor);
        C28929Dj5 c28929Dj5A00 = RemoteExecuteKt.A00(c48927NdW, c45055LMwA00, executor);
        c28929Dj5A00.addListener(new RunnableC49977O6x(remoteWorkManagerClientA01), executor);
        Ma6.A00(RemoteWorkManagerClient.A09, c28929Dj5A00, executor);
    }
}
