package p000X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.common.dextricks.Constants;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.QlD */
/* loaded from: classes10.dex */
public final class C53995QlD {
    public static boolean A04 = true;
    public static int A05;
    public static Boolean A06;
    public static String A07;
    public static boolean A08;
    public static boolean A09;
    public static final HashMap A0A = AnonymousClass001.A0w();
    public static final HashMap A0B = AnonymousClass001.A0w();
    public C53436QHf A00;
    public final InterfaceC56158Rwx A01;
    public final HandlerC51362Ori A02;
    public final AtomicBoolean A03 = AbstractC93744aC.A10();

    public C53995QlD(InterfaceC56158Rwx interfaceC56158Rwx, HandlerC51362Ori handlerC51362Ori) {
        this.A01 = interfaceC56158Rwx;
        this.A02 = handlerC51362Ori;
    }

    public static Boolean A00(String str, String str2) {
        boolean z;
        MediaCodecList mediaCodecList = new MediaCodecList(1);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (MediaCodecInfo mediaCodecInfo : mediaCodecList.getCodecInfos()) {
            if (mediaCodecInfo.isEncoder()) {
                for (String str3 : mediaCodecInfo.getSupportedTypes()) {
                    if (str3.equalsIgnoreCase(str)) {
                        try {
                            arrayListA0t.add(mediaCodecInfo.getCapabilitiesForType(str3));
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        if (arrayListA0t.isEmpty()) {
            return null;
        }
        Iterator it = arrayListA0t.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (((MediaCodecInfo.CodecCapabilities) it.next()).isFeatureSupported(str2)) {
                z = true;
                break;
            }
        }
        return Boolean.valueOf(z);
    }

    public static HashMap A01(int i, long j) {
        HashMap map = new HashMap(3);
        map.put("update_description", "SETTINGS");
        AbstractC44810L6p.A1N("timestamp", map, j);
        AbstractC44810L6p.A1M("settings_update_id", map, i);
        return map;
    }

    public void A02(int i, Map map) {
        InterfaceC56158Rwx interfaceC56158Rwx;
        long jA06;
        AbstractC52316PkX abstractC52316PkX;
        String str;
        String str2;
        Boolean boolA00;
        Boolean boolA002;
        Boolean boolA003;
        Boolean boolA004;
        if (!A09 && !A08) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 33) {
                boolA002 = A00("video/av01", "hdr-editing");
                boolA00 = A00("video/hevc", "hdr-editing");
            } else {
                boolA00 = null;
                boolA002 = null;
            }
            String string = StrictModeDI.empty;
            String string2 = StrictModeDI.empty;
            if (boolA002 != null) {
                string2 = boolA002.toString();
            }
            map.put("is_av1_hdr_editing_supported", string2);
            String string3 = StrictModeDI.empty;
            if (boolA00 != null) {
                string3 = boolA00.toString();
            }
            map.put("is_hevc_hdr_editing_supported", string3);
            if (i2 >= 35) {
                boolA004 = A00("video/av01", "hlg-editing");
                boolA003 = A00("video/hevc", "hlg-editing");
            } else {
                boolA003 = null;
                boolA004 = null;
            }
            String string4 = StrictModeDI.empty;
            if (boolA004 != null) {
                string4 = boolA004.toString();
            }
            map.put("is_av1_hlg_editing_supported", string4);
            String string5 = StrictModeDI.empty;
            if (boolA003 != null) {
                string5 = boolA003.toString();
            }
            map.put("is_hevc_hlg_editing_supported", string5);
            Boolean boolValueOf = i2 >= 29 ? Boolean.valueOf(Q6F.A00("video/av01", 2, 512, true, false)) : null;
            String string6 = StrictModeDI.empty;
            if (boolValueOf != null) {
                string6 = boolValueOf.toString();
            }
            map.put("is_av1_hdr_supported", string6);
            Boolean boolValueOf2 = Boolean.valueOf(Q6F.A00("video/hevc", 2, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED, !"mediatek".equals(new C0GE().A01), false));
            if (boolValueOf2 != null) {
                string = boolValueOf2.toString();
            }
            map.put("is_hevc_hdr_supported", string);
        }
        if (i == 1) {
            if (!A09) {
                A09 = true;
                interfaceC56158Rwx = this.A01;
                jA06 = AbstractC165607oQ.A06(this);
                abstractC52316PkX = null;
                str = "optic_recording_info";
                str2 = "FRONT";
                interfaceC56158Rwx.Bgm(abstractC52316PkX, str, "CameraEventLoggerImpl", str2, abstractC52316PkX, map, jA06);
            }
        } else if (i == 0 && !A08) {
            A08 = true;
            interfaceC56158Rwx = this.A01;
            jA06 = AbstractC165607oQ.A06(this);
            abstractC52316PkX = null;
            str = "optic_recording_info";
            str2 = "BACK";
            interfaceC56158Rwx.Bgm(abstractC52316PkX, str, "CameraEventLoggerImpl", str2, abstractC52316PkX, map, jA06);
        }
        if (map.containsKey("is_realtime_timestamp_supported")) {
            this.A01.BpH(19, "recording_camera_produces_realtime_timestamps", String.valueOf(map.get("is_realtime_timestamp_supported")));
        }
    }

    public void A03(long j) throws ClassNotFoundException {
        String str;
        InterfaceC56158Rwx interfaceC56158Rwx = this.A01;
        String activeSessionId = interfaceC56158Rwx.getActiveSessionId();
        HashMap map = A0A;
        AnonymousClass001.A1E(activeSessionId, map, map.get(activeSessionId) != null ? AnonymousClass001.A01(map.get(activeSessionId)) + 1 : 1);
        HashMap map2 = A0B;
        if (!map2.containsKey(activeSessionId)) {
            AnonymousClass001.A1E(activeSessionId, map2, 0);
        }
        Map mapA3s = interfaceC56158Rwx.A3s();
        mapA3s.put("session_connect_count", String.valueOf(map.get(activeSessionId)));
        mapA3s.put("session_disconnect_count", String.valueOf(map2.get(activeSessionId)));
        int i = A05;
        A05 = i + 1;
        mapA3s.put("open_connections_count", String.valueOf(i));
        AtomicBoolean atomicBoolean = this.A03;
        mapA3s.put("has_connect_request", String.valueOf(atomicBoolean.get()));
        Boolean bool = A06;
        if (bool == null) {
            try {
                Class.forName("androidx.camera.extensions.impl.ExtensionVersionImpl", false, C18O.A0Q(this));
                bool = true;
                A06 = bool;
            } catch (ClassNotFoundException | NoClassDefFoundError unused) {
                bool = false;
                A06 = bool;
            }
        }
        mapA3s.put("has_camera_extensions", String.valueOf(bool.booleanValue()));
        if (Build.VERSION.SDK_INT > 30) {
            if (A07 == null) {
                try {
                    str = (String) Class.forName(AnonymousClass000.A00(60)).getMethod("get", String.class).invoke(null, "ro.camerax.extensions.enabled");
                } catch (Exception unused2) {
                    str = null;
                }
                A07 = str;
                if (TextUtils.isEmpty(str)) {
                    A07 = "none";
                }
            }
            mapA3s.put("has_camera_extensions_prop", A07);
        }
        mapA3s.put("timestamp", String.valueOf(j));
        interfaceC56158Rwx.BfJ(AbstractC165597oP.A00(442), "CameraEventLoggerImpl", mapA3s, AbstractC165607oQ.A06(this));
        atomicBoolean.set(true);
        interfaceC56158Rwx.Cmr(mapA3s);
    }

    public void A04(C53689QWx c53689QWx, int i, long j) {
        int i2;
        boolean zA1a;
        InterfaceC56158Rwx interfaceC56158Rwx = this.A01;
        InterfaceC22238AiI interfaceC22238AiIAdl = interfaceC56158Rwx.Adl();
        if (i != 0) {
            i2 = 0;
            if (i != 1) {
                i2 = -1;
            }
        } else {
            i2 = 1;
        }
        interfaceC22238AiIAdl.Cx0(i2);
        Map mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx, j);
        QYE qye = c53689QWx.A02;
        mapA17.put("camera_api", qye.A02(QYE.A01) == EnumC52151Pdb.CAMERA2 ? "2" : ConstantsKt.CAMERA_ID_BACK);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 33) {
            if (i3 >= 31) {
            }
            interfaceC56158Rwx.BfJ(AbstractC165597oP.A00(439), "CameraEventLoggerImpl", mapA17, AbstractC165607oQ.A06(this));
            interfaceC56158Rwx.Cmr(mapA17);
        }
        mapA17.put("hdr_hlg_supported", String.valueOf(qye.A02(QYE.A0P)));
        AbstractC93744aC.A1P("stream_use_case_video_call_supported", AbstractC50863Ofy.A13(QYE.A1A, qye).contains(5L), mapA17);
        mapA17.put("night_extension_supported", String.valueOf(qye.A02(QYE.A0D)));
        if (i3 >= 33) {
            boolean zA1a2 = AbstractC50864Ofz.A1a(QYE.A0W, qye);
            if (zA1a2) {
                AbstractC93744aC.A1P("preview_stabilization_api33_supported", zA1a2, mapA17);
            }
            if (i3 >= 34 && (zA1a = AbstractC50864Ofz.A1a(QYE.A0d, qye))) {
                AbstractC93744aC.A1P("hdr_jpegr_supported", zA1a, mapA17);
            }
        }
        interfaceC56158Rwx.BfJ(AbstractC165597oP.A00(439), "CameraEventLoggerImpl", mapA17, AbstractC165607oQ.A06(this));
        interfaceC56158Rwx.Cmr(mapA17);
    }

    public void A05(String str, String str2) {
        InterfaceC56158Rwx interfaceC56158Rwx = this.A01;
        Map mapA3s = interfaceC56158Rwx.A3s();
        mapA3s.put("previous_product_name", str);
        mapA3s.put("new_product_name", str2);
        interfaceC56158Rwx.BfJ(AbstractC165597oP.A00(446), "CameraEventLoggerImpl", mapA3s, AbstractC165607oQ.A06(this));
        interfaceC56158Rwx.Cmr(mapA3s);
    }
}
