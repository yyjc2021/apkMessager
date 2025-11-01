package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.facebook.storage.monitor.fbapps.FBAppsStorageResourceMonitor;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.45f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC874645f implements InterfaceC883849v {
    public Boolean A00;
    public Boolean A01;
    public final C2O5 A02;
    public final C37621jq A03;
    public final C32411Zu A04;
    public final Map A05;
    public final Executor A06;
    public final LightweightQuickPerformanceLogger A07;

    public AbstractC874645f(C32411Zu c32411Zu) {
        C24750yX.A0G(c32411Zu, 1);
        this.A04 = c32411Zu;
        Map mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        C24750yX.A0C(mapSynchronizedMap);
        this.A05 = mapSynchronizedMap;
        this.A02 = c32411Zu.A01("eviction.v2");
        this.A06 = c32411Zu.A03(C0RG.A00);
        this.A03 = (C37621jq) c32411Zu.A01.A00.get();
        this.A07 = QuickPerformanceLoggerProvider.getQPLInstance();
    }

    public long A00(C878147b c878147b) {
        C1S6 c1s6 = c878147b.A01;
        if (c1s6 == null) {
            return 0L;
        }
        if (this.A01 == null) {
            boolean zA04 = ((FBAppsStorageResourceMonitor) C273418w.A0D(this.A04.A05)).A04();
            Boolean boolValueOf = Boolean.valueOf(zA04);
            this.A01 = boolValueOf;
            C24750yX.A0F(boolValueOf);
            if (zA04) {
                this.A00 = AnonymousClass001.A0K();
            }
        }
        Boolean bool = this.A01;
        C24750yX.A0F(bool);
        if (bool.booleanValue()) {
            long j = c1s6.A02;
            if (j > 0) {
                return j;
            }
        }
        Boolean boolValueOf2 = this.A00;
        if (boolValueOf2 == null) {
            boolValueOf2 = Boolean.valueOf(this.A04.A04());
            this.A00 = boolValueOf2;
        }
        C24750yX.A0F(boolValueOf2);
        if (boolValueOf2.booleanValue()) {
            long j2 = c1s6.A01;
            if (j2 > 0) {
                return j2;
            }
        }
        return c1s6.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C5PE A01(C878147b c878147b, File file) {
        long j;
        SHX shxA00;
        BTS bts;
        C24750yX.A0G(file, 0);
        int iRandom = (int) (Math.random() * 2.147483647E9d);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A07;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerStart(38469640, iRandom);
            lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, c878147b.A00);
        }
        try {
            C2OZ c2oz = (C2OZ) this;
            C4ZY c4zyA04 = c2oz.A04(c878147b, file, c2oz.A00);
            String str = c878147b.A00;
            C37621jq c37621jq = this.A03;
            if (c37621jq != null && str != null) {
                String strA00 = C1SX.A00(file);
                C24750yX.A0G(strA00, 1);
                C38161kz c38161kzA00 = C37621jq.A00(c37621jq, str, strA00, "stash_extras");
                if (c38161kzA00.exists() && c38161kzA00.length() > 0) {
                    InterfaceC76623fe interfaceC76623feA01 = c37621jq.A01(str, strA00, "stash_extras");
                    C4X1 c4x1 = new C4X1();
                    c4x1.A01 = c4zyA04;
                    c4x1.A02 = interfaceC76623feA01;
                    c4x1.A00 = System.currentTimeMillis();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4zyA04 = c4x1;
                }
            }
            long jA00 = A00(c878147b);
            C1S7 c1s7 = c878147b.A02;
            long j2 = c1s7 != null ? c1s7.A00 : 0L;
            Collection collectionAYb = c4zyA04.AYb();
            if ((jA00 > 0 || j2 > 0) && !collectionAYb.isEmpty()) {
                long jCurrentTimeMillis = j2 <= 0 ? -1L : System.currentTimeMillis() - (1000 * j2);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = collectionAYb.iterator();
                boolean z = false;
                boolean z2 = false;
                long j3 = Long.MAX_VALUE;
                long j4 = 0;
                long j5 = 0;
                int i = 0;
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    C24750yX.A0G(strA0h, 2);
                    C5PJ c5pj = new C5PJ();
                    c5pj.A03 = strA0h;
                    long[] itemInformation = c4zyA04.getItemInformation(strA0h);
                    long j6 = itemInformation[0];
                    c5pj.A02 = j6;
                    long j7 = itemInformation[1];
                    c5pj.A01 = j7;
                    long j8 = itemInformation[2];
                    c5pj.A00 = j8;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c5pj);
                    if (!z) {
                        z = j6 == Long.MIN_VALUE;
                    }
                    if (!z2) {
                        z2 = j6 == Long.MAX_VALUE;
                    }
                    if (j7 < j3) {
                        j3 = j7;
                    }
                    j4 += j8;
                    if (j6 == Long.MAX_VALUE) {
                        j5 += j8;
                        i++;
                    }
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                int size = arrayListA0t.size();
                if (z) {
                    ListIterator listIterator = arrayListA0t.listIterator();
                    j = 0;
                    while (listIterator.hasNext()) {
                        C5PJ c5pj2 = (C5PJ) listIterator.next();
                        if (c5pj2.A02 == Long.MIN_VALUE) {
                            listIterator.remove();
                            AnonymousClass001.A1E(c5pj2.A03, mapA0w, 3);
                            j += c5pj2.A00;
                            size--;
                        }
                    }
                } else {
                    j = 0;
                }
                if (jCurrentTimeMillis >= 0) {
                    C0VB.A02(arrayListA0t, new Comparator() { // from class: X.5PM
                        @Override // java.util.Comparator
                        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                            return C24750yX.A01(((C5PJ) obj).A01, ((C5PJ) obj2).A01);
                        }
                    });
                    ListIterator listIterator2 = arrayListA0t.listIterator();
                    while (listIterator2.hasNext()) {
                        C5PJ c5pj3 = (C5PJ) listIterator2.next();
                        if (c5pj3.A01 > jCurrentTimeMillis || c5pj3.A02 == Long.MAX_VALUE) {
                            break;
                        }
                        listIterator2.remove();
                        AnonymousClass001.A1E(c5pj3.A03, mapA0w, 2);
                        j += c5pj3.A00;
                        size--;
                    }
                }
                if (jA00 <= 0) {
                    if (j3 == Long.MAX_VALUE) {
                        j3 = 0;
                    }
                    shxA00 = TK5.A00(size, i, j3, j4 - j, j, j5);
                } else {
                    C0VB.A02(arrayListA0t, new Comparator() { // from class: X.5PN
                        @Override // java.util.Comparator
                        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                            C5PJ c5pj4 = (C5PJ) obj;
                            C5PJ c5pj5 = (C5PJ) obj2;
                            long j9 = c5pj4.A02;
                            long j10 = c5pj5.A02;
                            if (j9 == j10) {
                                j10 = c5pj5.A01;
                                j9 = c5pj4.A01;
                            }
                            return C24750yX.A01(j10, j9);
                        }
                    });
                    Iterator it2 = arrayListA0t.iterator();
                    long j9 = 0;
                    while (it2.hasNext()) {
                        C5PJ c5pj4 = (C5PJ) it2.next();
                        if (c5pj4.A02 != Long.MAX_VALUE) {
                            long j10 = c5pj4.A00;
                            j9 += j10;
                            if (j9 > jA00) {
                                AnonymousClass001.A1E(c5pj4.A03, mapA0w, 3);
                                j += j10;
                                size--;
                            }
                        }
                    }
                    if (j3 == Long.MAX_VALUE) {
                        j3 = 0;
                    }
                    shxA00 = TK5.A00(size, i, j3, j4 - j, j, j5);
                }
                bts = new BTS(shxA00, mapA0w);
            } else {
                C08540Fu c08540FuA0E = C05A.A0E();
                SHX shx = new SHX();
                shx.A05 = 0L;
                shx.A02 = 0L;
                shx.A00 = 0;
                shx.A04 = 0L;
                shx.A03 = 0L;
                shx.A01 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bts = new BTS(shx, c08540FuA0E);
            }
            Iterator itA12 = AnonymousClass001.A12((Map) bts.A01);
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                String strA0j = AnonymousClass001.A0j(entryA13);
                int iA01 = AnonymousClass001.A01(entryA13.getValue());
                if (strA0j == null) {
                    throw AnonymousClass001.A0O();
                }
                if (c4zyA04.BcF(strA0j)) {
                    i4++;
                }
                if (!c4zyA04.remove(strA0j, iA01)) {
                    i5++;
                } else if (iA01 == 3) {
                    i2++;
                } else if (iA01 == 2) {
                    i3++;
                }
            }
            int size2 = collectionAYb.size();
            SHX shx2 = (SHX) bts.A00;
            C5PE c5pe = new C5PE();
            c5pe.A01 = i2;
            c5pe.A03 = i3;
            c5pe.A04 = i4;
            c5pe.A02 = i5;
            c5pe.A00 = size2;
            c5pe.A05 = shx2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "type", String.valueOf(c878147b.A03));
                int i6 = c5pe.A01;
                int i7 = c5pe.A03;
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "deleteCount", i6 + i7);
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "deleteCountSizeReason", i6);
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "deleteCountStaleReason", i7);
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "failCount", c5pe.A02);
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "unusedCount", c5pe.A04);
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "consideredCount", c5pe.A00);
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "path", file.getAbsolutePath());
                C1S6 c1s6 = c878147b.A01;
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "maxSize", c1s6 != null ? c1s6.A00 : 0L);
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "enforcedMaxSize", A00(c878147b));
                lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "staleAge", c1s7 != null ? c1s7.A00 : 0L);
                if (shx2 != null) {
                    lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "currentSize", shx2.A02);
                    lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "currentItemCount", shx2.A00);
                    lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "sizeDeleted", shx2.A04);
                    long j11 = shx2.A03;
                    if (j11 > 0) {
                        lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "neverRemoveSize", j11);
                        lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "neverRemoveCount", shx2.A01);
                    }
                    long j12 = shx2.A05;
                    if (j12 > 0) {
                        lightweightQuickPerformanceLogger.markerAnnotate(38469640, iRandom, "timeSinceOldestAccess", j12);
                    }
                }
                lightweightQuickPerformanceLogger.markerEnd(38469640, iRandom, (short) 2);
            }
            return c5pe;
        } catch (Throwable th) {
            if (lightweightQuickPerformanceLogger != null) {
                lightweightQuickPerformanceLogger.markerEnd(38469640, iRandom, (short) 3);
            }
            throw th;
        }
    }

    public Map A02() {
        C1S7 c1s7;
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA10 = AnonymousClass001.A10(this.A02.A00());
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            JSONObject jSONObject = (JSONObject) entryA13.getValue();
            if (strA0j != null && strA0j.length() != 0) {
                C24750yX.A0G(jSONObject, 0);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("size_config");
                String str = null;
                C1S6 c1s6A00 = jSONObjectOptJSONObject != null ? C1S6.A05.A00(jSONObjectOptJSONObject) : null;
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C18M.A00(2133));
                if (jSONObjectOptJSONObject2 != null) {
                    long jOptLong = jSONObjectOptJSONObject2.optLong(C18M.A00(581), -1L);
                    c1s7 = null;
                    if (jOptLong >= 0) {
                        c1s7 = new C1S7(jOptLong, jSONObjectOptJSONObject2.optBoolean(C18M.A00(464), false));
                    }
                } else {
                    c1s7 = null;
                }
                if (c1s6A00 != null || c1s7 != null) {
                    String strOptString = jSONObject.optString(AbstractC56223RyW.A00(2));
                    String strOptString2 = jSONObject.optString(C18M.A00(1259), "file");
                    if (strOptString != null && strOptString.length() != 0) {
                        str = strOptString;
                    }
                    C878147b c878147b = new C878147b(c1s6A00, c1s7, strOptString2, str);
                    if (c878147b.A02 != null || c878147b.A01 != null) {
                        if (c878147b.A00 == null) {
                            c878147b.A00 = jSONObject.optString(C18M.A00(184), "n/a");
                        }
                        mapA0w.put(new File(strA0j), c878147b);
                    }
                }
            }
        }
        Map map = this.A05;
        synchronized (map) {
            mapA0w.putAll(map);
        }
        return mapA0w;
    }

    public void A03() {
        Iterator itA12 = AnonymousClass001.A12(A02());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            final File file = (File) entryA13.getKey();
            final C878147b c878147b = (C878147b) entryA13.getValue();
            this.A06.execute(new Runnable(this) { // from class: X.5P8
                public static final String __redex_internal_original_name = "DefaultEvictionPluginController$requestCleanup$1";
                public final /* synthetic */ AbstractC874645f A00;

                {
                    this.A00 = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C878147b c878147b2 = c878147b;
                    AbstractC874645f abstractC874645f = this.A00;
                    File file2 = file;
                    synchronized (c878147b2) {
                        abstractC874645f.A01(c878147b2, file2);
                    }
                }
            });
        }
    }

    @Override // p000X.InterfaceC883849v
    public /* bridge */ /* synthetic */ void CJJ(final C1S5 c1s5, C4KT c4kt, final File file) throws IOException {
        File absoluteFile;
        final C878147b c878147b = (C878147b) c4kt;
        C24750yX.A0G(c1s5, 0);
        C24750yX.A0G(c878147b, 1);
        C24750yX.A0G(file, 2);
        String str = c878147b.A00;
        if (str == null) {
            str = c1s5.A03;
        }
        c878147b.A00 = str;
        Map map = this.A05;
        try {
            absoluteFile = file.getCanonicalFile();
            if (absoluteFile == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
        } catch (IOException unused) {
            absoluteFile = file.getAbsoluteFile();
            C24750yX.A0F(absoluteFile);
        }
        map.put(absoluteFile, c878147b);
        this.A06.execute(new Runnable() { // from class: X.2Qv
            public static final String __redex_internal_original_name = "DefaultEvictionPluginController$onPathRequested$1";

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                AbstractC874645f abstractC874645f = this;
                C1S5 c1s52 = c1s5;
                C878147b c878147b2 = c878147b;
                File file2 = file;
                try {
                    JSONObject jSONObject = new JSONObject();
                    C1S6 c1s6 = c878147b2.A01;
                    if (c1s6 != null) {
                        jSONObject.put("size_config", c1s6.DF8());
                    }
                    C1S7 c1s7 = c878147b2.A02;
                    if (c1s7 != null) {
                        jSONObject.put("staleness_config", c1s7.DF8());
                    }
                    jSONObject.put("eviction_type", c878147b2.A03);
                    String str2 = c878147b2.A00;
                    if (str2 != null) {
                        jSONObject.put(AbstractC56223RyW.A00(2), str2);
                    }
                    jSONObject.put("feature_name", c1s52.A03);
                    abstractC874645f.A02.A02(C1SX.A00(file2), jSONObject);
                } catch (JSONException unused2) {
                }
            }
        });
    }
}
