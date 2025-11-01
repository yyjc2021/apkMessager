package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.realtime.mqttprotocol.MQTTProtocolImp;
import com.facebook.realtime.mqttprotocol.SubscribeCallback;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.AGi, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21302AGi implements InterfaceC09450Kv {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C97314h2 A01;
    public final /* synthetic */ MQTTProtocolImp A02;

    public C21302AGi(FbUserSession fbUserSession, C97314h2 c97314h2, MQTTProtocolImp mQTTProtocolImp) {
        this.A01 = c97314h2;
        this.A00 = fbUserSession;
        this.A02 = mQTTProtocolImp;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        int iA00 = C0D8.A00(-115984456);
        FbUserSession fbUserSession = this.A00;
        MQTTProtocolImp mQTTProtocolImp = this.A02;
        int iIntValue = AbstractC58222jC.A01(intent.getIntExtra("event", AbstractC58222jC.A00(C0RG.A0N))).intValue();
        if (iIntValue == 1) {
            mQTTProtocolImp.onConnected(fbUserSession);
        } else if (iIntValue == 0) {
            Iterator itA12 = AnonymousClass001.A12(Collections.unmodifiableMap(new LinkedHashMap(mQTTProtocolImp.mConnectionCallback)));
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                ((SubscribeCallback) entryA13.getValue()).onConnecting();
                entryA13.getKey();
            }
        } else if (iIntValue == 2 || iIntValue == 3) {
            Iterator itA122 = AnonymousClass001.A12(Collections.unmodifiableMap(new LinkedHashMap(mQTTProtocolImp.mConnectionCallback)));
            while (itA122.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                ((SubscribeCallback) entryA132.getValue()).onDisconnected();
                entryA132.getKey();
            }
        }
        C0D8.A01(2094875458, iA00);
    }
}
