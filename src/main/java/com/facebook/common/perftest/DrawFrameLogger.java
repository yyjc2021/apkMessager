package com.facebook.common.perftest;

import com.google.common.base.Preconditions;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC28351Dx;
import p000X.AbstractC56277RzT;
import p000X.AnonymousClass001;
import p000X.C272118f;
import p000X.C39077Ifo;
import p000X.UAL;

/* loaded from: classes8.dex */
public class DrawFrameLogger {
    public static long A05 = -1;
    public static int A06;
    public static boolean A07;
    public long A00;
    public UAL A01;
    public AbstractC56277RzT A02;
    public boolean A03;
    public final PerfTestConfig A04;
    public static final long[] A0A = new long[6000];
    public static final long[] A09 = new long[6000];
    public static final long[] A08 = new long[6000];

    public DrawFrameLogger() {
        PerfTestConfig perfTestConfig = (PerfTestConfig) C272118f.A01(16474);
        UAL ual = (UAL) C272118f.A01(114689);
        this.A00 = -1L;
        this.A03 = false;
        Preconditions.checkArgument(AbstractC28351Dx.A01);
        this.A04 = perfTestConfig;
        this.A01 = ual;
        this.A02 = new C39077Ifo(this, 0);
        clearFrameRateLog();
    }

    public static void clearFrameRateLog() {
        A06 = 0;
        int i = 0;
        do {
            A0A[i] = 0;
            A09[i] = 0;
            A08[i] = 0;
            i++;
        } while (i < 6000);
        A07 = false;
        A05 = -1L;
    }

    public static JSONObject getFrameRateLogJSON() throws JSONException {
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        jSONObjectA15.put("markerLag", A05);
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        int i = 0;
        do {
            long j = A0A[i];
            if (j == 0) {
                break;
            }
            jSONArray.put(i, j);
            jSONArray2.put(i, A09[i]);
            jSONArray3.put(i, A08[i]);
            i++;
        } while (i < 6000);
        jSONObjectA15.put("frameTimestampBuffer", jSONArray);
        jSONObjectA15.put("frameSystemTimeBuffer", jSONArray2);
        jSONObjectA15.put("frameElapsedMsBuffer", jSONArray3);
        return jSONObjectA15;
    }
}
