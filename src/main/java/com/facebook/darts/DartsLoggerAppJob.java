package com.facebook.darts;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC12100Xa;
import p000X.AbstractC18180ln;
import p000X.AbstractC18190lo;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44810L6p;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.BSi;
import p000X.C056302e;
import p000X.C05A;
import p000X.C06F;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C48208Mvx;
import p000X.C48245Mxq;
import p000X.ECH;
import p000X.MW7;
import p000X.N12;
import p000X.NFW;

/* loaded from: classes9.dex */
public final class DartsLoggerAppJob {
    /* JADX WARN: Removed duplicated region for block: B:314:0x0106 A[PHI: r2
      0x0106: PHI (r2v12 java.util.List) = (r2v17 java.util.List), (r2v18 java.util.List), (r2v19 java.util.List), (r2v20 java.util.List), (r2v21 java.util.List) binds: [B:311:0x00f6, B:312:0x00f8, B:313:0x00fa, B:304:0x00c9, B:306:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:502:0x003a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00() {
        SignalConfig signalConfig;
        List listA0e;
        String strA0j;
        int i;
        Integer numA0e;
        String strValueOf;
        float fFloatValue;
        Float fA0k;
        C48208Mvx c48208Mvx = (C48208Mvx) AbstractC29061Hl.A06(C18P.A0K(), 131954);
        ImmutableMap immutableMap = (ImmutableMap) ((NFW) C273418w.A0D(c48208Mvx.A04)).A09.getValue();
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (c48208Mvx.A0D && immutableMap != null && !immutableMap.isEmpty()) {
            System.nanoTime();
            Iterator itA15 = ECH.A15(immutableMap);
            while (itA15.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA15);
                Object key = entryA13.getKey();
                SignalConfig signalConfig2 = (SignalConfig) entryA13.getValue();
                EventId eventId = signalConfig2.A04;
                long j = signalConfig2.A03;
                String str = signalConfig2.A07;
                Float f = signalConfig2.A05;
                Integer num = signalConfig2.A06;
                Boolean bool = false;
                C24750yX.A0G(key, 0);
                C18O.A1L(eventId, 1, str);
                long jA00 = C273418w.A00(c48208Mvx.A03) - j;
                if (j == 0) {
                    jA00 = c48208Mvx.A00;
                } else if (j == -1) {
                    jA00 = (bool.equals(true) ? c48208Mvx.A0C : c48208Mvx.A0B).get();
                }
                Object objValueOf = null;
                String strA0c = jA00 < c48208Mvx.A00 ? AnonymousClass001.A0c(key, ((MW7) C273418w.A0D(c48208Mvx.A06)).A07) : null;
                C273418w.A0G(c48208Mvx.A06);
                if (str.equals("concat")) {
                    boolean z = c48208Mvx.A0E;
                    if (num != null) {
                        if (!z || c48208Mvx.A0F) {
                            ArrayList arrayListA00 = c48208Mvx.A02.A00(eventId, f, jA00);
                            int iIntValue = num.intValue();
                            List listA0p = AbstractC12100Xa.A0p(arrayListA00, iIntValue);
                            int size = iIntValue - listA0p.size();
                            listA0e = listA0p;
                            listA0e = listA0p;
                            if (strA0c != null && size > 0) {
                                listA0e = AbstractC12100Xa.A0e(AbstractC12100Xa.A0p(C18O.A0w(strA0c, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0), size), listA0p);
                            }
                            strA0j = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, listA0e, null);
                            strA0c = strA0j;
                            if (strA0j != null) {
                                linkedHashMapA10.put(key, strA0c);
                            }
                        } else {
                            N12 n12 = c48208Mvx.A01;
                            if (n12 != null) {
                                synchronized (n12) {
                                    n12.A08.get(eventId);
                                    strA0c = "";
                                }
                                linkedHashMapA10.put(key, strA0c);
                            } else {
                                continue;
                            }
                        }
                    } else if (!z || c48208Mvx.A0F) {
                        ArrayList arrayListA002 = c48208Mvx.A02.A00(eventId, f, jA00);
                        listA0e = arrayListA002;
                        if (strA0c != null) {
                            listA0e = arrayListA002;
                            if (strA0c.length() == 0) {
                                strA0j = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, listA0e, null);
                            } else if (arrayListA002.isEmpty()) {
                                linkedHashMapA10.put(key, strA0c);
                            } else {
                                strA0j = AbstractC10760Rg.A0b(C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA002, null), strA0c, ',');
                            }
                            strA0c = strA0j;
                            if (strA0j != null) {
                            }
                        }
                    } else {
                        N12 n122 = c48208Mvx.A01;
                        if (n122 != null) {
                            synchronized (n122) {
                                n122.A08.get(eventId);
                                strA0c = "";
                            }
                            linkedHashMapA10.put(key, strA0c);
                        } else {
                            continue;
                        }
                    }
                } else {
                    boolean zEquals = str.equals("count");
                    strA0j = ConstantsKt.CAMERA_ID_FRONT;
                    if (!zEquals) {
                        if (str.equals("sum")) {
                            if (!c48208Mvx.A0E || c48208Mvx.A0F) {
                                C48245Mxq c48245Mxq = c48208Mvx.A02;
                                synchronized (c48245Mxq) {
                                    List listA0y = AbstractC44810L6p.A0y(eventId, c48245Mxq.A00);
                                    fFloatValue = 0.0f;
                                    if (listA0y != null) {
                                        for (int iA05 = AnonymousClass001.A05(listA0y); -1 < iA05; iA05--) {
                                            BSi bSi = (BSi) listA0y.get(iA05);
                                            if (bSi.A00 < jA00) {
                                                break;
                                            }
                                            if (((Float) bSi.A02) != null && (f == null || ((Float) bSi.A02).floatValue() >= f.floatValue())) {
                                                fFloatValue += ((Float) bSi.A02).floatValue();
                                            }
                                        }
                                    }
                                }
                                strA0j = (strA0c == null || (fA0k = AbstractC18190lo.A0k(strA0c)) == null) ? String.valueOf(fFloatValue) : String.valueOf(fFloatValue + fA0k.floatValue());
                            } else {
                                N12 n123 = c48208Mvx.A01;
                                if (n123 != null) {
                                    synchronized (n123) {
                                        n123.A08.get(eventId);
                                    }
                                    objValueOf = Float.valueOf(0.0f);
                                }
                                strValueOf = String.valueOf(objValueOf);
                                if (strValueOf != null) {
                                }
                            }
                        } else if (!str.equals("avg")) {
                            continue;
                        } else if (c48208Mvx.A0E && !c48208Mvx.A0F) {
                            N12 n124 = c48208Mvx.A01;
                            if (n124 != null) {
                                synchronized (n124) {
                                    n124.A08.get(eventId);
                                }
                                objValueOf = Float.valueOf(0.0f);
                            }
                            strA0j = String.valueOf(objValueOf);
                        }
                        strA0c = strA0j;
                        if (strA0j != null) {
                        }
                    } else if (!c48208Mvx.A0E || c48208Mvx.A0F) {
                        C48245Mxq c48245Mxq2 = c48208Mvx.A02;
                        synchronized (c48245Mxq2) {
                            List listA0y2 = AbstractC44810L6p.A0y(eventId, c48245Mxq2.A00);
                            i = 0;
                            if (listA0y2 != null) {
                                for (int iA052 = AnonymousClass001.A05(listA0y2); -1 < iA052; iA052--) {
                                    BSi bSi2 = (BSi) listA0y2.get(iA052);
                                    if (bSi2.A00 < jA00) {
                                        break;
                                    }
                                    if (f == null || (((Float) bSi2.A02) != null && ((Float) bSi2.A02).floatValue() >= f.floatValue())) {
                                        i++;
                                    }
                                }
                            }
                        }
                        strA0j = (strA0c == null || (numA0e = AbstractC18180ln.A0e(strA0c)) == null) ? String.valueOf(i) : String.valueOf(numA0e.intValue() + i);
                        strA0c = strA0j;
                        if (strA0j != null) {
                        }
                    } else {
                        N12 n125 = c48208Mvx.A01;
                        if (n125 != null) {
                            synchronized (n125) {
                                n125.A08.get(eventId);
                            }
                            objValueOf = 0;
                        }
                        strValueOf = String.valueOf(objValueOf);
                        if (strValueOf != null) {
                            strA0j = strValueOf;
                        }
                        strA0c = strA0j;
                        if (strA0j != null) {
                        }
                    }
                }
            }
            System.nanoTime();
            if (c48208Mvx.A0G) {
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08)).markerStart(635578356);
                Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                while (itA10.hasNext()) {
                    Map.Entry entryA132 = AnonymousClass001.A13(itA10);
                    String strA0j2 = AnonymousClass001.A0j(entryA132);
                    String strA0i = AnonymousClass001.A0i(entryA132);
                    Integer numA0e2 = AbstractC18180ln.A0e(strA0i);
                    Double dA0j = AbstractC18190lo.A0j(strA0i);
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08);
                    if (numA0e2 != null) {
                        lightweightQuickPerformanceLogger.markerAnnotate(635578356, strA0j2, numA0e2.intValue());
                    } else if (dA0j != null) {
                        lightweightQuickPerformanceLogger.markerAnnotate(635578356, strA0j2, dA0j.doubleValue());
                    } else {
                        lightweightQuickPerformanceLogger.markerAnnotate(635578356, strA0j2, strA0i);
                    }
                }
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08)).markerAnnotate(635578356, "signals", C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableMap.keySet(), null));
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08)).markerAnnotate(635578356, "signals_count", immutableMap.keySet().size());
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08)).markerAnnotate(635578356, C18M.A00(564), linkedHashMapA10.keySet().size());
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08)).markerAnnotate(635578356, Property.SYMBOL_Z_ORDER_SOURCE, "bg");
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = (LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08);
                boolean z2 = c48208Mvx.A0E;
                lightweightQuickPerformanceLogger2.markerAnnotate(635578356, "use_file", String.valueOf(z2));
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08)).markerAnnotate(635578356, "use_mldw", String.valueOf(c48208Mvx.A0F));
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08)).markerAnnotate(635578356, "mldw_loaded", String.valueOf(((MW7) C273418w.A0D(c48208Mvx.A06)).A0A.get()));
                if (z2) {
                    N12 n126 = c48208Mvx.A01;
                    ((LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08)).markerAnnotate(635578356, "file_loaded", String.valueOf(AbstractC22358AkJ.A1a(n126 != null ? Boolean.valueOf(n126.A09.get()) : null)));
                }
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08)).markerAnnotate(635578356, AnonymousClass000.A00(77), AbstractC22358AkJ.A06(linkedHashMapA10.toString()));
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c48208Mvx.A08)).markerEnd(635578356, (short) 2);
            }
            C273418w.A0G(c48208Mvx.A06);
        }
        Map mapA0A = C05A.A0A((ImmutableMap) ((NFW) C273418w.A0D(c48208Mvx.A04)).A09.getValue());
        Map mapA0A2 = C05A.A0A(linkedHashMapA10);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        long jA002 = C273418w.A00(c48208Mvx.A03);
        Iterator itA12 = AnonymousClass001.A12(mapA0A2);
        while (itA12.hasNext()) {
            Map.Entry entryA133 = AnonymousClass001.A13(itA12);
            Object key2 = entryA133.getKey();
            String strA0i2 = AnonymousClass001.A0i(entryA133);
            if (strA0i2.length() != 0 && (signalConfig = (SignalConfig) mapA0A.get(key2)) != null) {
                long j2 = signalConfig.A03;
                if (j2 > 0) {
                    arrayListA0t.add(key2);
                    arrayListA0t2.add(strA0i2);
                    arrayListA0t3.add(String.valueOf(j2 + jA002));
                }
            }
        }
        if (!arrayListA0t.isEmpty()) {
            C06F c06fA0E = C18O.A0E((C056302e) C273418w.A0D(c48208Mvx.A05), c48208Mvx.A09);
            c06fA0E.A0A("NAMES", AbstractC12100Xa.A0b(";", "", "", arrayListA0t, null, -1));
            c06fA0E.A0A("VALUES", AbstractC12100Xa.A0b(";", "", "", arrayListA0t2, null, -1));
            c06fA0E.A0A("TIMESTAMPS", AbstractC12100Xa.A0b(";", "", "", arrayListA0t3, null, -1));
            c06fA0E.A05();
        }
        arrayListA0t.size();
    }
}
