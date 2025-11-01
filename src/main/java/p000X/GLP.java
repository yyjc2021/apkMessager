package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public final class GLP {
    public String A00;
    public final C273418w A01 = AbstractC93734aB.A0d();
    public final Map A02 = C18N.A10();
    public final Map A03 = C18N.A10();

    public static final String A00() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("");
        sbA0k.append(':');
        sbA0k.append("LANDING_STATE");
        sbA0k.append(':');
        return AbstractC93734aB.A1A(sbA0k, 1);
    }

    public final synchronized void A01(EnumC32514FNq enumC32514FNq, FO6 fo6, FbUserSession fbUserSession, String str, int i, int i2, long j) {
        AbstractC93754aD.A1K(fbUserSession, fo6);
        C24750yX.A0G(enumC32514FNq, 5);
        if (this.A00 != null) {
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A01(), C18M.A00(2120));
            if (c62112rgA0A.isSampled()) {
                long jA00 = C273418w.A00(this.A01);
                String strA00 = A00();
                Long l = (Long) this.A02.remove(strA00);
                if (l != null) {
                    long jLongValue = jA00 - l.longValue();
                    Map map = this.A03;
                    Long l2 = (Long) map.remove(AbstractC10760Rg.A0Z(strA00, ":fetching_latency"));
                    long jLongValue2 = l2 != null ? l2.longValue() : jLongValue;
                    Long l3 = (Long) map.remove(AbstractC10760Rg.A0Z(strA00, ":network_latency"));
                    String str2 = this.A00;
                    if (str2 == null) {
                        str2 = "";
                    }
                    AbstractC93734aB.A1L(c62112rgA0A, str2);
                    c62112rgA0A.A7f("surface", "broadcast_flow");
                    c62112rgA0A.A5q(enumC32514FNq, "client_type");
                    c62112rgA0A.A6X("latency_ms", Long.valueOf(jLongValue2));
                    C62112rg.A07(c62112rgA0A, "load_status", i);
                    c62112rgA0A.A5q(fo6, "sheet_state");
                    c62112rgA0A.A0H("ui_section");
                    c62112rgA0A.A6X("num_results", C18N.A0l(i2));
                    c62112rgA0A.A7f("error_message", str);
                    c62112rgA0A.A6X("internet_speed", Long.valueOf(j));
                    c62112rgA0A.A6X("network_latency", l3);
                    c62112rgA0A.A6X("e2e_latency", Long.valueOf(jLongValue));
                    c62112rgA0A.A6X("battery_level", null);
                    c62112rgA0A.A5N("is_charging", null);
                    c62112rgA0A.A5q(null, AnonymousClass000.A00(75));
                    c62112rgA0A.A5q(null, "disk_space_condition");
                    c62112rgA0A.A5N(AnonymousClass000.A00(306), null);
                    c62112rgA0A.A6X(AnonymousClass000.A00(204), null);
                    c62112rgA0A.A6X("low_memory_threshold", null);
                    c62112rgA0A.A6X("device_total_memory", null);
                    c62112rgA0A.A6X("network_upload_speed", null);
                    c62112rgA0A.A6X("last_e2e_latency", null);
                    c62112rgA0A.A6X("last_network_latency", null);
                    c62112rgA0A.A6X("last_latency_ms", null);
                    c62112rgA0A.A6X("mqtt_keepalive_latency", null);
                    c62112rgA0A.A6X(C18M.A00(1819), null);
                    c62112rgA0A.A6X(C18M.A00(1822), null);
                    c62112rgA0A.A6X("last_mqtt_keepalive_latency", null);
                    c62112rgA0A.A6X("last_mqtt_connect_latency", null);
                    c62112rgA0A.A6X("last_mqtt_publish_latency", null);
                    c62112rgA0A.Beo();
                }
            }
        }
    }

    public final synchronized void A02(FO6 fo6) {
        C24750yX.A0G(fo6, 1);
        if (this.A00 != null) {
            String strA00 = A00();
            Long l = (Long) this.A02.get(strA00);
            if (l != null) {
                this.A03.put(AbstractC10760Rg.A0Z(strA00, ":fetching_latency"), Long.valueOf(C273418w.A00(this.A01) - l.longValue()));
            }
        }
    }

    public final synchronized void A03(FO6 fo6) {
        C24750yX.A0G(fo6, 1);
        if (this.A00 != null) {
            String strA00 = A00();
            Long l = (Long) this.A02.get(strA00);
            if (l != null) {
                this.A03.put(AbstractC10760Rg.A0Z(strA00, ":network_latency"), Long.valueOf(C273418w.A00(this.A01) - l.longValue()));
            }
        }
    }

    public final synchronized void A04(FO6 fo6, FbUserSession fbUserSession) {
        AbstractC93754aD.A1K(fbUserSession, fo6);
        if (this.A00 != null) {
            long jA00 = C273418w.A00(this.A01);
            Long lValueOf = Long.valueOf(jA00);
            Map map = this.A02;
            map.put(A00(), lValueOf);
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                if (AnonymousClass001.A07(C18P.A0g(itA12)) < jA00) {
                    itA12.remove();
                }
            }
        }
    }
}
