package p000X;

import com.facebook.rsys.appstate.gen.AppstateApi;
import com.facebook.rsys.audio.gen.AudioApi;
import com.facebook.rsys.audio.gen.AudioDeviceApi;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;
import com.facebook.rsys.grid.gen.GridApi;
import com.facebook.rsys.mediastats.gen.MediaStatsApi;
import com.facebook.rsys.mosaicgrid.gen.MosaicGridApi;
import com.facebook.rsys.raisehands.gen.RaiseHandsApi;
import com.facebook.rsys.screenshare.gen.ScreenShareApi;
import com.facebook.rsys.tslog.gen.TslogApi;
import com.facebook.rsys.videoeffectcommunication.gen.VideoEffectCommunicationApi;
import com.facebook.rsys.videosubscriptions.gen.VideoSubscriptions;
import com.facebook.webrtc.cameraviewcoordinator.RtcCameraViewCoordinator;
import com.facebook.webrtc.models.FbWebrtcDataMessage;
import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.AjO, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public interface InterfaceC22301AjO extends InterfaceC21936Acv {
    void A3f(boolean z, boolean z2);

    void A3i(ArrayList arrayList);

    void A3j(ArrayList arrayList);

    void A7G(ArrayList arrayList);

    void A93(InterfaceC22301AjO interfaceC22301AjO);

    void A9N(Integer num, ArrayList arrayList);

    void AQQ(boolean z);

    void AQY(boolean z);

    void ARD(int i, String str);

    void AUm();

    C9U0 AZ4();

    AppstateApi AZZ();

    AudioApi AZt();

    AudioDeviceApi AZz();

    CallApi AdE();

    CallContext AdF();

    CowatchPlayerApi Agv();

    Integer Aha();

    GridApi Aqb();

    C8MY AwN();

    String Awk();

    MediaStatsApi Ayh();

    MosaicGridApi B18();

    RaiseHandsApi B8Q();

    ScreenShareApi BCA();

    TslogApi BLF();

    VideoEffectCommunicationApi BNE();

    boolean BYD();

    void CpN(ArrayList arrayList);

    void Cuu(FbWebrtcDataMessage fbWebrtcDataMessage);

    void Cuw(FbWebrtcDataMessage fbWebrtcDataMessage);

    void Cx2(RtcCameraViewCoordinator rtcCameraViewCoordinator);

    void D0l(C8MY c8my);

    void D76();

    void D77(Map map);

    void DHH(String str);

    void DJK(Optional optional, String str);

    void DJP(VideoSubscriptions videoSubscriptions);
}
