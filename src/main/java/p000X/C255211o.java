package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.11o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C255211o {
    public static final AtomicLong A0C = new AtomicLong(0);
    public long A00;
    public long A01;
    public long A02;
    public Context A03;
    public InterfaceC12540aG A04;
    public C10V A05;
    public InterfaceC09660Lx A06;
    public C07900Ct A07;
    public C256512b A08;
    public C256712d A09;
    public String A0A;
    public String A0B;

    public static C56332fO A00(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "mqtt_client_network_trace"), 154);
    }

    public static C56332fO A01(InterfaceC12540aG interfaceC12540aG) {
        return new C56332fO(C1NF.A00((C1NF) interfaceC12540aG, C1OD.A02, "mqtt_unified_client_disconnect"), 156);
    }

    public static void A02(NetworkInfo networkInfo, C255211o c255211o, Map map) {
        if (networkInfo != null) {
            String string = networkInfo.getState().toString();
            String typeName = networkInfo.getTypeName();
            if (typeName == null) {
                typeName = "";
            }
            String subtypeName = networkInfo.getSubtypeName();
            if (subtypeName == null) {
                subtypeName = "";
            }
            String extraInfo = networkInfo.getExtraInfo();
            if (extraInfo == null) {
                extraInfo = "";
            }
            map.put("network_state", string);
            map.put(TraceFieldType.NetworkType, typeName);
            map.put("network_subtype", subtypeName);
            map.put("network_extra_info", extraInfo);
        } else {
            map.put("network_info", StrictModeDI.empty);
        }
        map.put("is_in_idle_mode", Boolean.toString(c255211o.A09.A05()));
    }

    public static void A03(C0Ma c0Ma, C255211o c255211o) {
        NetworkInfo networkInfoA02 = c255211o.A09.A02();
        c0Ma.A0A("os_connectivity", Boolean.valueOf(networkInfoA02 != null && networkInfoA02.isConnected()));
        c0Ma.Beo();
    }

    public static void A04(C0Ma c0Ma, String str, long j) {
        c0Ma.A0B("session_id", Long.valueOf(j));
        c0Ma.A0C("connection_state", str);
        c0Ma.A0C("client_type", "whistle_android");
    }

    public static void A05(Map map, long j) {
        map.put("network_session_id", Long.toString(j));
    }

    public void A06(NetworkInfo networkInfo, C11L c11l, C11L c11l2, String str, String str2, String str3, long j, boolean z) {
        HashMap mapA01 = C10W.A01("act", str, "running", String.valueOf(z));
        mapA01.put("process_id", Long.toString(this.A01));
        mapA01.put("thread_id", Long.toString(Thread.currentThread().getId()));
        if (str2 != null) {
            mapA01.put("mqtt_persistence_string", str2);
        }
        A05(mapA01, j);
        A02(networkInfo, this, mapA01);
        if (!TextUtils.isEmpty(str3)) {
            mapA01.put("calr", str3);
        }
        if (c11l.A04()) {
            mapA01.put("flg", String.valueOf(c11l.A03()));
        }
        if (c11l2.A04()) {
            mapA01.put("sta_id", String.valueOf(c11l2.A03()));
        }
        A0H("mqtt_service_state", mapA01);
    }

    public void A07(NetworkInfo networkInfo, C11L c11l, String str, int i, long j, long j2, long j3) {
        HashMap mapA01 = C10W.A01("timespan_ms", String.valueOf(j), TraceFieldType.Port, String.valueOf(i), "he_state", str);
        if (c11l.A04()) {
            String string = c11l.A03().toString();
            if (((Throwable) c11l.A03()).getCause() != null) {
                string = AbstractC10760Rg.A0k(string, " Caused by: ", ((Throwable) c11l.A03()).getCause().toString());
            }
            mapA01.put("error_message", string);
        }
        mapA01.put("mqtt_session_id", Long.toString(j2));
        A05(mapA01, j3);
        A02(networkInfo, this, mapA01);
        A0H("mqtt_socket_connect", mapA01);
    }

    public void A08(Long l, Long l2, String str, String str2, long j) {
        InterfaceC12540aG interfaceC12540aG = this.A04;
        if (interfaceC12540aG != null) {
            C56332fO c56332fOA00 = AbstractC47005MaS.A00(interfaceC12540aG);
            if (C0JZ.A00(c56332fOA00)) {
                c56332fOA00.A0C("event_type", "incoming_publish");
                A04(c56332fOA00, str, j);
                c56332fOA00.A0C("topic", str2);
                c56332fOA00.A0B(TraceFieldType.QoS, l);
                c56332fOA00.A0B("payload_size", l2);
                A03(c56332fOA00, this);
            }
        }
    }

    public void A09(Long l, String str, String str2, long j, long j2) {
        InterfaceC12540aG interfaceC12540aG = this.A04;
        if (interfaceC12540aG != null) {
            C56332fO c56332fOA00 = MaR.A00(interfaceC12540aG);
            if (C0JZ.A00(c56332fOA00)) {
                c56332fOA00.A0C("event_type", "connect");
                A04(c56332fOA00, str, j);
                c56332fOA00.A0B(TraceFieldType.Duration, l);
                c56332fOA00.A0C("error", str2);
                c56332fOA00.A0B("attempt_number", Long.valueOf(j2));
                A03(c56332fOA00, this);
            }
        }
    }

    public void A0A(String str, int i, int i2, int i3, int i4, long j, long j2) {
        A0H("mqtt_publish_debug", C10W.A01("result", "success", "operation", str, TraceFieldType.QoS, Integer.toString(i), TraceFieldType.MsgId, Integer.toString(i2), "original_ops_id", Integer.toString(i3), "timespan_ms", Long.toString(j), "retry_cnt", Integer.toString(i4), "mqtt_session_id", Long.toString(j2)));
    }

    public void A0B(String str, long j) {
        HashMap mapA01 = C10W.A01("operation", str, "timespan_ms", Long.toString(j));
        A02(this.A09.A03(), this, mapA01);
        A0H("mqtt_publish_arrive_processing_latency", mapA01);
    }

    public void A0C(String str, String str2, long j, long j2, boolean z) {
        InterfaceC12540aG interfaceC12540aG = this.A04;
        if (interfaceC12540aG != null) {
            C56332fO c56332fOA01 = A01(interfaceC12540aG);
            if (C0JZ.A00(c56332fOA01)) {
                c56332fOA01.A0C("event_type", z ? "client_disconnect" : "server_disconnect");
                A04(c56332fOA01, str, j);
                c56332fOA01.A0B(TraceFieldType.Duration, Long.valueOf(j2));
                c56332fOA01.A0C("error", str2);
                A03(c56332fOA01, this);
            }
        }
    }

    public void A0D(String str, String str2, String str3) {
        InterfaceC12540aG interfaceC12540aG = this.A04;
        if (interfaceC12540aG != null) {
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
                return;
            }
            C56332fO c56332fOA00 = A00(interfaceC12540aG);
            C0JZ c0jz = c56332fOA00.A00;
            if (c0jz.isSampled()) {
                c0jz.A69("start_service", 2);
                c56332fOA00.A00.A69("end_service", 1);
                c56332fOA00.A0B("raw_client_ts_ms", AnonymousClass002.A06());
                if (TextUtils.isEmpty(str)) {
                    str = null;
                }
                c56332fOA00.A0C("trace_id", str);
                if (TextUtils.isEmpty(str2)) {
                    str2 = null;
                }
                c56332fOA00.A0C(TraceFieldType.RequestID, str2);
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                c56332fOA00.A0C("edge_id", str3);
                c56332fOA00.Beo();
            }
        }
    }

    public void A0E(String str, String str2, String str3) {
        InterfaceC12540aG interfaceC12540aG = this.A04;
        if (interfaceC12540aG != null) {
            if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
                return;
            }
            C56332fO c56332fOA00 = A00(interfaceC12540aG);
            C0JZ c0jz = c56332fOA00.A00;
            if (c0jz.isSampled()) {
                c0jz.A69("start_service", 1);
                c56332fOA00.A00.A69("end_service", 2);
                c56332fOA00.A0B("raw_client_ts_ms", AnonymousClass002.A06());
                if (TextUtils.isEmpty(str)) {
                    str = null;
                }
                c56332fOA00.A0C("trace_id", str);
                if (TextUtils.isEmpty(str2)) {
                    str2 = null;
                }
                c56332fOA00.A0C(TraceFieldType.RequestID, str2);
                if (TextUtils.isEmpty(str3)) {
                    str3 = null;
                }
                c56332fOA00.A0C("edge_id", str3);
                c56332fOA00.Beo();
            }
        }
    }

    public void A0F(String str, String str2, String str3, long j, long j2, long j3, long j4, boolean z) {
        InterfaceC12540aG interfaceC12540aG = this.A04;
        if (interfaceC12540aG != null) {
            C56332fO c56332fOA00 = AbstractC47006MaT.A00(interfaceC12540aG);
            if (C0JZ.A00(c56332fOA00)) {
                c56332fOA00.A0C("event_type", "outgoing_publish");
                A04(c56332fOA00, str, j);
                c56332fOA00.A0C("topic", str2);
                c56332fOA00.A0B(TraceFieldType.QoS, Long.valueOf(j2));
                c56332fOA00.A0B("payload_size", Long.valueOf(j3));
                c56332fOA00.A0B(TraceFieldType.Duration, Long.valueOf(j4));
                c56332fOA00.A0A("acked", Boolean.valueOf(z));
                c56332fOA00.A0C("error", str3);
                A03(c56332fOA00, this);
            }
        }
    }

    public void A0G(String str, String str2, Throwable th, int i, int i2, int i3, int i4, long j) {
        HashMap mapA01 = C10W.A01("result", str, "operation", str2, TraceFieldType.QoS, Integer.toString(i), TraceFieldType.MsgId, Integer.toString(i2), "original_ops_id", Integer.toString(i3), "retry_cnt", Integer.toString(i4), "mqtt_session_id", Long.toString(j));
        if (th != null) {
            mapA01.put("error_message", th.toString());
        }
        A0H("mqtt_publish_debug", mapA01);
    }

    public void A0H(String str, Map map) {
        map.put("service_name", this.A0B);
        map.put("service_session_id", Long.toString(this.A02));
        map.put("process_id", Long.toString(this.A01));
        map.put("logger_object_id", Long.toString(this.A00));
        if (!map.containsKey("network_session_id")) {
            map.put("network_session_id", Long.toString(C256712d.A00(this.A09)));
        }
        String str2 = this.A0A;
        C10U c10u = new C10U();
        c10u.A07 = AnonymousClass001.A0w();
        C11M.A01(str);
        C11M.A01(str2);
        c10u.A00 = System.currentTimeMillis();
        c10u.A05 = str;
        c10u.A04 = str2;
        c10u.A03 = "Unknown";
        c10u.A02 = "Unknown";
        c10u.A01 = "Unknown";
        c10u.A06 = "Unknown";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c10u.A04(map);
        this.A05.Cqe(c10u);
    }
}
