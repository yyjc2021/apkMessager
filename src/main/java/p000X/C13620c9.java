package p000X;

import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0c9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C13620c9 extends AbstractC13570c4 {
    public String A04;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String[] A0E;
    public String[] A0F;
    public long A02 = -1;
    public long A01 = -1;
    public long A00 = -1;
    public long A03 = -1;
    public String A05 = null;
    public List A0D = null;

    @Override // p000X.AbstractC13570c4
    public void A00(JSONObject jSONObject) {
        super.A00(jSONObject);
        try {
            if (this.A08 != null) {
                JSONArray jSONArray = new JSONArray();
                for (String str : this.A08.split("\n")) {
                    jSONArray.put(str);
                }
                jSONObject.put("native_stack_trace", jSONArray);
            }
            if (this.A0A != null) {
                JSONArray jSONArray2 = new JSONArray();
                for (String str2 : this.A0A.split("\n")) {
                    jSONArray2.put(str2);
                }
                jSONObject.put("render_thread_native_stack_trace", jSONArray2);
            }
            Object obj = this.A0B;
            if (obj != null) {
                jSONObject.put("render_thread_sched_stat", obj);
            }
            Object obj2 = this.A09;
            if (obj2 != null) {
                jSONObject.put("render_thread_cpu_usage", obj2);
            }
            Object obj3 = this.A07;
            if (obj3 != null) {
                jSONObject.put("litho_layout_thread_name", obj3);
            }
            if (this.A0E != null) {
                JSONArray jSONArray3 = new JSONArray();
                for (String str3 : this.A0E) {
                    jSONArray3.put(str3);
                }
                jSONObject.put("litho_layout_thread_stack", jSONArray3);
            }
            Object obj4 = this.A06;
            if (obj4 != null) {
                jSONObject.put("memory_red_java", obj4);
            }
            Object obj5 = this.A0C;
            if (obj5 != null) {
                jSONObject.put("memory_red_system", obj5);
            }
            Object obj6 = this.A04;
            if (obj6 != null) {
                jSONObject.put("memory_red_address_space", obj6);
            }
            long j = this.A02;
            if (j != -1) {
                jSONObject.put("swap_total", j);
            }
            long j2 = this.A01;
            if (j2 != -1) {
                jSONObject.put("swap_free", j2);
            }
            long j3 = this.A00;
            if (j3 != -1) {
                jSONObject.put("swap_cached", j3);
            }
            long j4 = this.A03;
            if (j4 != -1) {
                jSONObject.put("vm_swap", j4);
            }
            if (this.A0F != null) {
                JSONArray jSONArray4 = new JSONArray();
                for (String str4 : this.A0F) {
                    if (str4 != null) {
                        jSONArray4.put(str4);
                    }
                }
                jSONObject.put("memory_pressure", jSONArray4);
            }
            Object obj7 = this.A05;
            if (obj7 != null) {
                jSONObject.put("endpoint", obj7);
            }
            List list = this.A0D;
            if (list == null || list.isEmpty()) {
                return;
            }
            JSONArray jSONArray5 = new JSONArray();
            for (C32r c32r : this.A0D) {
                if (c32r != null) {
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    jSONObjectA15.put("marker_id", c32r.A01());
                    jSONObjectA15.put("instance_key", c32r.A00());
                    jSONObjectA15.put("age_ns", c32r.A02());
                    jSONArray5.put(jSONObjectA15);
                }
            }
            jSONObject.put("qpl_events", jSONArray5);
        } catch (Throwable unused) {
        }
    }
}
