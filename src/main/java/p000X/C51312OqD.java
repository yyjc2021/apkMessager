package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.intf.CallStartInfo;
import com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener;
import com.meta.wearable.warp.core.utils.logging.WarpLog;

/* renamed from: X.OqD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51312OqD implements IHeraCallEngineStateListener.ICallStateListener {
    public final Context A00 = C18N.A0D();
    public final C273418w A01 = C273318u.A00(100746);

    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.ICallStateListener
    public Object onCallEnd(String str, InterfaceC09350Kg interfaceC09350Kg) {
        return C0Es.A00;
    }

    @Override // com.facebook.wearable.common.comms.hera.shared.intf.IHeraCallEngineStateListener.ICallStateListener
    public Object onCallStart(String str, CallStartInfo callStartInfo, InterfaceC09350Kg interfaceC09350Kg) {
        WarpLog.Companion.m486w("WARP.MessengerMwaCallLifecycleNotifier", "Call started, sending SNAM intent to MWA", (Throwable) null);
        FbUserSession fbUserSessionA03 = C1BN.A03();
        Intent intent = new Intent("com.facebook.stella.ipc.messenger.ACTION_CALL_START_APP");
        intent.putExtra(TraceFieldType.RequestID, String.valueOf(SystemClock.elapsedRealtimeNanos()));
        ((C30383EKq) C273418w.A0D(this.A01)).A01(this.A00, intent, fbUserSessionA03, "MANAGE_CALLING");
        return C0Es.A00;
    }
}
