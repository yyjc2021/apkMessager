package p000X;

import com.facebook.distribgw.client.presence.stream.PresenceStream;
import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;
import com.facebook.presence.model.upi.AppState;
import com.facebook.proxygen.TraceFieldType;
import java.util.LinkedHashMap;

/* loaded from: classes10.dex */
public final class RQS implements Runnable {
    public static final String __redex_internal_original_name = "PresenceStreamHandler$onStreamReady$1";
    public final /* synthetic */ PresenceStream A00;
    public final /* synthetic */ PresenceStreamHandler A01;

    public RQS(PresenceStreamHandler presenceStreamHandler, PresenceStream presenceStream) {
        this.A01 = presenceStreamHandler;
        this.A00 = presenceStream;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        PresenceStreamHandler presenceStreamHandler = this.A01;
        presenceStreamHandler.connectionState.set(Pe0.A02);
        presenceStreamHandler.presenceStream = this.A00;
        C54398R3z c54398R3z = (C54398R3z) presenceStreamHandler.streamConnectionCallbacks;
        C51039Oiz c51039Oiz = c54398R3z.A01;
        AppState appStateA02 = C51039Oiz.A02(c51039Oiz);
        AnonymousClass214 anonymousClass214A01 = C51039Oiz.A01();
        String strName = appStateA02.name();
        anonymousClass214A01.A02("PresenceDgwManager", AbstractC10760Rg.A0Z("[presence] Stream connected, app_state: ", strName), C18N.A1Z());
        c54398R3z.A00.A00();
        c51039Oiz.A00 = 1L;
        PresenceStreamHandler presenceStreamHandler2 = c51039Oiz.A01;
        if (presenceStreamHandler2 == null || (str = presenceStreamHandler2.streamTraceId) == null) {
            str = "";
        }
        InterfaceC55938Rsp interfaceC55938Rsp = c51039Oiz.A0A;
        if (!interfaceC55938Rsp.Bc2()) {
            interfaceC55938Rsp.A6e();
            interfaceC55938Rsp.A5K(str);
        }
        LinkedHashMap linkedHashMapA1F = AbstractC50864Ofz.A1F(str);
        linkedHashMapA1F.put(TraceFieldType.RequestID, str);
        linkedHashMapA1F.put("app_state", strName);
        interfaceC55938Rsp.A6d(AbstractC152297Am.A00(C0RG.A01), linkedHashMapA1F);
    }
}
