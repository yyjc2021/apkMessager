package p000X;

import android.os.Handler;
import com.facebook.cameracore.audiograph.AudioPipelineImpl;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class R5X implements InterfaceC55800Rpu {

    /* renamed from: $t */
    public final int f3168$t;
    public final Object A00;
    public final Object A01;

    public R5X(Object obj, Object obj2, int i) {
        this.f3168$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC55800Rpu
    public void C3H(AbstractC52316PkX abstractC52316PkX) throws InterruptedException {
        C53876Qhn c53876Qhn;
        InterfaceC22086AfT interfaceC22086AfT;
        InterfaceC55800Rpu interfaceC55800Rpu;
        switch (this.f3168$t) {
            case 0:
                ((AudioPipelineImpl) this.A00).mAudioRecorder = null;
                interfaceC55800Rpu = (InterfaceC55800Rpu) this.A01;
                interfaceC55800Rpu.C3H(abstractC52316PkX);
                break;
            case 1:
                interfaceC55800Rpu = (InterfaceC55800Rpu) this.A01;
                if (interfaceC55800Rpu == null) {
                }
                interfaceC55800Rpu.C3H(abstractC52316PkX);
                break;
            case 2:
                AudioPipelineImpl audioPipelineImpl = (AudioPipelineImpl) this.A00;
                audioPipelineImpl.mAudioRecorder = null;
                InterfaceC55800Rpu interfaceC55800Rpu2 = (InterfaceC55800Rpu) this.A01;
                if (interfaceC55800Rpu2 != null) {
                    interfaceC55800Rpu2.C3H(abstractC52316PkX);
                }
                if (audioPipelineImpl.mAudioRecorderThread != null) {
                    C8E9.A01(audioPipelineImpl.mAudioRecorderThread, false, true);
                    audioPipelineImpl.mAudioRecorderThread = null;
                    break;
                }
                break;
            case 3:
                c53876Qhn = (C53876Qhn) this.A00;
                QNZ qnz = c53876Qhn.A0C;
                if (qnz != null) {
                    qnz.A00();
                }
                interfaceC22086AfT = (InterfaceC22086AfT) this.A01;
                QSe.A01(c53876Qhn.A01, interfaceC22086AfT, abstractC52316PkX);
                break;
            case 4:
                QNZ qnz2 = ((C53876Qhn) this.A00).A0C;
                if (qnz2 != null) {
                    qnz2.A00();
                    break;
                }
                break;
            case 5:
                interfaceC22086AfT = (InterfaceC22086AfT) this.A01;
                c53876Qhn = (C53876Qhn) this.A00;
                QSe.A01(c53876Qhn.A01, interfaceC22086AfT, abstractC52316PkX);
                break;
            case 6:
                boolean z = abstractC52316PkX instanceof C9TU;
                C8E4 c8e4 = (C8E4) this.A00;
                if (z) {
                    c8e4.A06(abstractC52316PkX);
                } else {
                    c8e4.A06(new C9TU(abstractC52316PkX));
                }
                c8e4.A07((InterfaceC22013AeB) this.A01);
                break;
            default:
                ((AbstractC51170OlU) this.A00).release();
                interfaceC55800Rpu = (InterfaceC55800Rpu) this.A01;
                interfaceC55800Rpu.C3H(abstractC52316PkX);
                break;
        }
    }

    @Override // p000X.InterfaceC55800Rpu
    public void onSuccess() throws InterruptedException {
        InterfaceC55800Rpu interfaceC55800Rpu;
        switch (this.f3168$t) {
            case 0:
                AudioPipelineImpl audioPipelineImpl = (AudioPipelineImpl) this.A00;
                int iStopInputInternal = audioPipelineImpl.stopInputInternal();
                audioPipelineImpl.mAudioRecorder = null;
                if (iStopInputInternal != 0 && iStopInputInternal != 13) {
                    AudioPipelineImpl.reportException(iStopInputInternal, "stopInputInternal failed", (InterfaceC55800Rpu) this.A01);
                    return;
                }
                break;
            case 1:
                interfaceC55800Rpu = (InterfaceC55800Rpu) this.A01;
                if (interfaceC55800Rpu == null) {
                    return;
                }
                interfaceC55800Rpu.onSuccess();
            case 2:
                AudioPipelineImpl audioPipelineImpl2 = (AudioPipelineImpl) this.A00;
                audioPipelineImpl2.mAudioRecorder = null;
                InterfaceC55800Rpu interfaceC55800Rpu2 = (InterfaceC55800Rpu) this.A01;
                if (interfaceC55800Rpu2 != null) {
                    interfaceC55800Rpu2.onSuccess();
                }
                if (audioPipelineImpl2.mAudioRecorderThread != null) {
                    C8E9.A01(audioPipelineImpl2.mAudioRecorderThread, false, true);
                    audioPipelineImpl2.mAudioRecorderThread = null;
                    return;
                }
                return;
            case 3:
                C53876Qhn c53876Qhn = (C53876Qhn) this.A00;
                InterfaceC22332Ajt interfaceC22332Ajt = c53876Qhn.A06;
                if (interfaceC22332Ajt == null) {
                    C53876Qhn.A00(c53876Qhn.A01, (InterfaceC22086AfT) this.A01, c53876Qhn);
                    return;
                } else {
                    interfaceC22332Ajt.CiW(c53876Qhn.A01, new R2A(this, 0));
                    return;
                }
            case 4:
                C53876Qhn c53876Qhn2 = (C53876Qhn) this.A00;
                InterfaceC22332Ajt interfaceC22332Ajt2 = c53876Qhn2.A06;
                if (interfaceC22332Ajt2 != null) {
                    interfaceC22332Ajt2.DBj(c53876Qhn2.A01, new R2A(this, 1));
                    return;
                } else {
                    InterfaceC22086AfT interfaceC22086AfT = (InterfaceC22086AfT) this.A01;
                    Handler handler = c53876Qhn2.A01;
                    c53876Qhn2.A0G = C0RG.A0Y;
                    QSe.A00(handler, interfaceC22086AfT);
                    return;
                }
            case 5:
                C53876Qhn c53876Qhn3 = (C53876Qhn) this.A00;
                C9CA c9ca = c53876Qhn3.A0B;
                if (c9ca != null) {
                    if (c9ca.A02 != null) {
                        InterfaceC22088AfV interfaceC22088AfV = c9ca.A03;
                        if (interfaceC22088AfV != null) {
                            interfaceC22088AfV.DEM(c9ca);
                        }
                        c9ca.A02 = null;
                    }
                    c53876Qhn3.A09.A00.A0b.A04(c53876Qhn3.A0B);
                }
                InterfaceC22332Ajt interfaceC22332Ajt3 = c53876Qhn3.A06;
                if (interfaceC22332Ajt3 == null) {
                    C53876Qhn.A01(c53876Qhn3.A01, (InterfaceC22086AfT) this.A01, c53876Qhn3);
                    return;
                } else {
                    interfaceC22332Ajt3.DDC(c53876Qhn3.A01, new R2A(this, 2));
                    return;
                }
            case 6:
                C8E4 c8e4 = (C8E4) this.A00;
                c8e4.A00 = 3;
                C8EC c8ec = c8e4.A04;
                long j = (c8ec.A0H - c8ec.A0F) / 1000;
                long j2 = (c8ec.A0I - c8ec.A0G) / 1000;
                long j3 = c8ec.A0C;
                long j4 = c8ec.A0E;
                long j5 = (c8ec.A0F - c8ec.A0G) / 1000;
                long j6 = (c8ec.A0H - c8ec.A0I) / 1000;
                c8e4.A09.Bgh("recording_stop_finished");
                C8E4.A02(c8e4, j, j3, j6, j5, j2, j4);
                InterfaceC22228Ai6 interfaceC22228Ai6 = c8e4.A0C;
                if (interfaceC22228Ai6 != null) {
                    c8e4.A0C = null;
                    c8e4.A07.post(new RunnableC54872RQx(interfaceC22228Ai6, c8e4));
                }
                Iterator itA0u = C18O.A0u(c8e4.A06);
                while (itA0u.hasNext()) {
                    ((InterfaceC22248AiS) itA0u.next()).D5h(null);
                }
                c8e4.A07((InterfaceC22013AeB) this.A01);
                return;
            default:
                AbstractC51170OlU abstractC51170OlU = (AbstractC51170OlU) this.A00;
                abstractC51170OlU.A0F = 2;
                InterfaceC22229Ai7 interfaceC22229Ai7 = abstractC51170OlU.A0B;
                interfaceC22229Ai7.Bgh("recording_stop_video_finished");
                HashMap mapA0w = AnonymousClass001.A0w();
                R76 r76 = abstractC51170OlU.A04;
                if (r76 != null) {
                    C53771Qak c53771Qak = r76.A02;
                    mapA0w.put("capture_size", AbstractC10760Rg.A0B(c53771Qak.A05, c53771Qak.A04, "x"));
                }
                interfaceC22229Ai7.Bgm(null, "stop_recording_video_finished", "AbstractVideoRecordingTrack", "", null, mapA0w, AbstractC165607oQ.A06(abstractC51170OlU));
                abstractC51170OlU.release();
                break;
        }
        interfaceC55800Rpu = (InterfaceC55800Rpu) this.A01;
        interfaceC55800Rpu.onSuccess();
    }
}
