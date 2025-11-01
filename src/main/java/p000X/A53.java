package p000X;

import com.facebook.quicklog.PointEditor;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A53 {
    public final Map A02 = AnonymousClass001.A0w();
    public final Map A03 = AnonymousClass001.A0w();
    public Long A00 = null;
    public final C0M4 A01 = C271818c.A00(65687);

    public static void A00(A53 a53, Long l, String str) {
        if (l != null) {
            a53.A00 = l;
            ((UserFlowLogger) a53.A01.get()).flowMarkPoint(l.longValue(), str);
        }
    }

    public static void A01(A53 a53, Long l, String str, String str2) {
        if (l != null) {
            Long l2 = a53.A00;
            if (l.equals(l2)) {
                l2 = null;
            }
            a53.A00 = l2;
            UserFlowLogger userFlowLogger = (UserFlowLogger) a53.A01.get();
            long jLongValue = l.longValue();
            if (str != null) {
                userFlowLogger.flowEndFail(jLongValue, str, str2);
            } else {
                userFlowLogger.flowEndSuccess(jLongValue);
            }
        }
    }

    public PointEditor A02(Integer num, String str) {
        Long l;
        if (num.intValue() == 0 || (l = (Long) this.A03.get(num)) == null) {
            return null;
        }
        this.A00 = l;
        return ((UserFlowLogger) this.A01.get()).markPointWithEditor(l.longValue(), str);
    }

    public void A03(EnumC39891Iwa enumC39891Iwa, String str) {
        A00(this, (Long) this.A02.get(enumC39891Iwa), str);
    }

    public void A04(EnumC39891Iwa enumC39891Iwa, String str) {
        Map map = this.A02;
        Long l = (Long) map.get(enumC39891Iwa);
        if (l != null) {
            this.A00 = l;
            return;
        }
        C0M4 c0m4 = this.A01;
        Long lValueOf = Long.valueOf(((UserFlowLogger) c0m4.get()).generateNewFlowId(enumC39891Iwa.f2271id));
        UserFlowLogger userFlowLogger = (UserFlowLogger) c0m4.get();
        long jLongValue = lValueOf.longValue();
        UserFlowConfig userFlowConfig = new UserFlowConfig(str, false);
        userFlowConfig.mTtlMs = LocationComponentOptions.STALE_STATE_DELAY_MS;
        userFlowLogger.flowStartIfNotOngoing(jLongValue, userFlowConfig);
        this.A00 = lValueOf;
        map.put(enumC39891Iwa, lValueOf);
    }

    public void A05(EnumC39891Iwa enumC39891Iwa, String str, String str2) {
        Long l = (Long) this.A02.get(enumC39891Iwa);
        if (l != null) {
            this.A00 = l;
            ((UserFlowLogger) this.A01.get()).flowAnnotate(l.longValue(), str, str2);
        }
    }
}
