package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashSet;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.5bs */
/* loaded from: classes4.dex */
public abstract class AbstractC115455bs {
    public static final C115405bn A00(int i) {
        return new C115405bn(i, i, i, true, false, i, i, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C115405bn A01(String str, int i, boolean z) throws JSONException {
        boolean z2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("use_network_quality")) {
                z2 = jSONObject.getBoolean("use_network_quality");
            }
            int i2 = i;
            try {
                if (jSONObject.has("default_value")) {
                    i2 = jSONObject.getInt("default_value");
                }
            } catch (JSONException unused) {
            }
            int i3 = i;
            try {
                if (jSONObject.has("degraded_value")) {
                    i3 = jSONObject.getInt("degraded_value");
                }
            } catch (JSONException unused2) {
            }
            int i4 = i;
            try {
                if (jSONObject.has("poor_value")) {
                    i4 = jSONObject.getInt("poor_value");
                }
            } catch (JSONException unused3) {
            }
            int i5 = i;
            try {
                if (jSONObject.has("moderate_value")) {
                    i5 = jSONObject.getInt("moderate_value");
                }
            } catch (JSONException unused4) {
            }
            int i6 = i;
            try {
                if (jSONObject.has("good_value")) {
                    i6 = jSONObject.getInt("good_value");
                }
            } catch (JSONException unused5) {
            }
            int i7 = i;
            try {
                if (jSONObject.has("excellent_value")) {
                    i7 = jSONObject.getInt("excellent_value");
                }
            } catch (JSONException unused6) {
            }
            return new C115405bn(i2, i3, i7, z2, z, i6, i5, i4);
        } catch (ExceptionInInitializerError | RuntimeException | JSONException unused7) {
            return A00(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C115405bn A02(String str, Function0 function0, int i) throws JSONException {
        boolean z;
        int i2 = i;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("use_network_quality")) {
                z = jSONObject.getBoolean("use_network_quality");
            }
            int i3 = i;
            try {
                if (jSONObject.has("default_value")) {
                    i3 = jSONObject.getInt("default_value");
                }
            } catch (JSONException unused) {
            }
            int i4 = i;
            try {
                if (jSONObject.has("degraded_value")) {
                    i4 = jSONObject.getInt("degraded_value");
                }
            } catch (JSONException unused2) {
            }
            int i5 = i;
            try {
                if (jSONObject.has("poor_value")) {
                    i5 = jSONObject.getInt("poor_value");
                }
            } catch (JSONException unused3) {
            }
            int i6 = i;
            try {
                if (jSONObject.has("moderate_value")) {
                    i6 = jSONObject.getInt("moderate_value");
                }
            } catch (JSONException unused4) {
            }
            int i7 = i;
            try {
                if (jSONObject.has("good_value")) {
                    i7 = jSONObject.getInt("good_value");
                }
            } catch (JSONException unused5) {
            }
            try {
                if (jSONObject.has("excellent_value")) {
                    i2 = jSONObject.getInt("excellent_value");
                }
            } catch (JSONException unused6) {
            }
            return new C115405bn(i3, i4, i2, z, false, i7, i6, i5);
        } catch (ExceptionInInitializerError | RuntimeException | JSONException unused7) {
            return (C115405bn) function0.invoke();
        }
    }

    public static final HashSet A03(String str) {
        List listA0p;
        List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(str, 0);
        if (listA04.isEmpty()) {
            listA0p = C17700kr.A00;
        } else {
            ListIterator listIterator = listA04.listIterator(listA04.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listA0p = AbstractC12100Xa.A0p(listA04, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listA0p = C17700kr.A00;
        }
        String[] strArr = (String[]) listA0p.toArray(new String[0]);
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            if (str2.length() != 0) {
                hashSet.add(str2);
            }
        }
        return hashSet;
    }
}
