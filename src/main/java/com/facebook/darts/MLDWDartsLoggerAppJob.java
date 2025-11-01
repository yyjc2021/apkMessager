package com.facebook.darts;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.mldw.DataValue;
import com.facebook.papaya.mldw.Feature;
import com.facebook.papaya.mldw.Host;
import com.facebook.papaya.mldw.type.FloatType;
import com.facebook.papaya.mldw.type.IntType;
import com.facebook.papaya.mldw.type.StringType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC18130li;
import p000X.AbstractC18180ln;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44813L6s;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0X7;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C4;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.ECH;
import p000X.MW7;
import p000X.NFW;

/* loaded from: classes9.dex */
public final class MLDWDartsLoggerAppJob {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00a8 A[Catch: Exception -> 0x027e, TryCatch #0 {Exception -> 0x027e, blocks: (B:120:0x0075, B:122:0x0079, B:147:0x0150, B:148:0x016d, B:149:0x0196, B:150:0x019d, B:152:0x01a4, B:155:0x01bc, B:157:0x01c9, B:171:0x0257, B:158:0x01d0, B:160:0x01e9, B:161:0x01f5, B:163:0x0204, B:164:0x0210, B:166:0x021f, B:167:0x022b, B:169:0x023a, B:173:0x025d, B:174:0x0278, B:126:0x0088, B:127:0x00a2, B:129:0x00a8, B:131:0x00be, B:134:0x00ca, B:136:0x00d0, B:137:0x00da, B:139:0x0111, B:142:0x011c, B:146:0x012a), top: B:184:0x0075 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00() {
        C0M4 c0m4;
        Iterator itA15;
        ImmutableMap immutableMap;
        int i;
        MW7 mw7 = (MW7) AbstractC29061Hl.A06(C18P.A0K(), 131957);
        if (mw7.A0A.get()) {
            return;
        }
        long jA00 = C273418w.A00(mw7.A04);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        boolean zAc4 = mobileConfigUnsafeContext.Ac4(36320317926817998L);
        Set set = mw7.A08;
        if (set.isEmpty()) {
            String strBGD = mobileConfigUnsafeContext.BGD(36883267877733801L);
            C24750yX.A0C(strBGD);
            Iterator it = C18O.A0w(strBGD, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0).iterator();
            while (it.hasNext()) {
                Long lA0g = AbstractC18180ln.A0g(AnonymousClass001.A0h(it));
                if (lA0g != null) {
                    set.add(lA0g);
                }
            }
        }
        if (mw7.A0C && (c0m4 = mw7.A02) != null && c0m4.get() != null) {
            try {
                boolean z = mw7.A0D;
                if (z) {
                    C0M4 c0m42 = mw7.A03;
                    C18N.A0V(c0m42).markerStart(635568130);
                    if (!zAc4) {
                        C18N.A0V(c0m42).markerAnnotate(635568130, "feature_ids", mobileConfigUnsafeContext.BGD(36883267877733801L));
                        C18N.A0V(c0m42).markerAnnotate(635568130, "feature_version", mw7.A00);
                        Host host = (Host) c0m4.get();
                        String strA00 = AbstractC165597oP.A00(220);
                        DataValue dataValue = DataValue.$redex_init_class;
                        immutableMap = (ImmutableMap) host.readFeatures(ImmutableMap.m424of((Object) strA00, (Object) new DataValue(Long.valueOf(jA00))), ImmutableSet.A08(set)).get();
                    }
                    Host host2 = (Host) c0m4.get();
                    ImmutableMap immutableMapA01 = ((NFW) C273418w.A0D(mw7.A05)).A01();
                    ImmutableList.Builder builder = ImmutableList.builder();
                    itA15 = ECH.A15(immutableMapA01);
                    while (itA15.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA15);
                        String strA0j = AnonymousClass001.A0j(entryA13);
                        SignalConfig signalConfig = (SignalConfig) entryA13.getValue();
                        long j = signalConfig.A03;
                        if (j > 0) {
                            String str = signalConfig.A07;
                            String str2 = C24750yX.areEqual(str, "concat") ? "GROUP_CONCAT(target_id, ',')" : C24750yX.areEqual(str, "count") ? "COUNT()" : C24750yX.areEqual(str, "sum") ? "SUM(value)" : "'unset'";
                            long j2 = jA00 - j;
                            Float f = signalConfig.A05;
                            String strA0Z = f != null ? AnonymousClass001.A0Z(f, " AND value >= ", AnonymousClass001.A0k()) : "";
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("SELECT '");
                            sbA0k.append(strA0j);
                            sbA0k.append("' as 'feature_name', ");
                            sbA0k.append(str2);
                            sbA0k.append(" as 'feature_value' FROM (fb_feed_event_dataset) WHERE event = ");
                            sbA0k.append(signalConfig.A04.value);
                            sbA0k.append(" AND timestamp_ms >= ");
                            sbA0k.append(j2);
                            builder.add((Object) AnonymousClass001.A0e(strA0Z, sbA0k));
                        }
                    }
                    immutableMap = (ImmutableMap) host2.readFeatures(ImmutableList.m411of((Object) AbstractC10760Rg.A0a("SELECT feature_name, feature_value FROM (", C18O.A0j(AnonymousClass000.A00(152), C1C4.A01(builder), null), ')'))).get();
                } else if (zAc4) {
                    Host host22 = (Host) c0m4.get();
                    ImmutableMap immutableMapA012 = ((NFW) C273418w.A0D(mw7.A05)).A01();
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    itA15 = ECH.A15(immutableMapA012);
                    while (itA15.hasNext()) {
                    }
                    immutableMap = (ImmutableMap) host22.readFeatures(ImmutableList.m411of((Object) AbstractC10760Rg.A0a("SELECT feature_name, feature_value FROM (", C18O.A0j(AnonymousClass000.A00(152), C1C4.A01(builder2), null), ')'))).get();
                } else {
                    Host host3 = (Host) c0m4.get();
                    String strA002 = AbstractC165597oP.A00(220);
                    DataValue dataValue2 = DataValue.$redex_init_class;
                    immutableMap = (ImmutableMap) host3.readFeatures(ImmutableMap.m424of((Object) strA002, (Object) new DataValue(Long.valueOf(jA00))), ImmutableSet.A08(set)).get();
                }
                C24750yX.A0F(immutableMap);
                Iterator itA152 = ECH.A15(immutableMap);
                while (itA152.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA152);
                    entryA132.getKey();
                    Feature feature = (Feature) entryA132.getValue();
                    feature.getRows();
                    int rows = feature.getRows() - 1;
                    if (rows >= 0) {
                        while (true) {
                            ImmutableList row = feature.getRow(i);
                            C24750yX.A0C(row);
                            if (row.size() != 2) {
                                C18960nH.A0E("Darts", "Feature has more than 2 columns!");
                            } else {
                                String stringValue = ((DataValue) row.get(0)).getStringValue();
                                C24750yX.A0C(stringValue);
                                DataValue dataValue3 = (DataValue) row.get(1);
                                if (dataValue3.getIsNull()) {
                                    C18960nH.A0E("Darts", AbstractC10760Rg.A0k("Feature ", stringValue, " is null"));
                                } else if (C24750yX.areEqual(dataValue3.getDataType(), new IntType())) {
                                    linkedHashMapA10.put(stringValue, String.valueOf(dataValue3.getIntValue()));
                                } else if (C24750yX.areEqual(dataValue3.getDataType(), new FloatType())) {
                                    linkedHashMapA10.put(stringValue, String.valueOf(dataValue3.getFloatValue()));
                                } else if (C24750yX.areEqual(dataValue3.getDataType(), new StringType())) {
                                    String stringValue2 = dataValue3.getStringValue();
                                    C24750yX.A0C(stringValue2);
                                    linkedHashMapA10.put(stringValue, C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, C0X7.A0B(AbstractC18130li.A0N(stringValue2, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0)), null));
                                }
                            }
                            i = i != rows ? i + 1 : 0;
                        }
                    }
                }
                if (z) {
                    C0M4 c0m43 = mw7.A03;
                    C18N.A0V(c0m43).markerAnnotate(635568130, "signals", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, linkedHashMapA10.keySet(), null));
                    C18N.A0V(c0m43).markerEnd(635568130, (short) 2);
                }
                mw7.A0A.set(true);
            } catch (Exception e) {
                C18960nH.A0H("Darts", "Failed to read MLDW features", e);
                if (mw7.A0D) {
                    C0M4 c0m44 = mw7.A03;
                    QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m44);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    quickPerformanceLoggerA0V.markerAnnotate(635568130, "error", message);
                    AbstractC44813L6s.A12(c0m44, 635568130);
                }
            }
        }
        mw7.A07 = linkedHashMapA10;
    }
}
