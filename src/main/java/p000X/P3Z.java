package p000X;

import android.os.Handler;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class P3Z extends QQJ {
    public Handler A00;
    public InterfaceC22158Agm A01;
    public R7O A02;
    public boolean A03;
    public boolean A04;

    public static void A00(P3Z p3z) {
        if (p3z.A04 && !p3z.A02.A0C.A00.A06) {
            InterfaceC22158Agm interfaceC22158Agm = p3z.A01;
            if (interfaceC22158Agm != null) {
                interfaceC22158Agm.C9y();
                return;
            }
            return;
        }
        if (!(p3z instanceof Ox9)) {
            ((C51656Ox8) p3z).A01.set("camera_close_success");
        }
        InterfaceC22158Agm interfaceC22158Agm2 = p3z.A01;
        if (interfaceC22158Agm2 != null) {
            interfaceC22158Agm2.onSuccess();
        }
    }

    public static void A01(P3Z p3z, Exception exc) {
        String str;
        Map map;
        String str2;
        String str3;
        if (p3z.A03 && !p3z.A02.A0C.A00.A06) {
            InterfaceC22158Agm interfaceC22158Agm = p3z.A01;
            if (interfaceC22158Agm != null) {
                interfaceC22158Agm.C9y();
                return;
            }
            return;
        }
        if (p3z instanceof Ox9) {
            Ox9 ox9 = (Ox9) p3z;
            int i = ox9.f3104$t;
            C54349R1w c54349R1w = (C54349R1w) ox9.A00;
            InterfaceC56158Rwx interfaceC56158Rwx = c54349R1w.A01.A01;
            long jA06 = AbstractC165607oQ.A06(c54349R1w);
            C51784P2p c51784P2pA02 = C51784P2p.A02(exc);
            switch (i) {
                case 0:
                    str = "FbCameraDeviceWrapper.open()";
                    map = null;
                    str2 = "camera_error";
                    str3 = "high";
                    break;
                case 1:
                    str = "FbCameraDeviceWrapper.startPreview()";
                    map = null;
                    str2 = "camera_error";
                    str3 = "high";
                    break;
                case 2:
                    str = "FbCameraDeviceWrapper.openAndStartPreview()";
                    map = null;
                    str2 = "camera_error";
                    str3 = "high";
                    break;
                case 3:
                    str = "FbCameraDeviceWrapper.switchCamera()";
                    map = null;
                    str2 = "camera_error";
                    str3 = SmartCaptureQpl.ANNOTATION_KEY_MEDIUM;
                    break;
                default:
                    str = "FbCameraDeviceWrapper.stopPreview()";
                    map = null;
                    str2 = "camera_error";
                    str3 = "low";
                    break;
            }
            interfaceC56158Rwx.BfI(c51784P2pA02, str2, "FbCameraDeviceWrapper", str3, str, map, jA06);
        } else {
            C51656Ox8 c51656Ox8 = (C51656Ox8) p3z;
            C54349R1w c54349R1w2 = c51656Ox8.A00;
            c54349R1w2.A01.A01.BfI(C51784P2p.A02(exc), "camera_error", "FbCameraDeviceWrapper", "low", "FbCameraDeviceWrapper.close()", null, AbstractC165607oQ.A06(c54349R1w2));
            c51656Ox8.A01.setException(exc);
        }
        InterfaceC22158Agm interfaceC22158Agm2 = p3z.A01;
        if (interfaceC22158Agm2 != null) {
            interfaceC22158Agm2.onError(exc);
        }
    }
}
