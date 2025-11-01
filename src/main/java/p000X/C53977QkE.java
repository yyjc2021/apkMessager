package p000X;

import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.QkE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53977QkE {
    public static final C51764P1g A00(C51764P1g c51764P1g, TimeUnit timeUnit, long j) {
        return new C51764P1g(timeUnit, c51764P1g.A01 <= -1 ? -1L : c51764P1g.A02(timeUnit), c51764P1g.A00 <= -1 ? -1L : c51764P1g.A01(timeUnit) + j);
    }

    public static final C51764P1g A01(C51764P1g c51764P1g, TimeUnit timeUnit, long j) {
        return new C51764P1g(timeUnit, c51764P1g.A01 <= -1 ? -1L : c51764P1g.A02(timeUnit) + j, c51764P1g.A00 <= -1 ? -1L : c51764P1g.A01(timeUnit) + j);
    }

    public static final String A02(TimeUnit timeUnit) {
        C24750yX.A0G(timeUnit, 0);
        switch (AbstractC53318QBz.A00[timeUnit.ordinal()]) {
            case 1:
                return "DAYS";
            case 2:
                return "HOURS";
            case 3:
                return "MINUTES";
            case 4:
                return "SECONDS";
            case 5:
                return "NANOSECONDS";
            case 6:
                return "MICROSECONDS";
            case 7:
                return "MILLISECONDS";
            default:
                return "";
        }
    }

    public final C51764P1g A03(JSONObject jSONObject) {
        long j = jSONObject.getLong("startTime");
        long j2 = jSONObject.getLong("endTime");
        String string = jSONObject.getString("timeUnit");
        TimeUnit[] timeUnitArrValues = TimeUnit.values();
        if (timeUnitArrValues == null) {
            throw AnonymousClass001.A0O();
        }
        for (TimeUnit timeUnit : timeUnitArrValues) {
            if (C24750yX.areEqual(string, A02(timeUnit))) {
                return new C51764P1g(timeUnit, j, j2);
            }
        }
        throw new JSONException("invalid jsonObject for TimeRange");
    }
}
