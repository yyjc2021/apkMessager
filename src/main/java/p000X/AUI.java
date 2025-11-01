package p000X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rtc.plugins.calllifecycle.callaudio.CallAudioCallLifecycle;
import com.facebook.rtc.plugins.calllifecycle.voicemail.VoicemailCallLifecycle;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public final class AUI implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$onCallJoined$1";
    public final /* synthetic */ InterfaceC22266Aim A00;
    public final /* synthetic */ C8BY A01;
    public final /* synthetic */ boolean A02;

    @NeverInline
    public AUI(InterfaceC22266Aim interfaceC22266Aim, C8BY c8by, boolean z) {
        this.A01 = c8by;
        this.A00 = interfaceC22266Aim;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("MessengerWebrtcUiHandler", "onCallJoined", new Object[0]);
        C8BY c8by = this.A01;
        C8BY.A0M(c8by, 4);
        C40531pn c40531pn = c8by.A1W;
        CallModel callModelA01 = AbstractC186988qx.A01(((C8LA) this.A00).A01);
        if (callModelA01 == null || (str = callModelA01.sharedCallId) == null) {
            str = "";
        }
        c40531pn.A0A(str);
        C8Le c8Le = C8BY.A03(c8by).A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c8Le.A0c;
        c1ye.A05("rtc.calllifecycle.CallLifecyclePluginInterfaceSpec", "onCallConnected");
        try {
            try {
                if (C8Le.A00(c8Le)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("rtc.calllifecycle.callaudio.CallAudioCallLifecycle", "onCallConnected");
                    try {
                        CallAudioCallLifecycle callAudioCallLifecycle = c8Le.A01;
                        CallModel callModelA012 = C8QN.A01(AbstractC165637oT.A0k(callAudioCallLifecycle.A0F));
                        if (callModelA012 != null && callModelA012.initialDirection == 1 && !C174148Bf.A00(callAudioCallLifecycle.A0H)) {
                            AbstractC165637oT.A0l(callAudioCallLifecycle.A07).setMicrophoneMute(false);
                        }
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                }
                if (C8Le.A03(c8Le)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("rtc.calllifecycle.criticalpath.CriticalPathCallLifecycle", "onCallConnected");
                    ((C29321Iv) C273418w.A0D(((C205959pq) C273418w.A0D(c8Le.A05.A00)).A00)).A05(144192964, (short) 2);
                }
                if (C8Le.A09(c8Le)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("rtc.calllifecycle.voicemail.VoicemailCallLifecycle", "onCallConnected");
                    VoicemailCallLifecycle.A00(c8Le.A0G);
                    C18P.A18(c1ye);
                }
                c1ye.A00();
                if (this.A02) {
                    C8JM c8jm = (C8JM) c8by.A0c.get();
                    C56332fO c56332fOA00 = C8JM.A00(c8jm, "awaiting_for_approval");
                    String strA02 = C8JM.A02(c8jm);
                    if (c56332fOA00 != null) {
                        c56332fOA00.A0C("links_link_url", strA02);
                        c56332fOA00.Beo();
                    }
                    AbstractC165627oS.A1P(c78353kW, "awaiting_for_approval", strA02);
                }
                ImmutableList immutableListA06 = C8BY.A06(c8by);
                if (!immutableListA06.isEmpty()) {
                    C4GG c4ggA0e = C18N.A0e(immutableListA06);
                    while (c4ggA0e.hasNext()) {
                        ((C4I1) C18N.A0o(c4ggA0e)).A03();
                    }
                }
                C8oM.A03(c40531pn, c8by).Bip("WebrtcUiHandler_onCallJoined", null);
            } finally {
                C18P.A18(c1ye);
            }
        } catch (Throwable th) {
            c1ye.A00();
            throw th;
        }
    }
}
