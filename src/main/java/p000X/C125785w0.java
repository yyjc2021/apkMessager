package p000X;

import com.facebook.rsys.transport.gen.MetricIdentifiers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5w0 */
/* loaded from: classes4.dex */
public final class C125785w0 {
    public final C273418w A00 = C273318u.A00(100712);
    public final C125795w1 A01 = new C125795w1(TimeUnit.SECONDS);

    public static final EnumC125695vq A00(EnumC110885Ia enumC110885Ia) {
        C24750yX.A0G(enumC110885Ia, 0);
        switch (enumC110885Ia.ordinal()) {
            case 1:
                return EnumC125695vq.ADM;
            case 2:
            case 13:
            case 16:
            case 17:
            case 19:
            default:
                return EnumC125695vq.GCM;
            case 3:
                return EnumC125695vq.NNA;
            case 4:
                return EnumC125695vq.MQTT;
            case 5:
                return EnumC125695vq.MQTT_PUSH;
            case 6:
                return EnumC125695vq.FBNS;
            case 7:
                return EnumC125695vq.MMS;
            case 8:
                return EnumC125695vq.FBNS_LITE;
            case 9:
                return EnumC125695vq.INTEGRATION_TEST;
            case 10:
                return EnumC125695vq.SMS_DEFAULT_APP;
            case 11:
                return EnumC125695vq.SMS_READONLY_MODE;
            case 12:
                return EnumC125695vq.TINCAN;
            case 14:
                return EnumC125695vq.ZP;
            case 15:
                return EnumC125695vq.GRAPH_API;
            case 18:
                return EnumC125695vq.UNSENT_MESSAGE_DELTA;
            case 20:
                return EnumC125695vq.INTERNAL_TEST;
        }
    }

    public final void A01(EnumC78313kS enumC78313kS, Boolean bool, Long l, String str, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        if (l != null) {
            long jLongValue = l.longValue();
            C125795w1 c125795w1 = this.A01;
            MetricIdentifiers metricIdentifiers = (MetricIdentifiers) c125795w1.A01.get(Long.valueOf(jLongValue));
            if (metricIdentifiers != null) {
                if (str == null) {
                    str = metricIdentifiers.sharedCallId;
                }
                String str2 = metricIdentifiers.transactionId;
                String str3 = metricIdentifiers.messageType;
                if (str2 != null) {
                    linkedHashMap.put("transaction_id", str2);
                }
                if (str3 != null) {
                    linkedHashMap.put("message_type", str3);
                }
            }
        }
        AbstractC78323kT.A00(enumC78313kS, bool, null, str, linkedHashMap);
    }
}
