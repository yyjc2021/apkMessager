package p000X;

import android.content.Context;
import android.os.health.HealthStats;
import android.os.health.PackageHealthStats;
import android.os.health.PidHealthStats;
import android.os.health.ProcessHealthStats;
import android.os.health.ServiceHealthStats;
import android.os.health.SystemHealthManager;
import android.os.health.TimerStat;
import android.os.health.UidHealthStats;
import android.util.SparseArray;
import com.facebook.inject.FbInjector;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NN1 {
    public final SystemHealthManager A01 = (SystemHealthManager) ((Context) AbstractC272018e.A07(FbInjector.A00(), 66026)).getSystemService(AbstractC93724aA.A00(1628));
    public SparseArray A00 = AbstractC36435HSq.A0f();

    public NN1() throws IllegalAccessException, IllegalArgumentException {
        A02(UidHealthStats.class);
        A02(PidHealthStats.class);
        A02(ProcessHealthStats.class);
        A02(PackageHealthStats.class);
        A02(ServiceHealthStats.class);
    }

    private String A00(int i) {
        String str = (String) this.A00.get(i, AbstractC10760Rg.A0Z("Constant_", Integer.toString(i)));
        return str == null ? "" : str;
    }

    public static JSONObject A01(HealthStats healthStats, NN1 nn1) throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        for (int i = 0; i < healthStats.getMeasurementKeyCount(); i++) {
            int measurementKeyAt = healthStats.getMeasurementKeyAt(i);
            jSONObjectA15.put(nn1.A00(measurementKeyAt), healthStats.getMeasurement(measurementKeyAt));
        }
        for (int i2 = 0; i2 < healthStats.getTimerKeyCount(); i2++) {
            int timerKeyAt = healthStats.getTimerKeyAt(i2);
            TimerStat timer = healthStats.getTimer(timerKeyAt);
            String strA00 = nn1.A00(timerKeyAt);
            if (timer != null) {
                jSONObjectA15.put(AbstractC10760Rg.A0Z(strA00, ".count"), timer.getCount());
                jSONObjectA15.put(AbstractC10760Rg.A0Z(strA00, ".time"), timer.getTime());
            }
        }
        for (int i3 = 0; i3 < healthStats.getMeasurementsKeyCount(); i3++) {
            int measurementsKeyAt = healthStats.getMeasurementsKeyAt(i3);
            Map<String, Long> measurements = healthStats.getMeasurements(measurementsKeyAt);
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            if (measurements != null) {
                Iterator itA12 = AnonymousClass001.A12(measurements);
                while (itA12.hasNext()) {
                    AbstractC44813L6s.A1C(itA12, jSONObjectA152);
                }
            }
            jSONObjectA15.put(nn1.A00(measurementsKeyAt), jSONObjectA152);
        }
        for (int i4 = 0; i4 < healthStats.getTimersKeyCount(); i4++) {
            int timersKeyAt = healthStats.getTimersKeyAt(i4);
            Map<String, TimerStat> timers = healthStats.getTimers(timersKeyAt);
            JSONObject jSONObjectA153 = AnonymousClass001.A15();
            if (timers != null) {
                Iterator itA122 = AnonymousClass001.A12(timers);
                while (itA122.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA122);
                    jSONObjectA153.put(AbstractC10760Rg.A0Z(AnonymousClass001.A0j(entryA13), ".count"), ((TimerStat) entryA13.getValue()).getCount());
                    jSONObjectA153.put(AbstractC10760Rg.A0Z(AnonymousClass001.A0j(entryA13), ".time"), ((TimerStat) entryA13.getValue()).getTime());
                }
            }
            jSONObjectA15.put(nn1.A00(timersKeyAt), jSONObjectA153);
        }
        for (int i5 = 0; i5 < healthStats.getStatsKeyCount(); i5++) {
            int statsKeyAt = healthStats.getStatsKeyAt(i5);
            Map<String, HealthStats> stats = healthStats.getStats(statsKeyAt);
            JSONObject jSONObjectA154 = AnonymousClass001.A15();
            if (stats != null) {
                Iterator itA123 = AnonymousClass001.A12(stats);
                while (itA123.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA123);
                    jSONObjectA154.put(AnonymousClass001.A0j(entryA132), A01((HealthStats) entryA132.getValue(), nn1));
                }
            }
            jSONObjectA15.put(nn1.A00(statsKeyAt), jSONObjectA154);
        }
        return jSONObjectA15;
    }

    private void A02(Class cls) throws IllegalAccessException, IllegalArgumentException {
        for (Field field : cls.getDeclaredFields()) {
            if (field.getType().isAssignableFrom(Integer.TYPE)) {
                try {
                    this.A00.put(field.getInt(null), field.getName());
                } catch (IllegalAccessException e) {
                    AbstractC19000nL.A04("BugReporterHealthStats", "Failed to get field value during constant name population", e);
                }
            }
        }
    }
}
