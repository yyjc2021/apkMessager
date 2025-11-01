package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Map;

/* renamed from: X.05I */
/* loaded from: classes.dex */
public abstract class C05I {
    public static final C05M A00;
    public static final C05M A01;
    public static final C05M A02;
    public static final C05M A03;
    public static final Map A04;
    public static final C05M A05;
    public static final C05M A06;
    public static final C05M A07;
    public static final C05M A08;
    public static final C05M A09;
    public static final C05M A0A;
    public static final C05M A0B;

    static {
        C05M c05m = new C05M(AbstractC16250gj.A1D(new C05J("myAnnotationString1", 20), new C05J("myAnnotationString2", 50), new C0KS("myAnnotationInt") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C05J("myAnnotationString3", 50)), AbstractC16250gj.A1D("point1", "point2"), 196609, 5);
        A06 = c05m;
        C05M c05m2 = new C05M(AbstractC16250gj.A1D(new C05J("effect_session_id", 40), new C05J("delivery_session_id", 40), new C05J("onecamera_active_session_id", 50), new C05J("product_session_id", 40), new C05J("product_name", 35), new C05J("effect_id", 20), new C05J("effect_instance_id", 20)), null, 16321564, 4);
        A07 = c05m2;
        C05M c05m3 = new C05M(AbstractC16250gj.A1D(new C05J("camera_destination", 14), new C05J("camera_session_id", 48), new C05J("creation_session", 48)), null, 17638868, 1);
        A08 = c05m3;
        C05M c05m4 = new C05M(null, null, 838599736, 1);
        A09 = c05m4;
        C05M c05m5 = new C05M(AbstractC16250gj.A1D(new C05J("ann_avail_mem_at_start", 13), new C05J("ann_zero", 4), new C05J("cp_low_on_memory", 14)), null, 16323880, 4);
        A05 = c05m5;
        C05M c05m6 = new C05M(AbstractC16250gj.A1D(new C05J("localCallId", 36), new C05J("signaling_id", 10), new C05J("shared_call_id", 80), new C05J("call_trigger", 60), new C05J("is_connected", 1), new C0KS("isOutgoing") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("is_first_call_after_initialization") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }), null, 144192964, 3);
        A03 = c05m6;
        C05M c05m7 = new C05M(AbstractC16250gj.A1D(new C05J("send_trigger", 30), new C05J("ps2s_last_error", 30), new C05J("ps2s_send_attribution", 30), new C05J("message_send_binder", 30), new C0KS("is_e2ee") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_transport_type") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_did_retry_send") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_thread_type") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_h_s") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_a_s") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_m_s") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_d_s") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_h_s_e") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_a_s_e") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_m_s_e") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_d_s_e") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_active_sends_at_trace_start") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("ps2s_publish_retry_count") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }), null, 936451789, 20);
        A02 = c05m7;
        C05M c05m8 = new C05M(AbstractC16250gj.A1D(new C05J("last_error", 40), new C05J("send_attribution", 30), new C0KS(TraceFieldType.TransportType) { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("did_retry_send") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("thread_type") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("active_sends_at_trace_start") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("task_system_retry_send_trace") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }), null, 549265716, 20);
        A0B = c05m8;
        C05M c05m9 = new C05M(AbstractC16250gj.A1D(new C05J("step", 50), new C05J("send_entry_point", 20), new C05J("thread_type", 30), new C05J("app_session_id", 50), new C0KS("h_s") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("a_s") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("m_s") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("d_s") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("h_s_e") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("a_s_e") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("m_s_e") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("d_s_e") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("thread_id") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("pending_task_count") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("tam_current_pending_tasks") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }), null, 936447229, 20);
        A01 = c05m9;
        C05M c05m10 = new C05M(AbstractC16250gj.A1D(new C05J("ai", 4), new C05J("at", 2), new C05J("ec", 8), new C05J(TraceFieldType.ErrorDomain, 40), new C05J("log_entry_point", 10), new C05J("send_attribution", 30), new C05J("step", 30), new C05J("ttype", 4), new C05J("trace_id", 23), new C0KS("h_s_publish") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("a_s_publish") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("d_s_publish") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("m_s_publish") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("h_s_encrypt") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("a_s_encrypt") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("m_s_encrypt") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("d_s_encrypt") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("h_s_upload") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("a_s_upload") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("d_s_upload") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }, new C0KS("m_s_upload") { // from class: X.05K
            public C05K(String str) {
                super(Integer.class, str, 5);
            }
        }), null, 919808481, 20);
        A00 = c05m10;
        C05M c05m11 = new C05M(AbstractC16250gj.A1D(new C05J("ai", 4), new C05J("at", 2), new C05J("ec", 8), new C05J(TraceFieldType.ErrorDomain, 40), new C05J("log_entry_point", 10), new C05J("send_attribution", 30), new C05J("step", 30), new C05J("ttype", 4), new C05J("trace_id", 23)), null, 919808481, 5);
        A0A = c05m11;
        A04 = C05A.A0D(new C03R(c05m.A05.getValue(), c05m), new C03R(c05m2.A05.getValue(), c05m2), new C03R(c05m3.A05.getValue(), c05m3), new C03R(c05m4.A05.getValue(), c05m4), new C03R(c05m6.A05.getValue(), c05m6), new C03R(c05m9.A05.getValue(), c05m9), new C03R(c05m7.A05.getValue(), c05m7), new C03R(c05m8.A05.getValue(), c05m8), new C03R(c05m10.A05.getValue(), c05m10), new C03R(c05m11.A05.getValue(), c05m11), new C03R(c05m5.A05.getValue(), c05m5));
    }
}
