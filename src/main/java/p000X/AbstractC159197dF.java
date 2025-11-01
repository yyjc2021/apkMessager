package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.storage.bigfoot.apps.fbapps.FBAppsAvailableSpaceMonitor;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.7dF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC159197dF implements OX4 {
    public C105654xl A00;

    public C105654xl A00() {
        C105654xl c105654xl;
        FBAppsAvailableSpaceMonitor fBAppsAvailableSpaceMonitor = (FBAppsAvailableSpaceMonitor) this;
        C1BN.A0B();
        if (C18N.A1X(C1CO.A09(fBAppsAvailableSpaceMonitor.A00), 36311921263710302L)) {
            C0M4 c0m4 = fBAppsAvailableSpaceMonitor.A02;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            C28051Cd c28051Cd = FBAppsAvailableSpaceMonitor.A03;
            String strBGI = fbSharedPreferencesA0Q.BGI(c28051Cd, "");
            C24750yX.A0G(strBGI, 0);
            try {
                c105654xl = new C105654xl();
                JSONObject jSONObjectA18 = C18N.A18(strBGI);
                c105654xl.A07 = jSONObjectA18.optLong("measurement_count", 0L);
                c105654xl.A00 = jSONObjectA18.optLong("avg_available_space_bytes", 0L);
                c105654xl.A08 = jSONObjectA18.optLong("min_available_space_bytes", -1L);
                c105654xl.A06 = jSONObjectA18.optLong("max_available_space_bytes", -1L);
                c105654xl.A02 = jSONObjectA18.optLong("first_measurement_timestamp", -1L);
                c105654xl.A01 = jSONObjectA18.optLong("first_measurement_bytes", -1L);
                c105654xl.A09 = jSONObjectA18.optLong("last_measurement_bytes", 0L);
                c105654xl.A04 = jSONObjectA18.optLong("less_than_200mib_count", 0L);
                c105654xl.A05 = jSONObjectA18.optLong("less_than_400mib_count", 0L);
                c105654xl.A03 = jSONObjectA18.optLong("less_than_1024mib_count", 0L);
            } catch (JSONException unused) {
                c105654xl = new C105654xl();
            }
            long j = c105654xl.A02;
            if (j <= 0 || System.currentTimeMillis() - j <= 259200000) {
                return c105654xl;
            }
            C48c c48cA0V = C18P.A0V(c0m4);
            c48cA0V.Co4(c28051Cd);
            c48cA0V.commit();
        }
        return new C105654xl();
    }

    @Override // p000X.OX4
    public String Bcz() {
        return "asm";
    }

    @Override // p000X.OX4
    public synchronized HashMap CjV() {
        C105654xl c105654xlA00 = A00();
        if (c105654xlA00.A07 <= 0) {
            return null;
        }
        this.A00 = new C105654xl();
        C48c c48cA0V = C18P.A0V(((FBAppsAvailableSpaceMonitor) this).A02);
        c48cA0V.Co4(FBAppsAvailableSpaceMonitor.A03);
        c48cA0V.commit();
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("device", c105654xlA00);
        return mapA0w;
    }
}
