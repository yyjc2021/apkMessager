package p000X;

import android.text.TextUtils;
import com.facebook.common.dextricks.Constants;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.android.gms.internal.gtm.zzbk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class TMI {
    public final int A00;
    public final long A01;
    public final long A02;
    public final List A03;
    public final Map A04;
    public final boolean A05;
    public final String A06;

    public TMI(TVA tva, List list, Map map, int i, long j, long j2, boolean z) {
        String str;
        String strA00;
        C1ZW.A02(tva);
        C1ZW.A02(map);
        this.A02 = j;
        this.A05 = z;
        this.A01 = j2;
        this.A00 = i;
        this.A03 = list != null ? list : Collections.emptyList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzbk zzbkVar = (zzbk) it.next();
                if ("appendVersion".equals(zzbkVar.A01)) {
                    str = zzbkVar.A00;
                    break;
                }
            }
            str = null;
        } else {
            str = null;
        }
        this.A06 = TextUtils.isEmpty(str) ? null : str;
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            if (key != null && key.toString().startsWith("&") && (strA00 = A00(tva, entryA13.getKey())) != null) {
                Object value = entryA13.getValue();
                String string = value == null ? "" : value.toString();
                int length = string.length();
                if (length > 8192) {
                    string = string.substring(0, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                    tva.A0L("Hit param value is too long and will be trimmed", Integer.valueOf(length), string);
                }
                mapA0w.put(strA00, string);
            }
        }
        Iterator itA122 = AnonymousClass001.A12(map);
        while (itA122.hasNext()) {
            Map.Entry entryA132 = AnonymousClass001.A13(itA122);
            Object key2 = entryA132.getKey();
            if (key2 == null || !key2.toString().startsWith("&")) {
                String strA002 = A00(tva, entryA132.getKey());
                if (strA002 != null) {
                    Object value2 = entryA132.getValue();
                    String string2 = value2 == null ? "" : value2.toString();
                    int length2 = string2.length();
                    if (length2 > 8192) {
                        string2 = string2.substring(0, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                        tva.A0L("Hit param value is too long and will be trimmed", Integer.valueOf(length2), string2);
                    }
                    mapA0w.put(strA002, string2);
                }
            }
        }
        if (!TextUtils.isEmpty(this.A06)) {
            TNw.A02(mapA0w, "_v", this.A06);
            String str2 = this.A06;
            if (str2.equals("ma4.0.0") || str2.equals("ma4.0.1")) {
                mapA0w.remove("adid");
            }
        }
        this.A04 = Collections.unmodifiableMap(mapA0w);
    }

    public static String A00(TVA tva, Object obj) {
        if (obj != null) {
            String string = obj.toString();
            if (string.startsWith("&")) {
                string = string.substring(1);
            }
            int length = string.length();
            if (length > 256) {
                string = string.substring(0, 256);
                tva.A0L("Hit param name is too long and will be trimmed", Integer.valueOf(length), string);
            }
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ht=");
        sbA0k.append(this.A02);
        long j = this.A01;
        if (j != 0) {
            sbA0k.append(", dbId=");
            sbA0k.append(j);
        }
        int i = this.A00;
        if (i != 0) {
            sbA0k.append(", appUID=");
            sbA0k.append(i);
        }
        Map map = this.A04;
        ArrayList arrayListA0v = AnonymousClass001.A0v(map.keySet());
        Collections.sort(arrayListA0v);
        int size = arrayListA0v.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListA0v.get(i2);
            i2++;
            String str = (String) obj;
            AnonymousClass001.A1G(sbA0k);
            sbA0k.append(str);
            sbA0k.append(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR);
            sbA0k.append(AnonymousClass001.A0c(str, map));
        }
        return sbA0k.toString();
    }
}
