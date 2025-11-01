package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.os.Handler;
import java.util.Map;

/* loaded from: classes10.dex */
public final class RT4 implements Runnable {
    public static final String __redex_internal_original_name = "AudioPipelineController$4";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C53937QjI A01;
    public final /* synthetic */ InterfaceC55800Rpu A02;

    public RT4(Handler handler, C53937QjI c53937QjI, InterfaceC55800Rpu interfaceC55800Rpu) {
        this.A01 = c53937QjI;
        this.A02 = interfaceC55800Rpu;
        this.A00 = handler;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        InterfaceC56158Rwx interfaceC56158Rwx;
        int iHashCode;
        String str;
        boolean z;
        Runnable runnableC54730RLa;
        C53937QjI c53937QjI = this.A01;
        InterfaceC55800Rpu interfaceC55800Rpu = this.A02;
        Handler handler = this.A00;
        C8EJ c8ej = c53937QjI.A0G.A05;
        c8ej.A01("rAS");
        int iA00 = C53937QjI.A00(c53937QjI);
        if (!(iA00 == 0 || iA00 == 4) || c53937QjI.A03 == null || c53937QjI.A04 == null) {
            interfaceC56158Rwx = c53937QjI.A0J;
            iHashCode = c53937QjI.hashCode();
            str = "Audio pipeline should not be null, nor headset detector or failed to init";
        } else {
            if (!c53937QjI.A06) {
                c53937QjI.A0J.BfD("audio_pipeline_resuming", "AudioPipelineController", null, AbstractC165607oQ.A06(c53937QjI));
                iA00 = c53937QjI.A03.resume();
                if (iA00 != 0) {
                    boolean z2 = iA00 == 4;
                    c53937QjI.A06 = z2;
                    C52783PtJ c52783PtJ = c53937QjI.A04;
                    synchronized (c52783PtJ) {
                        if (!c52783PtJ.A05) {
                            try {
                                Context context = c52783PtJ.A01;
                                BroadcastReceiver broadcastReceiver = c52783PtJ.A00;
                                C03Z.A00(broadcastReceiver, context, new IntentFilter("android.intent.action.HEADSET_PLUG"));
                                C03Z.A00(broadcastReceiver, context, new IntentFilter("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED"));
                                boolean z3 = false;
                                for (AudioDeviceInfo audioDeviceInfo : c52783PtJ.A02.getDevices(2)) {
                                    if (audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                                        z3 = true;
                                        break;
                                    }
                                }
                                if (z3) {
                                    z = true;
                                    c52783PtJ.A03.post(new RunnableC54848RPz(c52783PtJ, z));
                                    c52783PtJ.A05 = true;
                                } else {
                                    for (AudioDeviceInfo audioDeviceInfo2 : c52783PtJ.A02.getDevices(2)) {
                                        if (audioDeviceInfo2.getType() == 8 || audioDeviceInfo2.getType() == 7) {
                                            z = true;
                                            break;
                                        }
                                    }
                                    z = false;
                                    c52783PtJ.A03.post(new RunnableC54848RPz(c52783PtJ, z));
                                    c52783PtJ.A05 = true;
                                }
                            } catch (Exception e) {
                                if (!e.getMessage().contains("DeadSystemException")) {
                                    throw e;
                                }
                            }
                        }
                    }
                }
            }
            c8ej.A01("rAE");
            interfaceC56158Rwx = c53937QjI.A0J;
            iHashCode = c53937QjI.hashCode();
            str = "Failed to resume audio pipeline.";
        }
        if (iA00 != 0 && iA00 != 4) {
            C51782P2n c51782P2n = new C51782P2n(str);
            c51782P2n.A04("fba_error_code", String.valueOf(iA00));
            long j = iHashCode;
            Map map = c51782P2n.mExtras;
            interfaceC56158Rwx.BfC(c51782P2n, "audio_pipeline_resume_failed", "low", "AudioPipelineController", map != null ? AnonymousClass001.A0c("fba_error_code", map) : null, j);
            if (interfaceC55800Rpu == null || handler == null) {
                return;
            } else {
                runnableC54730RLa = new RunnableC54842RPt(c51782P2n, interfaceC55800Rpu);
            }
        } else if (interfaceC55800Rpu == null || handler == null) {
            return;
        } else {
            runnableC54730RLa = new RunnableC54730RLa(interfaceC55800Rpu);
        }
        handler.post(runnableC54730RLa);
    }
}
