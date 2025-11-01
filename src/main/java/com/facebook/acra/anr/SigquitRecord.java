package com.facebook.acra.anr;

import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AnonymousClass001;
import p000X.C18960nH;

/* loaded from: classes.dex */
public class SigquitRecord {
    public static final long ERROR_READING_TIME_INFO = -1;
    public static final String TAG = "SigquitRecord";
    public static final ArrayList sRecords = AnonymousClass001.A0t();
    public final long callbackUptimeMs;
    public final long sigquitUptimeMs;

    public static long convertRawBytesToLong(byte[] bArr) {
        long j = 0;
        int i = 0;
        int i2 = 0;
        do {
            j += (bArr[i] & 255) << i2;
            i2 += 8;
            i++;
        } while (i < 8);
        return j;
    }

    public static synchronized String getRecordsJson(Long l) {
        String string;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = sRecords.iterator();
            while (it.hasNext()) {
                SigquitRecord sigquitRecord = (SigquitRecord) it.next();
                if (l != null && sigquitRecord.callbackUptimeMs > l.longValue()) {
                    break;
                }
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                jSONObjectA15.put("callback_uptime_ms", sigquitRecord.callbackUptimeMs);
                jSONObjectA15.put("sigquit_uptime_ms", sigquitRecord.sigquitUptimeMs);
                jSONArray.put(jSONObjectA15);
            }
            string = jSONArray.toString();
            if (string == null) {
                string = "";
            }
        } catch (JSONException unused) {
            string = "\"json error\"";
        }
        return string;
    }

    public static long readSigquitUptimeMs(String str) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                byte[] bArr = new byte[8];
                if (fileInputStream.read(bArr) != 8) {
                    C18960nH.A0O(TAG, "Corrupted file %s", str);
                    fileInputStream.close();
                    return -1L;
                }
                long jConvertRawBytesToLong = convertRawBytesToLong(bArr) / 1000000;
                fileInputStream.close();
                return jConvertRawBytesToLong;
            } finally {
            }
        } catch (IOException e) {
            C18960nH.A0O(TAG, "Could not read from file %s", str, e);
            return -1L;
        }
    }

    public static void updateRecords(long j, String str) {
        if (str != null) {
            synchronized (SigquitRecord.class) {
                ArrayList arrayList = sRecords;
                if (arrayList.size() <= 0 || ((SigquitRecord) arrayList.get(arrayList.size() - 1)).callbackUptimeMs != j) {
                    arrayList.add(new SigquitRecord(j, readSigquitUptimeMs(str)));
                }
            }
        }
    }

    public SigquitRecord(long j, long j2) {
        this.callbackUptimeMs = j;
        this.sigquitUptimeMs = j2;
    }
}
