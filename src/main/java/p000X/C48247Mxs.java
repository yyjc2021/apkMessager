package p000X;

import android.util.JsonWriter;
import com.facebook.common.util.TriState;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.TreeMap;

/* renamed from: X.Mxs */
/* loaded from: classes9.dex */
public final class C48247Mxs {
    public final C273418w A00 = C273318u.A00(69099);

    public final void A00(JsonWriter jsonWriter) throws IOException {
        TreeMap treeMap;
        boolean z;
        C0M4 c0m4 = this.A00.A00;
        C1A9 c1a9 = (C1A9) c0m4.get();
        synchronized (c1a9) {
            treeMap = new TreeMap();
            C45H c45h = c1a9.A06;
            ArrayList arrayListAq7 = c45h.Aq7();
            int iB2l = c45h.B2l();
            for (int i = 0; i < iB2l; i++) {
                treeMap.put(AbstractC44810L6p.A0t(arrayListAq7, i), c1a9.A03(i).toString().toLowerCase(Locale.US));
            }
        }
        jsonWriter.beginObject();
        Iterator itA0t = C18O.A0t(treeMap);
        while (itA0t.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itA0t);
            TriState triStateA04 = ((C1A9) c0m4.get()).A04(strA0h);
            C24750yX.A0C(triStateA04);
            C1A9 c1a92 = (C1A9) c0m4.get();
            synchronized (c1a92) {
                int iA00 = C1A9.A00(c1a92, strA0h);
                C1A9.A01(c1a92);
                C1AD c1ad = c1a92.A04;
                synchronized (c1ad) {
                    z = !TriState.UNSET.equals(c1ad.A01[iA00]);
                }
            }
            if (z) {
                C1A9 c1a93 = (C1A9) c0m4.get();
                synchronized (c1a93) {
                    int iA002 = C1A9.A00(c1a93, strA0h);
                    C1A9.A01(c1a93);
                    C1AD c1ad2 = c1a93.A04;
                    synchronized (c1ad2) {
                        triStateA04 = c1ad2.A02[iA002];
                    }
                }
                strA0h = AbstractC10760Rg.A0Z(strA0h, "(Overridden)");
            }
            jsonWriter.name(strA0h);
            if (triStateA04.isSet()) {
                jsonWriter.value(triStateA04.asBoolean());
            }
        }
        jsonWriter.endObject();
    }
}
