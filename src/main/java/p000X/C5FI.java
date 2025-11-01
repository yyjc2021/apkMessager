package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.realtime.requeststream.RequestStreamClient;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.5FI */
/* loaded from: classes4.dex */
public final class C5FI implements OXZ {
    public static WeakHashMap A00;

    public static synchronized void A00(RequestStreamClient requestStreamClient) {
        WeakHashMap weakHashMap = A00;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            A00 = weakHashMap;
        }
        weakHashMap.put(requestStreamClient, null);
    }

    @Override // p000X.OXZ
    public Map getExtraFileFromWorkerThread(File file, FbUserSession fbUserSession) throws IOException {
        synchronized (C5FI.class) {
            WeakHashMap weakHashMap = A00;
            if (weakHashMap == null) {
                return AnonymousClass001.A0w();
            }
            ArrayList arrayListA0u = AnonymousClass001.A0u(weakHashMap.size());
            arrayListA0u.addAll(A00.keySet());
            HashMap map = new HashMap(arrayListA0u.size());
            Iterator it = arrayListA0u.iterator();
            while (it.hasNext()) {
                RequestStreamClient requestStreamClient = (RequestStreamClient) it.next();
                String strA0i = AbstractC10760Rg.A0i("Bladerunner_Requeststream_client_", ".json", requestStreamClient.hashCode());
                String canonicalPath = AnonymousClass001.A0F(file, strA0i).getCanonicalPath();
                if (requestStreamClient.writeBugReportToFile(canonicalPath)) {
                    map.put(strA0i, AbstractC10760Rg.A0Z("file://", canonicalPath));
                }
            }
            return map;
        }
    }

    @Override // p000X.OXZ
    public String getName() {
        return "Bladerunner_Requeststream";
    }

    @Override // p000X.OXZ
    public boolean shouldSendAsync() {
        return false;
    }
}
