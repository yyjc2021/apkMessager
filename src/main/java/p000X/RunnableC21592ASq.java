package p000X;

import androidx.media.AudioAttributesCompat;
import com.facebook.rsys.call.gen.CallModel;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.ASq, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21592ASq implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$onMediaConnectionUpdate$1";
    public final /* synthetic */ C8BY A00;
    public final /* synthetic */ boolean A01;

    @NeverInline
    public RunnableC21592ASq(C8BY c8by, boolean z) {
        this.A01 = z;
        this.A00 = c8by;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        C78353kW c78353kW = C78343kV.A03;
        boolean z = this.A01;
        c78353kW.A05("MessengerWebrtcUiHandler", "onMediaConnectionUpdate: [connected: %s]", Boolean.valueOf(z));
        C8BY c8by = this.A00;
        if (z && c8by.A1W.A00 != 4) {
            c78353kW.A08("MessengerWebrtcUiHandler", "WebrtcCallState out of sync. Setting to CALL_STATE_IN_CALL", new Object[0]);
            C8BY.A0M(c8by, 4);
        }
        if (c8by.A0J != z) {
            CallModel callModelA00 = C8QN.A00(c8by.A0X);
            C40531pn c40531pn = c8by.A1W;
            boolean z2 = c40531pn.A0S;
            if (!z2 || callModelA00 == null || ((i = callModelA00.inCallState) != 1 && i != 4 && i != 2)) {
                if (!z) {
                    C176398Lm c176398LmA00 = C8BY.A00(c8by);
                    C0M4 c0m4 = c8by.A1L.A00;
                    c176398LmA00.A0C(((C8o0) c0m4.get()).A03, ((C8o0) c0m4.get()).A0B);
                } else if (!z2 && !C8BY.A00(c8by).A0D(((C8o0) C273418w.A0D(c8by.A1L)).A0B)) {
                    C8BY.A00(c8by).A07();
                } else if (c40531pn.A0K) {
                    c40531pn.A0K = false;
                } else {
                    C176398Lm c176398LmA002 = C8BY.A00(c8by);
                    C185568o1 c185568o1 = ((C8o0) C273418w.A0D(c8by.A1L)).A02;
                    AudioAttributesCompat audioAttributesCompat = C176398Lm.A0J;
                    c176398LmA002.A09(c185568o1, true);
                }
            }
        }
        c8by.A0J = z;
        InterfaceC22250AiV interfaceC22250AiV = ((C8QT) c8by.A0S.get()).A01;
        if (interfaceC22250AiV != null) {
            interfaceC22250AiV.DHn(C8R2.A00(C8QN.A00(c8by.A0X)));
        }
        C8oM.A04(c8by).Bip("WebrtcUiHandler_onMediaConnectionUpdate", null);
    }
}
