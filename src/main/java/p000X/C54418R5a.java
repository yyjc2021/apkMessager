package p000X;

import android.os.Handler;
import android.view.Surface;
import com.facebook.cameracore.mediapipeline.capturemode.boomerang.VideoOnlyRecorder;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.R5a */
/* loaded from: classes10.dex */
public final class C54418R5a implements InterfaceC55800Rpu {

    /* renamed from: $t */
    public final int f3169$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C54418R5a(int i, Object obj, Object obj2, Object obj3) {
        this.f3169$t = i;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A01 = obj;
    }

    public static void A00(InterfaceC55800Rpu interfaceC55800Rpu, AbstractC51170OlU abstractC51170OlU, String str) {
        C9TU c9tu = new C9TU(23000, str);
        abstractC51170OlU.A0B.Bgm(c9tu, "start_recording_video_failed", "AbstractVideoRecordingTrack", "", "addVideoOutputToMediapipeline", null, abstractC51170OlU.hashCode());
        abstractC51170OlU.release();
        interfaceC55800Rpu.C3H(c9tu);
    }

    @Override // p000X.InterfaceC55800Rpu
    public void C3H(AbstractC52316PkX abstractC52316PkX) {
        InterfaceC55800Rpu interfaceC55800Rpu;
        Handler handler;
        String str;
        InterfaceC22086AfT interfaceC22086AfT;
        Handler handler2;
        switch (this.f3169$t) {
            case 0:
                AbstractC50863Ofy.A1K(((C53937QjI) this.A00).A0G, "prAE");
                interfaceC55800Rpu = (InterfaceC55800Rpu) this.A02;
                handler = (Handler) this.A01;
                str = "prepareRecorder";
                C53937QjI.A01(handler, abstractC52316PkX, interfaceC55800Rpu, str);
                break;
            case 1:
                AbstractC50863Ofy.A1K(((C53937QjI) this.A00).A0G, "aAE");
                interfaceC55800Rpu = (InterfaceC55800Rpu) this.A02;
                handler = (Handler) this.A01;
                str = "addOutput/startInput";
                C53937QjI.A01(handler, abstractC52316PkX, interfaceC55800Rpu, str);
                break;
            case 2:
                AbstractC50863Ofy.A1K(((C53937QjI) this.A00).A0G, "rOAE");
                interfaceC55800Rpu = (InterfaceC55800Rpu) this.A02;
                handler = (Handler) this.A01;
                str = "removeOutput/stopInput";
                C53937QjI.A01(handler, abstractC52316PkX, interfaceC55800Rpu, str);
                break;
            case 3:
                VideoOnlyRecorder videoOnlyRecorder = (VideoOnlyRecorder) this.A00;
                InterfaceC22229Ai7 interfaceC22229Ai7 = (InterfaceC22229Ai7) videoOnlyRecorder.A0A.get();
                if (interfaceC22229Ai7 != null) {
                    interfaceC22229Ai7.Bgo(abstractC52316PkX, "boomerang_failed", "com.facebook.cameracore.mediapipeline.capturemode.boomerang.VideoOnlyRecorder", "boomerang", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, "prepare", AbstractC165607oQ.A06(videoOnlyRecorder));
                }
            case 4:
                interfaceC22086AfT = (InterfaceC22086AfT) this.A02;
                handler2 = (Handler) this.A01;
                QSe.A01(handler2, interfaceC22086AfT, abstractC52316PkX);
                break;
            case 5:
                VideoOnlyRecorder videoOnlyRecorder2 = (VideoOnlyRecorder) this.A00;
                interfaceC22086AfT = (InterfaceC22086AfT) this.A02;
                handler2 = (Handler) this.A01;
                videoOnlyRecorder2.A0B.release();
                QSe.A01(handler2, interfaceC22086AfT, abstractC52316PkX);
                break;
            case 6:
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("recording_video_encoder_mimetype", ((R76) this.A01).A03);
                AbstractC51170OlU abstractC51170OlU = (AbstractC51170OlU) this.A00;
                abstractC51170OlU.A0B.Bgm(abstractC52316PkX, "prepare_recording_video_failed", "AbstractVideoRecordingTrack", "", "prepareEncoder", mapA0w, AbstractC165607oQ.A06(abstractC51170OlU));
                abstractC51170OlU.release();
                ((InterfaceC22086AfT) this.A02).onError(abstractC52316PkX);
                break;
            default:
                AbstractC51170OlU abstractC51170OlU2 = (AbstractC51170OlU) this.A00;
                abstractC51170OlU2.A0B.Bgm(abstractC52316PkX, "start_recording_video_failed", "AbstractVideoRecordingTrack", "", "start", null, AbstractC165607oQ.A06(abstractC51170OlU2));
                abstractC51170OlU2.release();
                ((InterfaceC55800Rpu) this.A01).C3H(abstractC52316PkX);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.PkX, java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // p000X.InterfaceC55800Rpu
    public void onSuccess() throws InterruptedException, IOException {
        boolean z;
        R76 r76;
        switch (this.f3169$t) {
            case 0:
                AbstractC50863Ofy.A1K(((C53937QjI) this.A00).A0G, "prAE");
                ((InterfaceC55800Rpu) this.A02).onSuccess();
                break;
            case 1:
                AbstractC50863Ofy.A1K(((C53937QjI) this.A00).A0G, "aAE");
                ((Handler) this.A01).post(new RT2(0, "", (InterfaceC55800Rpu) this.A02));
                break;
            case 2:
                AbstractC50863Ofy.A1K(((C53937QjI) this.A00).A0G, "rOAE");
                ((Handler) this.A01).post(new RT2(0, "Error when stopping session", (InterfaceC55800Rpu) this.A02));
                break;
            case 3:
                QSe.A00((Handler) this.A01, (InterfaceC22086AfT) this.A02);
                break;
            case 4:
                VideoOnlyRecorder videoOnlyRecorder = (VideoOnlyRecorder) this.A00;
                videoOnlyRecorder.A08 = null;
                videoOnlyRecorder.A0E = false;
                InterfaceC22086AfT interfaceC22086AfT = (InterfaceC22086AfT) this.A02;
                Handler handler = (Handler) this.A01;
                try {
                    C209449xa c209449xa = videoOnlyRecorder.A05;
                    z = false;
                    if (c209449xa != null && c209449xa.A00(new int[1]) == 0) {
                        z = true;
                    }
                    videoOnlyRecorder.A05 = null;
                } catch (IOException | IllegalStateException e) {
                    e = e;
                }
                if (!z) {
                    e = new C9TU();
                    e.mErrorCode = 21001;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    QSe.A01(handler, interfaceC22086AfT, e);
                    break;
                } else {
                    QSe.A00(handler, interfaceC22086AfT);
                    break;
                }
            case 5:
                try {
                    VideoOnlyRecorder videoOnlyRecorder2 = (VideoOnlyRecorder) this.A00;
                    InterfaceC22229Ai7 r75 = (InterfaceC22229Ai7) videoOnlyRecorder2.A0A.get();
                    if (r75 == null) {
                        r75 = new R75(videoOnlyRecorder2);
                    }
                    File file = videoOnlyRecorder2.A09;
                    AnonymousClass066.A00(file);
                    videoOnlyRecorder2.A05 = new C209449xa(null, new A1H(null, videoOnlyRecorder2.A08, r75, new R77(), file.getCanonicalPath()));
                    try {
                        videoOnlyRecorder2.A0B.acquire();
                    } catch (InterruptedException unused) {
                    }
                    videoOnlyRecorder2.A0E = true;
                    QSe.A00((Handler) this.A01, (InterfaceC22086AfT) this.A02);
                    break;
                } catch (IOException e2) {
                    C3H(new C51781P2m(23101, e2));
                    return;
                }
            case 6:
                AbstractC51170OlU abstractC51170OlU = (AbstractC51170OlU) this.A00;
                abstractC51170OlU.A07 = true;
                abstractC51170OlU.A08 = false;
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("recording_video_encoder_mimetype", ((R76) this.A01).A03);
                InterfaceC22229Ai7 interfaceC22229Ai7 = abstractC51170OlU.A0B;
                interfaceC22229Ai7.Bgh("recording_prepare_video_finished");
                interfaceC22229Ai7.Bgm(null, "prepare_recording_video_finished", "AbstractVideoRecordingTrack", "", null, mapA0w, AbstractC165607oQ.A06(abstractC51170OlU));
                ((InterfaceC22086AfT) this.A02).onSuccess();
                break;
            default:
                AbstractC51170OlU abstractC51170OlU2 = (AbstractC51170OlU) this.A00;
                InterfaceC22202Aha interfaceC22202Aha = (InterfaceC22202Aha) this.A02;
                InterfaceC55800Rpu interfaceC55800Rpu = (InterfaceC55800Rpu) this.A01;
                InterfaceC55790Rpg interfaceC55790Rpg = (InterfaceC55790Rpg) abstractC51170OlU2.A0D.get();
                if (interfaceC55790Rpg != null) {
                    InterfaceC56161Rx0 interfaceC56161Rx0 = abstractC51170OlU2.A05;
                    if (interfaceC56161Rx0 != null && (r76 = abstractC51170OlU2.A04) != null) {
                        Surface surfaceAtJ = interfaceC56161Rx0.AtJ();
                        abstractC51170OlU2.A01 = surfaceAtJ;
                        if (surfaceAtJ != null) {
                            C53771Qak c53771Qak = r76.A02;
                            Object objA00 = abstractC51170OlU2.A00(surfaceAtJ, interfaceC22202Aha, c53771Qak.A05, c53771Qak.A04, r76.A00);
                            abstractC51170OlU2.A06 = objA00;
                            abstractC51170OlU2.A01(objA00, false);
                            interfaceC55790Rpg.A7D(new R26(interfaceC22202Aha, abstractC51170OlU2), abstractC51170OlU2.A06);
                            InterfaceC22229Ai7 interfaceC22229Ai72 = abstractC51170OlU2.A0B;
                            interfaceC22229Ai72.Bgh("recording_start_video_finished");
                            interfaceC22229Ai72.Bgm(null, "start_recording_video_finished", "AbstractVideoRecordingTrack", "", null, null, AbstractC165607oQ.A06(abstractC51170OlU2));
                            C8EM c8em = C8EM.VIDEO;
                            interfaceC55800Rpu.onSuccess();
                            interfaceC22202Aha.Cax(c8em);
                            break;
                        } else {
                            A00(interfaceC55800Rpu, abstractC51170OlU2, "Recording Surface is null");
                            break;
                        }
                    } else {
                        A00(interfaceC55800Rpu, abstractC51170OlU2, "mVideoEncoder or mConfig are null while adding to Mediapipeline");
                        break;
                    }
                } else {
                    A00(interfaceC55800Rpu, abstractC51170OlU2, "VideoOutputProvider is null while adding to Mediapipeline");
                    break;
                }
                break;
        }
    }
}
