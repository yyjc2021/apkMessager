package com.facebook.http.historical;

import android.os.SystemClock;
import android.util.Log;
import android.util.LruCache;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.PatternSyntaxException;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0RU;
import p000X.C116005cv;
import p000X.C116195dH;
import p000X.C18P;

/* loaded from: classes4.dex */
public final class NetworkInfoMap {
    public static final NetworkInfoMap A08 = new NetworkInfoMap();
    public C116195dH A02;
    public boolean A03;
    public boolean A05;
    public String A06;
    public C116005cv A01 = null;
    public final LruCache A07 = new LruCache(20);
    public long A00 = 0;
    public boolean A04 = false;

    public NetworkInfoMap() throws NumberFormatException, IOException {
        if (this.A01 != null) {
            A01();
        }
    }

    private synchronized ArrayList A00() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = this.A07.snapshot().entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((C116195dH) ((Map.Entry) it.next()).getValue()).toString());
        }
        return arrayList;
    }

    private void A01() throws NumberFormatException, IOException {
        ArrayList arrayList;
        C116195dH c116195dH;
        LruCache lruCache = this.A07;
        lruCache.evictAll();
        this.A00 = SystemClock.elapsedRealtime();
        C116005cv c116005cv = this.A01;
        if (c116005cv == null) {
            AnonymousClass066.A00(c116005cv);
            throw C0RU.createAndThrow();
        }
        try {
            try {
                File file = new File(c116005cv.A00, c116005cv.A01);
                if (file.exists()) {
                    arrayList = new ArrayList();
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                        while (true) {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                } else {
                                    arrayList.add(line);
                                }
                            } catch (IOException | NullPointerException | SecurityException unused) {
                            } catch (Throwable th) {
                                try {
                                    bufferedReader.close();
                                    throw th;
                                } catch (IOException unused2) {
                                    throw th;
                                }
                            }
                        }
                        bufferedReader.close();
                    } catch (IOException | NullPointerException | SecurityException unused3) {
                    }
                } else {
                    arrayList = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } catch (IOException | NullPointerException | SecurityException unused4) {
            arrayList = null;
        }
        if (arrayList != null) {
            if (this.A03) {
                Log.w("com.facebook.http.historical.NetworkInfoMap", String.format("Loading %d rows from storage", AnonymousClass001.A1Z(arrayList.size())));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null && !str.isEmpty()) {
                    try {
                        String strSubstring = null;
                        long j = -1;
                        long j2 = -1;
                        long j3 = -1;
                        long j4 = -1;
                        for (String str2 : str.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) {
                            if (str2.startsWith("id=")) {
                                strSubstring = str2.substring(3);
                            } else if (str2.startsWith("bw=")) {
                                j = Long.parseLong(str2.substring(3));
                            } else if (str2.startsWith("ttfb=")) {
                                j2 = Long.parseLong(str2.substring(5));
                            } else if (str2.startsWith("ts=")) {
                                j3 = Long.parseLong(str2.substring(3));
                            } else if (str2.startsWith("bwt=")) {
                                j4 = Long.parseLong(str2.substring(4));
                            }
                        }
                        if (strSubstring != null) {
                            C116195dH c116195dH2 = new C116195dH(strSubstring, j, j2, j3, j4);
                            if (this.A03) {
                                Log.w("com.facebook.http.historical.NetworkInfoMap", String.format("Found record for: %s", c116195dH2.A04));
                            }
                            lruCache.put(c116195dH2.A04, c116195dH2);
                        }
                    } catch (IndexOutOfBoundsException | NumberFormatException | PatternSyntaxException unused5) {
                    }
                }
            }
        }
        String str3 = "default";
        if (this.A05) {
            this.A06 = "default";
        }
        String str4 = this.A06;
        if (str4 != null) {
            C116195dH c116195dH3 = (C116195dH) lruCache.get(str4);
            this.A02 = c116195dH3;
            if (c116195dH3 == null) {
                if (this.A05) {
                    Iterator itA12 = AnonymousClass001.A12(lruCache.snapshot());
                    C116195dH c116195dH4 = null;
                    while (itA12.hasNext()) {
                        C116195dH c116195dH5 = (C116195dH) C18P.A0g(itA12);
                        if (c116195dH4 == null || (c116195dH5 != null && c116195dH5.A02 > c116195dH4.A02)) {
                            c116195dH4 = c116195dH5;
                        }
                    }
                    if (c116195dH4 != null) {
                        c116195dH = new C116195dH("default", c116195dH4.A00, c116195dH4.A03, c116195dH4.A02, c116195dH4.A01);
                    }
                    this.A02 = c116195dH;
                    lruCache.put(this.A06, c116195dH);
                } else {
                    str3 = this.A06;
                }
                c116195dH = new C116195dH(str3, -1L, -1L, -1L, -1L);
                this.A02 = c116195dH;
                lruCache.put(this.A06, c116195dH);
            }
            long j5 = this.A02.A02;
            this.A04 = j5 == -1 || SystemClock.elapsedRealtime() - j5 >= 120000;
        }
    }

    public synchronized void A02(long j, long j2, long j3) {
        String str = this.A06;
        if (str != null) {
            C116195dH c116195dH = new C116195dH(str, j, j2, SystemClock.elapsedRealtime(), j3);
            this.A02 = c116195dH;
            this.A07.put(str, c116195dH);
            C116005cv c116005cv = this.A01;
            if (c116005cv != null && (this.A04 || SystemClock.elapsedRealtime() - this.A00 >= 120000)) {
                c116005cv.A00(A00());
                this.A00 = SystemClock.elapsedRealtime();
                if (this.A03) {
                    Log.w("com.facebook.http.historical.NetworkInfoMap", String.format("Writing cached bwe to disk: %s for network: %s", this.A02, this.A06));
                }
                this.A04 = false;
            }
        }
    }

    public synchronized void A03(String str) {
        String strReplace;
        boolean z;
        C116005cv c116005cv;
        if (!this.A05 && (strReplace = str.replace(InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, "-").replace("\n", "-").replace(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "-")) != null) {
            String str2 = this.A06;
            if (!strReplace.equals(str2)) {
                if (str2 != null && (c116005cv = this.A01) != null) {
                    c116005cv.A00(A00());
                    this.A00 = SystemClock.elapsedRealtime();
                }
                this.A06 = strReplace;
                LruCache lruCache = this.A07;
                C116195dH c116195dH = (C116195dH) lruCache.get(strReplace);
                this.A02 = c116195dH;
                if (c116195dH == null) {
                    String str3 = this.A06;
                    C116195dH c116195dH2 = new C116195dH(str3, -1L, -1L, -1L, -1L);
                    this.A02 = c116195dH2;
                    lruCache.put(str3, c116195dH2);
                }
                long j = this.A02.A02;
                if (j != -1) {
                    z = false;
                    if (SystemClock.elapsedRealtime() - j >= 120000) {
                    }
                    this.A04 = z;
                }
                z = true;
                this.A04 = z;
            }
        }
    }

    public synchronized void A04(String str, String str2) {
        if (this.A01 == null) {
            String strA0Z = AbstractC10760Rg.A0Z(str, "/http/historical/");
            C116005cv c116005cv = new C116005cv();
            c116005cv.A00 = strA0Z;
            c116005cv.A01 = str2;
            this.A01 = c116005cv;
            if (this.A03) {
                Log.w("com.facebook.http.historical.NetworkInfoMap", String.format("Initializing NetworkInfoMap with dir: %s filename: %s", str, str2));
            }
            A01();
        }
    }
}
