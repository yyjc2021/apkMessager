package com.facebook.msys.mci.analytics.analytics2;

import com.facebook.flexiblesampling.SamplingResult;
import com.facebook.msys.mci.Analytics;
import com.facebook.msys.mci.EventLogSubscriber;
import com.facebook.msys.mci.EventLoggingData;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C066006y;
import p000X.C06T;
import p000X.C0RG;
import p000X.C1MV;
import p000X.C1SA;
import p000X.C63082tI;
import p000X.InterfaceC12750aj;

/* loaded from: classes2.dex */
public class Analytics2Analytics implements Analytics {
    public final InterfaceC12750aj A00;
    public final EventLogSubscriber A01;

    public Analytics2Analytics(InterfaceC12750aj interfaceC12750aj) {
        final String[] strArr = {"AdvancedCrypto", "CarrierMessaging", "FBBroker", "TAM", "FBLegacyBroker", "Interop"};
        this.A01 = new EventLogSubscriber(strArr) { // from class: X.1Xe
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00d9  */
            /* JADX WARN: Type inference failed for: r11v2, types: [java.util.HashMap] */
            /* JADX WARN: Type inference failed for: r11v3, types: [java.util.AbstractMap, java.util.HashMap] */
            /* JADX WARN: Type inference failed for: r11v4, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
            @Override // com.facebook.msys.mci.EventLogSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onLogTalEvent(EventLoggingData eventLoggingData) {
                int i;
                ?? A0w;
                String strValueOf = String.valueOf(eventLoggingData.mEventId);
                C1MV c1mv = (C1MV) this.A00.A00.get();
                C63082tI c63082tIA01 = C1MV.A01(c1mv, c1mv.A09.D86(strValueOf), C0RG.A00, strValueOf, eventLoggingData.mLogMode == 1);
                C62112rg c62112rg = new C62112rg();
                boolean z = false;
                c62112rg.A01 = false;
                c62112rg.A00 = c63082tIA01;
                if (c62112rg.isSampled()) {
                    HashMap map = new HashMap();
                    C2NA[] c2naArr = eventLoggingData.mParams;
                    int length = c2naArr.length;
                    while (true) {
                        if (i < length) {
                            C2NA c2na = c2naArr[i];
                            String string = Long.toString(c2na.A02);
                            boolean z2 = (c2na.A00 & 1) > 0;
                            Object objValueOf = null;
                            switch (c2na.A01) {
                                case 0:
                                case 22:
                                    if (z2 || c2na.A03 != null) {
                                        if (c2na.A03 != null) {
                                            objValueOf = Long.valueOf(((Number) c2na.A03).longValue());
                                        }
                                        map.put(string, objValueOf);
                                    }
                                    break;
                                case 1:
                                case 23:
                                    if (z2 || c2na.A03 != null) {
                                        if (c2na.A03 != null) {
                                            objValueOf = Double.valueOf(((Number) c2na.A03).doubleValue());
                                        }
                                        map.put(string, objValueOf);
                                    }
                                    break;
                                case 2:
                                case 3:
                                case 4:
                                case 24:
                                    i = (!z2 && c2na.A03 == null) ? i + 1 : 0;
                                    A0w = c2na.A03;
                                    map.put(string, A0w);
                                    break;
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 13:
                                    if (c2na.A03 != null) {
                                        A0w = c2na.A03;
                                    } else if (z2) {
                                        A0w = AnonymousClass001.A0t();
                                    }
                                    map.put(string, A0w);
                                case 14:
                                case 15:
                                case 16:
                                case 17:
                                    if (c2na.A03 != null) {
                                        A0w = AnonymousClass001.A0w();
                                        Iterator itA12 = AnonymousClass001.A12((Map) c2na.A03);
                                        while (itA12.hasNext()) {
                                            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                            A0w.put(Long.toString(AnonymousClass001.A07(entryA13.getKey())), entryA13.getValue());
                                        }
                                    } else if (z2) {
                                        A0w = AnonymousClass001.A0w();
                                    }
                                    map.put(string, A0w);
                                case 18:
                                case 19:
                                case 20:
                                case 21:
                                    if (c2na.A03 != null) {
                                    }
                                    map.put(string, A0w);
                                    break;
                            }
                        } else {
                            z = !map.containsKey("event_id");
                            if (z && (!map.containsKey("__is_tal_event"))) {
                                map.put("event_id", Long.valueOf(eventLoggingData.mEventId));
                                map.put("__is_tal_event", true);
                                for (Map.Entry entry : map.entrySet()) {
                                    Object value = entry.getValue();
                                    if (value instanceof Boolean) {
                                        c62112rg.A5N((String) entry.getKey(), (Boolean) value);
                                    } else if (value instanceof Double) {
                                        c62112rg.A5g(AnonymousClass001.A0j(entry), (Double) value);
                                    } else if (value instanceof Long) {
                                        c62112rg.A6X((String) entry.getKey(), (Long) value);
                                    } else if ((value instanceof String) || value == null) {
                                        c62112rg.A7f((String) entry.getKey(), (String) value);
                                    } else if (value instanceof List) {
                                        c62112rg.A7u((String) entry.getKey(), (List) value);
                                    } else {
                                        if (!(value instanceof Map)) {
                                            throw AnonymousClass001.A0L("Unexpected value type.");
                                        }
                                        c62112rg.A6Z((String) entry.getKey(), (Map) value);
                                    }
                                }
                                c63082tIA01.A09();
                                return;
                            }
                        }
                    }
                    C1RM.A01(z);
                    throw C0RU.createAndThrow();
                }
            }
        };
        this.A00 = interfaceC12750aj;
    }

    public static void A00(C066006y c066006y, List list) {
        for (Object obj : list) {
            if (obj == null) {
                C066006y.A00(c066006y, null);
            } else if ((obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof String)) {
                C066006y.A00(c066006y, obj);
            } else if (obj instanceof List) {
                A00(c066006y.A0C(), (List) obj);
            } else {
                if (!(obj instanceof Map)) {
                    throw AnonymousClass001.A0L("Unexpected value type.");
                }
                A01(c066006y.A0D(), (Map) obj);
            }
        }
    }

    public static void A01(C06T c06t, Map map) {
        String strA0j;
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value == null) {
                strA0j = AnonymousClass001.A0j(entry);
                value = null;
            } else if (value instanceof Map) {
                A01(c06t.A0D(AnonymousClass001.A0j(entry)), (Map) value);
            } else if (value instanceof List) {
                A00(c06t.A0C(AnonymousClass001.A0j(entry)), (List) value);
            } else {
                if (!(value instanceof Boolean) && !(value instanceof Number) && !(value instanceof String)) {
                    throw AnonymousClass001.A0L("Unexpected value type.");
                }
                strA0j = (String) entry.getKey();
            }
            C06T.A00(c06t, value, strA0j);
        }
    }

    @Override // com.facebook.msys.mci.Analytics
    public EventLogSubscriber getTalEventSubscriber() {
        return this.A01;
    }

    @Override // com.facebook.msys.mci.Analytics
    public void log(int i, int i2, boolean z, String str, String str2, long j, Map map, Map map2, List list) {
        C63082tI c63082tIA01 = C1MV.A01((C1MV) this.A00.get(), SamplingResult.A00(), C0RG.A00, String.valueOf(i), z);
        c63082tIA01.A03 = C1SA.A00(C0RG.A02) | c63082tIA01.A03;
        c63082tIA01.A0C("event_type", Integer.valueOf(i2));
        c63082tIA01.A0D("category", str);
        c63082tIA01.A0D(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, str2);
        c63082tIA01.A0B("realtime", Boolean.valueOf(z));
        c63082tIA01.A0C("event_instance_id", Long.valueOf(j));
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                Object value = entryA13.getValue();
                c63082tIA01.A0D(strA0j, value != null ? value.toString() : null);
            }
        }
        if (map2 != null) {
            A01(c63082tIA01.A07().A0D("event_annotations"), map2);
        }
        if (list != null) {
            A00(c63082tIA01.A07().A0C("eav"), list);
        }
        c63082tIA01.A09();
    }
}
