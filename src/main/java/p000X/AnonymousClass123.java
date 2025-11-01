package p000X;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.123, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class AnonymousClass123 implements AnonymousClass120 {
    public C11T A02;
    public final String A03;
    public final Context A04;
    public final RealtimeSinceBootClock A05;
    public final C07900Ct A06;
    public final String A07;
    public final boolean A09;
    public final HashMap A08 = AnonymousClass001.A0w();
    public int A00 = (int) (System.currentTimeMillis() / 86400000);
    public long A01 = SystemClock.elapsedRealtime();

    private synchronized void A01() {
        if (this.A02 == null) {
            C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
            Context context = this.A04;
            context.getApplicationContext();
            this.A02 = c07890Cs.A02().A00(context.getApplicationContext(), AbstractC10760Rg.A0x("rti.mqtt.counter.", this.A07, ".", this.A03));
        }
    }

    private void A00() {
        HashMap map;
        if (this.A09) {
            HashMap map2 = this.A08;
            synchronized (map2) {
                map = new HashMap(map2);
                map2.clear();
            }
            if (map.isEmpty()) {
                return;
            }
            A01();
            C11S c11sAQE = this.A02.AQE();
            Iterator itA10 = AnonymousClass001.A10(map);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                c11sAQE.CkC(AnonymousClass001.A0j(entryA13), this.A02.getLong(AnonymousClass001.A0j(entryA13), 0L) + AnonymousClass001.A07(entryA13.getValue()));
            }
            c11sAQE.commit();
            this.A01 = SystemClock.elapsedRealtime();
        }
    }

    public AnonymousClass123(Context context, RealtimeSinceBootClock realtimeSinceBootClock, C07900Ct c07900Ct, String str, String str2, boolean z) {
        this.A04 = context;
        this.A07 = str;
        this.A06 = c07900Ct;
        this.A05 = realtimeSinceBootClock;
        this.A03 = str2;
        this.A09 = z;
    }

    public JSONObject A02(boolean z) throws JSONException, NumberFormatException {
        int iIndexOf;
        A01();
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 86400000);
        Map all = this.A02.getAll();
        C11S c11sAQE = this.A02.AQE();
        Iterator itA12 = AnonymousClass001.A12(all);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            int i = 0;
            if (strA0j != null && (iIndexOf = strA0j.indexOf(".")) > 0) {
                try {
                    i = Integer.parseInt(strA0j.substring(0, iIndexOf));
                } catch (NumberFormatException e) {
                    AbstractC19000nL.A04("RTOneDayStats", "Failed to parse date from preference key", e);
                }
            }
            if (i <= iCurrentTimeMillis && i + 3 >= iCurrentTimeMillis) {
                if (z) {
                    jSONObjectA15.putOpt(AnonymousClass001.A0j(entryA13), entryA13.getValue());
                } else if (i != iCurrentTimeMillis) {
                    jSONObjectA15.putOpt(AnonymousClass001.A0j(entryA13), entryA13.getValue());
                }
            }
            c11sAQE.Co5(AnonymousClass001.A0j(entryA13));
        }
        c11sAQE.commit();
        if (jSONObjectA15.length() == 0) {
            return null;
        }
        if (!z) {
            return jSONObjectA15;
        }
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        jSONObjectA152.put("period_ms", System.currentTimeMillis() % 86400000);
        jSONObjectA152.put("data", jSONObjectA15);
        return jSONObjectA152;
    }

    public void A03(String[] strArr, long j) {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 86400000);
        if (this.A00 != iCurrentTimeMillis) {
            this.A00 = iCurrentTimeMillis;
            A00();
        }
        StringBuilder sbA0n = AnonymousClass001.A0n(String.valueOf(iCurrentTimeMillis));
        for (String str : strArr) {
            sbA0n.append(".");
            sbA0n.append(str);
        }
        String string = sbA0n.toString();
        HashMap map = this.A08;
        synchronized (map) {
            Long l = (Long) map.get(string);
            if (l == null) {
                l = 0L;
            }
            map.put(string, Long.valueOf(l.longValue() + j));
        }
        if (SystemClock.elapsedRealtime() - this.A01 > 3600000) {
            A00();
        }
    }
}
