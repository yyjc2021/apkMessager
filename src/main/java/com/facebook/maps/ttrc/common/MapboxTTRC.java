package com.facebook.maps.ttrc.common;

import android.util.Pair;
import com.facebook.quicklog.MarkerEditor;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36435HSq;
import p000X.AnonymousClass001;
import p000X.C0NH;
import p000X.C18N;
import p000X.C4D5;
import p000X.C52681PrZ;
import p000X.C53371QEg;
import p000X.EnumC52238Phi;
import p000X.QNY;
import p000X.RunnableC54727RKo;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class MapboxTTRC {
    public static C0NH sFbErrorReporter = null;
    public static MapboxTTRC sInstance = null;
    public static final C52681PrZ sMidgardRequestTracker;
    public static int sStyleImageMissingCount = 1;
    public static C4D5 sTTRCTrace = null;
    public static C53371QEg sTTRCTraceProvider = null;
    public static int sUncategorizedResponseCount = 0;
    public static int sUnknownEndMarkerId = 900;
    public static final Map mSeenUrls = AnonymousClass001.A0w();
    public static final QNY sMidgardRequests = new QNY();

    static {
        RunnableC54727RKo runnableC54727RKo = new RunnableC54727RKo();
        C52681PrZ c52681PrZ = new C52681PrZ();
        c52681PrZ.A02 = -1;
        c52681PrZ.A05 = AnonymousClass001.A0x();
        c52681PrZ.A04 = runnableC54727RKo;
        c52681PrZ.A03 = MapboxTTRC.class;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sMidgardRequestTracker = c52681PrZ;
    }

    public static synchronized void cancel(String str) {
        C4D5 c4d5 = sTTRCTrace;
        if (c4d5 != null) {
            c4d5.Bdj(str);
        }
        clearTrace();
    }

    public static synchronized void clearTrace() {
        mSeenUrls.clear();
        QNY qny = sMidgardRequests;
        qny.A02.clear();
        qny.A00 = 0;
        qny.A01 = 0;
        sStyleImageMissingCount = 1;
        C52681PrZ c52681PrZ = sMidgardRequestTracker;
        synchronized (c52681PrZ.A03) {
            c52681PrZ.A02 = -1;
            c52681PrZ.A05.clear();
            c52681PrZ.A00 = 0;
            c52681PrZ.A01 = 0;
            c52681PrZ.A06 = false;
        }
        sUncategorizedResponseCount = 0;
        sTTRCTrace = null;
    }

    public static synchronized void fail(String str) {
        C4D5 c4d5 = sTTRCTrace;
        if (c4d5 != null) {
            c4d5.ATA(str);
            sFbErrorReporter.DBI("MapboxTTRC", str);
        }
        clearTrace();
    }

    public static synchronized void initialize(C0NH c0nh, C53371QEg c53371QEg) {
        if (sInstance == null) {
            MapboxTTRC mapboxTTRC = new MapboxTTRC();
            sTTRCTraceProvider = c53371QEg;
            sFbErrorReporter = c0nh;
            for (EnumC52238Phi enumC52238Phi : EnumC52238Phi.values()) {
                mSeenUrls.put(enumC52238Phi, new QNY());
            }
            sInstance = mapboxTTRC;
        }
    }

    public static synchronized void onMidgardRequest(String str, int i, int i2, int i3, String str2) {
        int i4;
        if (sTTRCTrace != null) {
            QNY qny = sMidgardRequests;
            Map map = qny.A02;
            if (!map.containsKey(str) && (i4 = qny.A00) <= 20) {
                int i5 = i4 + 1;
                qny.A00 = i5;
                C18N.A1N(str, map, i5);
            }
            C52681PrZ c52681PrZ = sMidgardRequestTracker;
            C4D5 c4d5 = sTTRCTrace;
            synchronized (c52681PrZ.A03) {
                if (!c52681PrZ.A06) {
                    if (c52681PrZ.A02 == -1) {
                        c4d5.Bib("zoom_invalid", true);
                        c52681PrZ.A04.run();
                        c52681PrZ.A06 = true;
                    }
                    if (i == c52681PrZ.A02) {
                        Set set = c52681PrZ.A05;
                        if (!set.contains(str)) {
                            set.add(str);
                        }
                    }
                }
            }
            String strA0V = AbstractC10760Rg.A0V("midgard_request_", qny.A00(str));
            MarkerEditor markerEditorDLt = sTTRCTrace.DLt();
            markerEditorDLt.point(AbstractC10760Rg.A0k(strA0V, "_", "begin"));
            markerEditorDLt.markerEditingCompleted();
        }
    }

    public static synchronized void onMidgardResponse(String str, int i, int i2, int i3) {
        if (sTTRCTrace != null) {
            QNY qny = sMidgardRequests;
            if (!qny.A02.containsKey(str)) {
                qny.A01++;
            }
            C52681PrZ c52681PrZ = sMidgardRequestTracker;
            synchronized (c52681PrZ.A03) {
                if (!c52681PrZ.A06) {
                    Set set = c52681PrZ.A05;
                    if (set.contains(str)) {
                        int i4 = c52681PrZ.A01 + 1;
                        c52681PrZ.A01 = i4;
                        if (i4 == c52681PrZ.A00) {
                            c52681PrZ.A04.run();
                            c52681PrZ.A06 = true;
                        } else {
                            set.remove(str);
                        }
                    }
                }
            }
            String strA0V = AbstractC10760Rg.A0V("midgard_request_", qny.A00(str));
            MarkerEditor markerEditorDLt = sTTRCTrace.DLt();
            markerEditorDLt.point(AbstractC10760Rg.A0k(strA0V, "_", "end"));
            markerEditorDLt.markerEditingCompleted();
        }
    }

    public static synchronized void onUrlRequest(int i, int i2, String str, String str2) {
        int i3;
        if (sTTRCTrace != null) {
            EnumC52238Phi enumC52238PhiA00 = EnumC52238Phi.A00(i2);
            if (enumC52238PhiA00 == EnumC52238Phi.STYLE) {
                sTTRCTrace.Bia("style_url", str);
                sTTRCTrace.Bib("using_facebook_tiles", !str.toLowerCase(Locale.US).contains("mapbox"));
            }
            Map map = mSeenUrls;
            QNY qny = (QNY) map.get(enumC52238PhiA00);
            if (qny == null) {
                qny = new QNY();
                map.put(enumC52238PhiA00, qny);
            }
            Map map2 = qny.A02;
            if (!map2.containsKey(str) && (i3 = qny.A00) <= 20) {
                int i4 = i3 + 1;
                qny.A00 = i4;
                C18N.A1N(str, map2, i4);
            }
            String strA0r = AbstractC10760Rg.A0r(enumC52238PhiA00.markerName, "_", "_", qny.A00(str), i);
            MarkerEditor markerEditorDLt = sTTRCTrace.DLt();
            markerEditorDLt.point(AbstractC10760Rg.A0k(strA0r, "_", "begin"));
            markerEditorDLt.markerEditingCompleted();
        }
    }

    public static synchronized void onUrlResponse(int i, int i2, String str, boolean z, int i3) {
        int iA00;
        if (sTTRCTrace != null) {
            QNY qny = (QNY) mSeenUrls.get(EnumC52238Phi.A00(i2));
            if (qny != null) {
                iA00 = qny.A00(str);
                if (!qny.A02.containsKey(str)) {
                    qny.A01++;
                }
                if (iA00 == 999) {
                }
                String strA0r = AbstractC10760Rg.A0r(EnumC52238Phi.A00(i2).markerName, "_", "_", iA00, i);
                MarkerEditor markerEditorDLt = sTTRCTrace.DLt();
                markerEditorDLt.point(AbstractC10760Rg.A0k(strA0r, "_", "end"));
                markerEditorDLt.annotate(AbstractC10760Rg.A0k(strA0r, "_", "cached"), z);
                markerEditorDLt.annotate(AbstractC10760Rg.A0k(strA0r, "_", "size"), i3);
                markerEditorDLt.markerEditingCompleted();
                EnumC52238Phi.A00(i2);
            } else {
                sUncategorizedResponseCount++;
            }
            iA00 = sUnknownEndMarkerId;
            sUnknownEndMarkerId = iA00 + 1;
            String strA0r2 = AbstractC10760Rg.A0r(EnumC52238Phi.A00(i2).markerName, "_", "_", iA00, i);
            MarkerEditor markerEditorDLt2 = sTTRCTrace.DLt();
            markerEditorDLt2.point(AbstractC10760Rg.A0k(strA0r2, "_", "end"));
            markerEditorDLt2.annotate(AbstractC10760Rg.A0k(strA0r2, "_", "cached"), z);
            markerEditorDLt2.annotate(AbstractC10760Rg.A0k(strA0r2, "_", "size"), i3);
            markerEditorDLt2.markerEditingCompleted();
            EnumC52238Phi.A00(i2);
        }
    }

    public static Pair projectCoordinateToTile(double d, double d2, int i) {
        double d3 = 1 << i;
        return AbstractC36435HSq.A0e(Double.valueOf(((d2 + 180.0d) * d3) / 360.0d), Double.valueOf(((180.0d - (Math.log(Math.tan(((Math.max(-85.0511287798066d, Math.min(85.0511287798066d, d)) * 3.141592653589793d) / 360.0d) + 0.7853981633974483d)) * 57.29577951308232d)) * d3) / 360.0d));
    }
}
