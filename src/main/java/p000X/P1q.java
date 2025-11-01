package p000X;

import android.content.Context;
import android.util.Base64;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.wearable.common.comms.hera.host.intf.IHeraHostEventLogger;
import com.google.common.util.concurrent.ListenableFuture;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class P1q extends GSH {
    public C51176Olb A00;
    public final C273418w A01 = C273518x.A00(68241);

    @Override // p000X.GSH
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        if (jSONObject == null) {
            C18960nH.A0E("LogCallEventDataRequestHandler", "Received empty log call event data payload");
            return AbstractC165617oR.A0h(AnonymousClass001.A0L("Empty payload"));
        }
        byte[] bArrDecode = Base64.decode(jSONObject.getString("encoded_stream"), 0);
        C51176Olb c51176OlbA01 = ((C95764e4) C273418w.A0D(this.A01)).A01();
        this.A00 = c51176OlbA01;
        if (c51176OlbA01 == null) {
            C18960nH.A0E("LogCallEventDataRequestHandler", "Warp plugin is null");
            return AbstractC165617oR.A0h(AnonymousClass001.A0L("Warp plugin is null"));
        }
        C1918792e c1918792e = c51176OlbA01.A00.A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c1918792e.A04;
        c1ye.A05("messaging.wearable.warp.WarpMessengerPluginInterfaceSpec", "getEventLogger");
        IHeraHostEventLogger iHeraHostEventLogger = null;
        try {
            if (C1918792e.A00(c1918792e)) {
                AbstractC165617oR.A1Q(c1ye, "getEventLogger", atomicInteger);
                try {
                    try {
                        iHeraHostEventLogger = c1918792e.A05.A0O;
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
            if (iHeraHostEventLogger != null) {
                C24750yX.A0F(bArrDecode);
                C24750yX.A0G(bArrDecode, 0);
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArrDecode.length);
                byteBufferAllocateDirect.put(bArrDecode);
                byteBufferAllocateDirect.flip();
                iHeraHostEventLogger.handleCallEventMessageBypassCheckForMissingLogs(byteBufferAllocateDirect);
            }
            ListenableFuture listenableFutureA09 = C1E6.A09(GSH.success("true"));
            C24750yX.A0C(listenableFutureA09);
            return listenableFutureA09;
        } finally {
            c1ye.A00();
        }
    }
}
