package p000X;

import android.os.health.HealthStats;
import android.os.health.PackageHealthStats;
import android.os.health.PidHealthStats;
import android.os.health.ProcessHealthStats;
import android.os.health.ServiceHealthStats;
import android.os.health.TimerStat;
import android.os.health.UidHealthStats;
import android.util.Log;
import android.util.SparseArray;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.0eB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14790eB extends AbstractC14600ds {
    public static final SparseArray A00 = new SparseArray();
    public String dataType;
    public SparseArray measurement = new SparseArray();
    public SparseArray timer = new SparseArray();
    public SparseArray measurements = new SparseArray();
    public SparseArray timers = new SparseArray();
    public SparseArray stats = new SparseArray();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C14790eB c14790eB = (C14790eB) obj;
                String str = this.dataType;
                String str2 = c14790eB.dataType;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                if (!AbstractC14690e1.A01(this.measurement, c14790eB.measurement) || !AbstractC14690e1.A01(this.measurements, c14790eB.measurements) || !AbstractC14690e1.A01(this.timer, c14790eB.timer) || !AbstractC14690e1.A01(this.timers, c14790eB.timers) || !AbstractC14690e1.A01(this.stats, c14790eB.stats)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.AbstractC14600ds
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C14790eB A08(C14790eB c14790eB, C14790eB c14790eB2) {
        if (c14790eB2 == null) {
            c14790eB2 = new C14790eB();
        }
        c14790eB2.dataType = this.dataType;
        if (c14790eB == null || AnonymousClass001.A07(this.measurement.get(10001, 0L)) - AnonymousClass001.A07(c14790eB.measurement.get(10001, 0L)) < 0) {
            c14790eB2.A0A(this);
            return c14790eB2;
        }
        String str = c14790eB.dataType;
        String str2 = this.dataType;
        if (str != null ? !str.equals(str2) : str2 != null) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Attempting to subtract different types of HealthStatMetrics: ", str2, " and ", str));
        }
        A04(this.measurement, c14790eB.measurement, c14790eB2.measurement, -1);
        A06(this, c14790eB, c14790eB2, -1);
        return c14790eB2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.AbstractC14600ds
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public C14790eB A09(C14790eB c14790eB, C14790eB c14790eB2) {
        if (c14790eB2 == null) {
            c14790eB2 = new C14790eB();
        }
        c14790eB2.dataType = this.dataType;
        if (c14790eB == null) {
            c14790eB2.A0A(this);
            return c14790eB2;
        }
        String str = c14790eB.dataType;
        String str2 = this.dataType;
        if (str != null ? !str.equals(str2) : str2 != null) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Attempting to add different types of HealthStatMetrics: ", str2, " and ", str));
        }
        A04(this.measurement, c14790eB.measurement, c14790eB2.measurement, 1);
        A06(this, c14790eB, c14790eB2, 1);
        return c14790eB2;
    }

    public static Object A02(int i, Object obj, Object obj2) {
        Object obj3;
        long j;
        if (obj instanceof Long) {
            return Long.valueOf(AnonymousClass001.A07(obj) + (obj2 == null ? 0L : i * AnonymousClass001.A07(obj2)));
        }
        if (obj instanceof C14780eA) {
            C14780eA c14780eA = (C14780eA) obj;
            C14780eA c14780eA2 = (C14780eA) obj2;
            C14780eA c14780eA3 = new C14780eA();
            if (obj2 == null) {
                c14780eA3.A00 = c14780eA.A00;
                j = c14780eA.A01;
            } else {
                c14780eA3.A00 = c14780eA.A00 + (c14780eA2.A00 * i);
                j = c14780eA.A01 + (i * c14780eA2.A01);
            }
            c14780eA3.A01 = j;
            return c14780eA3;
        }
        if (obj instanceof C14790eB) {
            C14790eB c14790eB = (C14790eB) obj;
            C14790eB c14790eB2 = (C14790eB) obj2;
            return i == 1 ? c14790eB.A09(c14790eB2, null) : c14790eB.A08(c14790eB2, null);
        }
        if (!(obj instanceof C06A)) {
            throw AnonymousClass001.A0L("Handling unsupported values");
        }
        C0SJ c0sj = (C0SJ) obj;
        C0SJ c0sj2 = (C0SJ) obj2;
        int size = c0sj.size();
        C06A c06a = new C06A(0);
        for (int i2 = 0; i2 < size; i2++) {
            Object objA04 = c0sj.A04(i2);
            c06a.put(objA04, (c0sj2 == null || (obj3 = c0sj2.get(objA04)) == null) ? c0sj.A06(i2) : A02(i, c0sj.A06(i2), obj3));
        }
        if (i != 1 || c0sj2 == null) {
            return c06a;
        }
        int size2 = c0sj2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            Object objA042 = c0sj2.A04(i3);
            if (c0sj.get(objA042) == null) {
                c06a.put(objA042, c0sj2.A06(i3));
            }
        }
        return c06a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String A03(int i) throws ClassNotFoundException, SecurityException {
        String str;
        SparseArray sparseArray = A00;
        if (sparseArray.size() == 0) {
            try {
                Class[] clsArr = {UidHealthStats.class, PidHealthStats.class, ProcessHealthStats.class, PackageHealthStats.class, ServiceHealthStats.class};
                Class<?> cls = Class.forName("android.os.health.HealthKeys$Constant");
                int i2 = 0;
                do {
                    for (Field field : clsArr[i2].getFields()) {
                        if (field.isAnnotationPresent(cls)) {
                            sparseArray.put(field.getInt(null), field.getName());
                        }
                    }
                    i2++;
                } while (i2 < 5);
            } catch (ClassNotFoundException e) {
                e = e;
                str = "Unable to find constant annotation";
                AbstractC09940Nm.A00("HealthStatsMetrics", str, e);
                sparseArray.put(-1, "Unable to read");
                return (String) sparseArray.get(i, String.valueOf(i));
            } catch (IllegalAccessException e2) {
                e = e2;
                str = "Unable to read constant names";
                AbstractC09940Nm.A00("HealthStatsMetrics", str, e);
                sparseArray.put(-1, "Unable to read");
                return (String) sparseArray.get(i, String.valueOf(i));
            }
        }
        return (String) sparseArray.get(i, String.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.AbstractC14600ds
    /* renamed from: A05, reason: merged with bridge method [inline-methods] */
    public void A0A(C14790eB c14790eB) {
        this.dataType = c14790eB.dataType;
        this.measurement.clear();
        int i = 0;
        while (true) {
            SparseArray sparseArray = c14790eB.measurement;
            if (i >= sparseArray.size()) {
                break;
            }
            this.measurement.append(sparseArray.keyAt(i), c14790eB.measurement.valueAt(i));
            i++;
        }
        this.timer.clear();
        int i2 = 0;
        while (true) {
            SparseArray sparseArray2 = c14790eB.timer;
            if (i2 >= sparseArray2.size()) {
                break;
            }
            SparseArray sparseArray3 = this.timer;
            int iKeyAt = sparseArray2.keyAt(i2);
            C14780eA c14780eA = (C14780eA) c14790eB.timer.valueAt(i2);
            C14780eA c14780eA2 = new C14780eA();
            c14780eA2.A00 = c14780eA.A00;
            c14780eA2.A01 = c14780eA.A01;
            sparseArray3.append(iKeyAt, c14780eA2);
            i2++;
        }
        this.measurements.clear();
        int i3 = 0;
        while (true) {
            SparseArray sparseArray4 = c14790eB.measurements;
            if (i3 >= sparseArray4.size()) {
                break;
            }
            C06A c06a = new C06A(0);
            c06a.putAll((Map) sparseArray4.valueAt(i3));
            this.measurements.append(c14790eB.measurements.keyAt(i3), c06a);
            i3++;
        }
        this.timers.clear();
        int i4 = 0;
        while (true) {
            SparseArray sparseArray5 = c14790eB.timers;
            if (i4 >= sparseArray5.size()) {
                break;
            }
            C0SJ c0sj = (C0SJ) sparseArray5.valueAt(i4);
            C06A c06a2 = new C06A(0);
            for (int i5 = 0; i5 < c0sj.size(); i5++) {
                Object objA04 = c0sj.A04(i5);
                C14780eA c14780eA3 = (C14780eA) c0sj.A06(i5);
                C14780eA c14780eA4 = new C14780eA();
                c14780eA4.A00 = c14780eA3.A00;
                c14780eA4.A01 = c14780eA3.A01;
                c06a2.put(objA04, c14780eA4);
            }
            this.timers.append(c14790eB.timers.keyAt(i4), c06a2);
            i4++;
        }
        this.stats.clear();
        int i6 = 0;
        while (true) {
            SparseArray sparseArray6 = c14790eB.stats;
            if (i6 >= sparseArray6.size()) {
                return;
            }
            C0SJ c0sj2 = (C0SJ) sparseArray6.valueAt(i6);
            C06A c06a3 = new C06A(0);
            for (int i7 = 0; i7 < c0sj2.size(); i7++) {
                Object objA042 = c0sj2.A04(i7);
                C14790eB c14790eB2 = (C14790eB) c0sj2.A06(i7);
                C14790eB c14790eB3 = new C14790eB();
                c14790eB3.measurement = new SparseArray();
                c14790eB3.timer = new SparseArray();
                c14790eB3.measurements = new SparseArray();
                c14790eB3.timers = new SparseArray();
                c14790eB3.stats = new SparseArray();
                c14790eB3.A0A(c14790eB2);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c06a3.put(objA042, c14790eB3);
            }
            this.stats.append(c14790eB.stats.keyAt(i6), c06a3);
            i6++;
        }
    }

    public static void A06(C14790eB c14790eB, C14790eB c14790eB2, C14790eB c14790eB3, int i) {
        A04(c14790eB.measurements, c14790eB2.measurements, c14790eB3.measurements, i);
        A04(c14790eB.timer, c14790eB2.timer, c14790eB3.timer, i);
        A04(c14790eB.timers, c14790eB2.timers, c14790eB3.timers, i);
        A04(c14790eB.stats, c14790eB2.stats, c14790eB3.stats, i);
    }

    public int hashCode() {
        String str = this.dataType;
        return AnonymousClass002.A03(this.timers, AnonymousClass002.A03(this.measurements, AnonymousClass002.A03(this.timer, AnonymousClass002.A03(this.measurement, (str != null ? str.hashCode() : 0) * 31)))) + this.stats.hashCode();
    }

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("HealthStatsMetrics {\n");
        try {
            sbA0o.append(A0B().toString(2));
        } catch (JSONException e) {
            sbA0o.append("<error>");
            Log.e("HealthStatsMetrics", "Unable to convert to string", e);
        }
        return AnonymousClass001.A0e("\n}", sbA0o);
    }

    public C14790eB(HealthStats healthStats) {
        A0C(healthStats);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static void A04(SparseArray sparseArray, SparseArray sparseArray2, SparseArray sparseArray3, int i) {
        sparseArray3.clear();
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            int iKeyAt = sparseArray.keyAt(i2);
            sparseArray3.put(iKeyAt, A02(i, sparseArray.valueAt(i2), sparseArray2.get(iKeyAt)));
        }
        if (i == 1) {
            for (int i3 = 0; i3 < sparseArray2.size(); i3++) {
                int iKeyAt2 = sparseArray2.keyAt(i3);
                if (sparseArray.get(iKeyAt2) == null) {
                    sparseArray3.put(iKeyAt2, sparseArray2.valueAt(i3));
                }
            }
        }
    }

    private void A07(JSONObject jSONObject) throws JSONException, ClassNotFoundException, SecurityException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        int size = this.stats.size();
        for (int i = 0; i < size; i++) {
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            C0SJ c0sj = (C0SJ) this.stats.valueAt(i);
            int size2 = c0sj.size();
            for (int i2 = 0; i2 < size2; i2++) {
                JSONObject jSONObjectA0B = ((C14790eB) c0sj.A06(i2)).A0B();
                if (jSONObjectA0B.length() > 0) {
                    jSONObjectA152.put((String) c0sj.A04(i2), jSONObjectA0B);
                }
            }
            if (jSONObjectA152.length() > 0) {
                jSONObjectA15.put(A03(this.stats.keyAt(i)), jSONObjectA152);
            }
        }
        if (jSONObjectA15.length() > 0) {
            jSONObject.put("stats", jSONObjectA15);
        }
    }

    public JSONObject A0B() throws JSONException, ClassNotFoundException, SecurityException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("type", this.dataType);
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        int size = this.measurement.size();
        for (int i = 0; i < size; i++) {
            SparseArray sparseArray = this.measurement;
            long jA07 = AnonymousClass001.A07(sparseArray.valueAt(i));
            if (jA07 != 0) {
                jSONObjectA152.put(A03(sparseArray.keyAt(i)), jA07);
            }
        }
        if (jSONObjectA152.length() > 0) {
            jSONObjectA15.put("measurement", jSONObjectA152);
        }
        JSONObject jSONObjectA153 = AnonymousClass001.A15();
        int size2 = this.timer.size();
        for (int i2 = 0; i2 < size2; i2++) {
            SparseArray sparseArray2 = this.timer;
            C14780eA c14780eA = (C14780eA) sparseArray2.valueAt(i2);
            if (c14780eA.A00 != 0 || c14780eA.A01 != 0) {
                String strA03 = A03(sparseArray2.keyAt(i2));
                JSONObject jSONObjectA154 = AnonymousClass001.A15();
                jSONObjectA154.put("count", c14780eA.A00);
                jSONObjectA154.put("time_ms", c14780eA.A01);
                jSONObjectA153.put(strA03, jSONObjectA154);
            }
        }
        if (jSONObjectA153.length() > 0) {
            jSONObjectA15.put("timer", jSONObjectA153);
        }
        JSONObject jSONObjectA155 = AnonymousClass001.A15();
        int size3 = this.measurements.size();
        for (int i3 = 0; i3 < size3; i3++) {
            C0SJ c0sj = (C0SJ) this.measurements.valueAt(i3);
            JSONObject jSONObjectA156 = AnonymousClass001.A15();
            int size4 = c0sj.size();
            for (int i4 = 0; i4 < size4; i4++) {
                long jA072 = AnonymousClass001.A07(c0sj.A06(i4));
                if (jA072 != 0) {
                    jSONObjectA156.put((String) c0sj.A04(i4), jA072);
                }
            }
            if (jSONObjectA156.length() > 0) {
                jSONObjectA155.put(A03(this.measurements.keyAt(i3)), jSONObjectA156);
            }
        }
        if (jSONObjectA155.length() > 0) {
            jSONObjectA15.put("measurements", jSONObjectA155);
        }
        JSONObject jSONObjectA157 = AnonymousClass001.A15();
        int size5 = this.timers.size();
        for (int i5 = 0; i5 < size5; i5++) {
            JSONObject jSONObjectA158 = AnonymousClass001.A15();
            C0SJ c0sj2 = (C0SJ) this.timers.valueAt(i5);
            int size6 = c0sj2.size();
            for (int i6 = 0; i6 < size6; i6++) {
                C14780eA c14780eA2 = (C14780eA) c0sj2.A06(i6);
                if (c14780eA2.A00 != 0 || c14780eA2.A01 != 0) {
                    String str = (String) c0sj2.A04(i6);
                    JSONObject jSONObjectA159 = AnonymousClass001.A15();
                    jSONObjectA159.put("count", c14780eA2.A00);
                    jSONObjectA159.put("time_ms", c14780eA2.A01);
                    jSONObjectA158.put(str, jSONObjectA159);
                }
            }
            if (jSONObjectA158.length() > 0) {
                jSONObjectA157.put(A03(this.timers.keyAt(i5)), jSONObjectA158);
            }
        }
        if (jSONObjectA157.length() > 0) {
            jSONObjectA15.put("timers", jSONObjectA157);
        }
        A07(jSONObjectA15);
        return jSONObjectA15;
    }

    public void A0C(HealthStats healthStats) {
        this.dataType = healthStats.getDataType();
        this.measurement.clear();
        for (int i = 0; i < healthStats.getMeasurementKeyCount(); i++) {
            int measurementKeyAt = healthStats.getMeasurementKeyAt(i);
            this.measurement.put(measurementKeyAt, Long.valueOf(healthStats.getMeasurement(measurementKeyAt)));
        }
        this.measurements.clear();
        for (int i2 = 0; i2 < healthStats.getMeasurementsKeyCount(); i2++) {
            int measurementsKeyAt = healthStats.getMeasurementsKeyAt(i2);
            C06A c06a = new C06A(0);
            Iterator itA12 = AnonymousClass001.A12(healthStats.getMeasurements(measurementsKeyAt));
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                c06a.put(entryA13.getKey(), entryA13.getValue());
            }
            this.measurements.put(measurementsKeyAt, c06a);
        }
        this.timer.clear();
        for (int i3 = 0; i3 < healthStats.getTimerKeyCount(); i3++) {
            int timerKeyAt = healthStats.getTimerKeyAt(i3);
            int timerCount = healthStats.getTimerCount(timerKeyAt);
            long timerTime = healthStats.getTimerTime(timerKeyAt);
            C14780eA c14780eA = new C14780eA();
            c14780eA.A00 = timerCount;
            c14780eA.A01 = timerTime;
            this.timer.put(timerKeyAt, c14780eA);
        }
        this.timers.clear();
        for (int i4 = 0; i4 < healthStats.getTimersKeyCount(); i4++) {
            int timersKeyAt = healthStats.getTimersKeyAt(i4);
            C06A c06a2 = new C06A(0);
            Iterator itA122 = AnonymousClass001.A12(healthStats.getTimers(timersKeyAt));
            while (itA122.hasNext()) {
                Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                Object key = entryA132.getKey();
                TimerStat timerStat = (TimerStat) entryA132.getValue();
                C14780eA c14780eA2 = new C14780eA();
                c14780eA2.A00 = timerStat.getCount();
                c14780eA2.A01 = timerStat.getTime();
                c06a2.put(key, c14780eA2);
            }
            this.timers.put(timersKeyAt, c06a2);
        }
        this.stats.clear();
        for (int i5 = 0; i5 < healthStats.getStatsKeyCount(); i5++) {
            int statsKeyAt = healthStats.getStatsKeyAt(i5);
            C06A c06a3 = new C06A(0);
            Iterator itA123 = AnonymousClass001.A12(healthStats.getStats(statsKeyAt));
            while (itA123.hasNext()) {
                Map.Entry entryA133 = AnonymousClass001.A13(itA123);
                c06a3.put(entryA133.getKey(), new C14790eB((HealthStats) entryA133.getValue()));
            }
            this.stats.put(statsKeyAt, c06a3);
        }
    }

    public C14790eB() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
