package p000X;

import com.facebook.distribgw.client.presence.stream.PresenceStream;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.presence.model.upi.AppState;
import com.facebook.proxygen.TraceFieldType;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes10.dex */
public final class RTG implements Runnable {
    public static final String __redex_internal_original_name = "PresenceStreamHandler$closeStream$1";
    public final /* synthetic */ PresenceStreamHandler A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;

    public RTG(PresenceStreamHandler presenceStreamHandler, String str, boolean z) {
        this.A00 = presenceStreamHandler;
        this.A01 = str;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        PresenceStreamHandler presenceStreamHandler = this.A00;
        AtomicReference atomicReference = presenceStreamHandler.connectionState;
        Pe0 pe0 = Pe0.A04;
        if (atomicReference.getAndSet(pe0) != pe0) {
            String str2 = this.A01;
            boolean z = this.A02;
            PresenceStream presenceStream = presenceStreamHandler.presenceStream;
            if (presenceStream != null) {
                presenceStream.closeStream();
            }
            presenceStreamHandler.presenceStream = null;
            C54398R3z c54398R3z = (C54398R3z) presenceStreamHandler.streamConnectionCallbacks;
            C51039Oiz c51039Oiz = c54398R3z.A01;
            AppState appStateA02 = C51039Oiz.A02(c51039Oiz);
            AnonymousClass214 anonymousClass214A01 = C51039Oiz.A01();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("[presence] Stream disconnected reason:");
            sbA0k.append(str2);
            sbA0k.append(", isRetryable: ");
            sbA0k.append(z);
            sbA0k.append(AbstractC76793hO.A00(244));
            String strName = appStateA02.name();
            anonymousClass214A01.A02("PresenceDgwManager", AnonymousClass001.A0e(strName, sbA0k), new Object[0]);
            C1YM c1ym = c54398R3z.A00;
            c1ym.A01();
            InterfaceC55938Rsp interfaceC55938Rsp = c51039Oiz.A0A;
            if (interfaceC55938Rsp.Bc2()) {
                PresenceStreamHandler presenceStreamHandler2 = c51039Oiz.A01;
                if (presenceStreamHandler2 == null || (str = presenceStreamHandler2.streamTraceId) == null) {
                    str = "";
                }
                LinkedHashMap linkedHashMapA1F = AbstractC50864Ofz.A1F(str);
                linkedHashMapA1F.put(TraceFieldType.RequestID, str);
                linkedHashMapA1F.put("reason", str2);
                linkedHashMapA1F.put("app_state", strName);
                AbstractC93744aC.A1P("is_retryable", z, linkedHashMapA1F);
                interfaceC55938Rsp.A6d(AbstractC152297Am.A00(C0RG.A0N), linkedHashMapA1F);
                interfaceC55938Rsp.A6c();
            }
            if (z) {
                long j = c51039Oiz.A00;
                c51039Oiz.A00 = Math.min(2 * j, c51039Oiz.A04);
                long millis = TimeUnit.SECONDS.toMillis(j);
                C51039Oiz.A01().A02("PresenceDgwManager", AbstractC10760Rg.A0u("[presence] retrying stream establishment after ", " ms delay, app_state:", strName, millis), new Object[0]);
                c51039Oiz.A06.A01(new RRB(c1ym, c51039Oiz), millis);
            }
        }
    }
}
