package p000X;

import android.app.usage.UsageStatsManager;
import android.content.Context;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.inject.FbInjector;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Joiner;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.3sr */
/* loaded from: classes3.dex */
public final class C82873sr {
    public final Context A00;
    public final C0M4 A02 = new C271818c(32871);
    public final C0M4 A03 = new C271818c(65723);
    public final C0M4 A01 = new C271818c(16661);
    public final C0M4 A04 = new C271818c(16518);

    public C82873sr() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    public static C2R7 A00(String str, String str2, String str3, String str4, String str5, Map map) {
        C2R7 c2r7 = new C2R7(StringLocaleUtil.toLowerCaseLocaleSafe(str));
        if (str5 != null) {
            c2r7.A0E("pigeon_reserved_keyword_module", str5);
        }
        if (str2 != null) {
            c2r7.A0E("status", StringLocaleUtil.toLowerCaseLocaleSafe(str2));
        }
        if (str4 != null) {
            c2r7.A0E(C18M.A00(MinidumpReader.MODULE_FULL_SIZE), str4);
        }
        if (str3 != null) {
            c2r7.A0E(C18M.A00(33), str3);
        }
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c2r7.A0E(AnonymousClass001.A0j(entryA13), (String) entryA13.getValue());
        }
        return c2r7;
    }

    public static String A01(Object obj, AbstractMap abstractMap, List list, long j) {
        abstractMap.put(obj, Long.toString(j));
        if (list != null && !list.isEmpty()) {
            abstractMap.put("message_id", new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).join(list));
        }
        return InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1;
    }

    public static void A02(String str, AbstractMap abstractMap, List list) {
        if (list.isEmpty()) {
            return;
        }
        abstractMap.put("failed_batch_ids", new Joiner(str).join(list));
    }

    public void A03(C2R7 c2r7) {
        boolean zA1X = C18N.A1X(C1CO.A08(), 36323938587661269L);
        C4OT c4otA00 = C4OT.A00((C35291fi) this.A03.get());
        if (zA1X) {
            c4otA00.A02(c2r7);
        } else {
            c4otA00.A03(c2r7);
        }
    }

    public void A04(Integer num, String str, String str2, String str3, String str4) {
        ((C35261ff) this.A01.get()).A00(AbstractC10760Rg.A0k("push_arrived-", str, "-null"));
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) this.A04.get()), C1OD.A04, C18M.A00(1907));
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f(Property.SYMBOL_Z_ORDER_SOURCE, str);
            c62112rgA00.A7f("push_id", str2);
            c62112rgA00.A7f("receiver_push_type", str3);
            c62112rgA00.A7f("select_push_type", str4);
            if (num != null) {
                c62112rgA00.A6X("priority_diff", Long.valueOf(num.longValue()));
            }
            if (((UsageStatsManager) this.A00.getSystemService("usagestats")) != null) {
                c62112rgA00.A6X(AbstractC93724aA.A00(470), Long.valueOf(r0.getAppStandbyBucket()));
            }
            c62112rgA00.Beo();
        }
    }

    public void A05(String str, String str2, String str3, String str4, String str5, Map map) {
        if (str == null || !AbstractC126745xv.A00.contains(str)) {
            return;
        }
        this.A02.get();
        HashMap mapA0w = AnonymousClass001.A0w();
        if (map != null && !map.isEmpty()) {
            mapA0w.putAll(map);
        }
        if (str2 != null) {
            mapA0w.put("push_id", str2);
        }
        A07(AbstractC10760Rg.A0Z(AbstractC93724aA.A00(1368), str), str3, str4, str5, null, mapA0w);
    }

    public void A06(String str, String str2, String str3, String str4, String str5, Map map) {
        C4OT.A00((C35291fi) this.A03.get()).A02(A00(str, str2, str3, str4, str5, map));
    }

    public void A07(String str, String str2, String str3, String str4, String str5, Map map) {
        if (C18N.A1X(AbstractC76803hP.A0B(C18Q.A09()), 36323938587661269L)) {
            A06(str, str2, str3, str4, str5, map);
        } else {
            C4OT.A00((C35291fi) this.A03.get()).A03(A00(str, str2, str3, str4, str5, map));
        }
    }

    public final void A08(String str, String str2, Map map) {
        A07(str, str2, null, null, null, map);
    }

    public void A09(String str, List list, List list2, int i, int i2, long j, long j2) {
        this.A02.get();
        HashMap mapA0w = AnonymousClass001.A0w();
        if (str != null) {
            mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, str);
        }
        mapA0w.put("watermark_timestamp", Long.toString(j));
        mapA0w.put("message_count", Integer.toString(i));
        A02(A01("batch_id", mapA0w, list, j2), mapA0w, list2);
        if (i2 > 0) {
            mapA0w.put("failed_count", Integer.toString(i2));
        }
        A0C("delivery_receipt_new_send_attempt", mapA0w);
    }

    public void A0A(String str, List list, List list2, int i, int i2, long j, long j2) {
        this.A02.get();
        HashMap mapA0w = AnonymousClass001.A0w();
        if (str != null) {
            mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, str);
        }
        String strA01 = A01("watermark_timestamp", mapA0w, list, j);
        mapA0w.put("message_count", Integer.toString(i));
        mapA0w.put("batch_id", Long.toString(j2));
        A02(strA01, mapA0w, list2);
        if (i2 > 0) {
            mapA0w.put("failed_count", Integer.toString(i2));
        }
        A0C("delivery_receipt_new_send_success", mapA0w);
    }

    public void A0B(String str, List list, List list2, int i, long j, long j2) {
        this.A02.get();
        HashMap mapA0w = AnonymousClass001.A0w();
        if (str != null) {
            mapA0w.put(Property.SYMBOL_Z_ORDER_SOURCE, str);
        }
        String strA01 = A01("watermark_timestamp", mapA0w, list, j);
        mapA0w.put("message_count", Integer.toString(i));
        mapA0w.put("batch_id", Long.toString(j2));
        A02(strA01, mapA0w, list2);
        A0C("delivery_receipt_new_send_failure", mapA0w);
    }

    public final void A0C(String str, Map map) {
        A07(str, null, null, null, null, map);
    }
}
