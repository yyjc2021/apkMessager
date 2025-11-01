package p000X;

import android.content.SharedPreferences;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Tvm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59700Tvm implements Runnable {
    public static final String __redex_internal_original_name = "CacheUtilizationSingletonListener$onKeyEvent$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C58398TDa A01;
    public final /* synthetic */ C118065gu A02;

    public RunnableC59700Tvm(C58398TDa c58398TDa, C118065gu c118065gu, long j) {
        this.A01 = c58398TDa;
        this.A02 = c118065gu;
        this.A00 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02c4 A[ORIG_RETURN, RETURN] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws JSONException, NoSuchAlgorithmException {
        TFM tfm;
        Object obj;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        int iHashCode;
        int i;
        String strA00;
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("__data__/");
        C58398TDa c58398TDa = this.A01;
        String str2 = c58398TDa.A03;
        sbA0k.append(str2);
        sbA0k.append('/');
        String str3 = c58398TDa.A05;
        sbA0k.append(str3);
        sbA0k.append('/');
        String str4 = c58398TDa.A02;
        String strA0e = AnonymousClass001.A0e(str4, sbA0k);
        C118065gu c118065gu = this.A02;
        Map map = c118065gu.A03;
        Object obj2 = map.get(strA0e);
        Object obj3 = obj2;
        if (obj2 != null) {
            tfm = (TFM) obj3;
            obj = obj3;
            if (System.currentTimeMillis() - tfm.A0C > C118065gu.A05) {
                c118065gu.A02.A00(tfm);
                c118065gu.A00.edit().remove(strA0e).apply();
                map.remove(strA0e);
                if (C0RG.A01 == c58398TDa.A01) {
                    return;
                }
                TFM tfm2 = new TFM();
                tfm2.A0E = str2;
                tfm2.A0F = str3;
                tfm2.A0D = str4;
                tfm2.A0C = System.currentTimeMillis();
                obj = tfm2;
            }
        } else {
            SharedPreferences sharedPreferences = c118065gu.A00;
            String string = sharedPreferences.getString(strA0e, null);
            if (string != null && string.length() != 0) {
                try {
                    TFM tfmA00 = AbstractC57681StF.A00(new JSONObject(string));
                    map.put(strA0e, tfmA00);
                    obj3 = tfmA00;
                    tfm = (TFM) obj3;
                    obj = obj3;
                    if (System.currentTimeMillis() - tfm.A0C > C118065gu.A05) {
                    }
                } catch (JSONException unused) {
                    sharedPreferences.edit().remove(strA0e).apply();
                }
            }
            if (C0RG.A01 == c58398TDa.A01) {
            }
        }
        TFM tfm3 = (TFM) obj;
        Integer num = c58398TDa.A01;
        String str5 = c58398TDa.A04;
        int i2 = c58398TDa.A00;
        boolean zA0Q = C24750yX.A0Q(0, num, str5);
        boolean z = tfm3.A0J;
        boolean z2 = tfm3.A0I;
        int i3 = i2 & 2;
        boolean zA1P = AnonymousClass001.A1P(i3, 2);
        if (zA1P && (C0RG.A01 == num || C0RG.A00 == num)) {
            tfm3.A0J = zA0Q;
            tfm3.A0I = zA0Q;
        } else if (C0RG.A0C == num) {
            tfm3.A0J = false;
        } else if (!zA1P && z && C0RG.A00 == num) {
            tfm3.A00++;
            tfm3.A07++;
            tfm3.A0A++;
            tfm3.A0J = false;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            tfm3.A00++;
            tfm3.A01++;
            tfm3.A02 += zA1P ? 1L : 0L;
        } else if (iIntValue == zA0Q) {
            tfm3.A00++;
            tfm3.A03++;
            if ("refresh".equals(str5)) {
                tfm3.A06++;
            }
            if (z2) {
                tfm3.A05++;
            }
        } else if (iIntValue != 2) {
            try {
                tfm3.A04 = Long.parseLong(str5);
            } catch (NumberFormatException e) {
                AbstractC17300kB.A09("KeyDataProcessor", "Failed to parse size of the key", e);
            }
        } else {
            tfm3.A00++;
            tfm3.A07++;
            if ("evicted".equals(str5)) {
                tfm3.A08++;
            } else if ("stale".equals(str5)) {
                tfm3.A09++;
            } else if ("user".equals(str5)) {
                tfm3.A0B++;
            } else {
                tfm3.A0A++;
            }
        }
        map.put(strA0e, obj);
        SharedPreferences.Editor editorEdit = c118065gu.A00.edit();
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("cache_name", tfm3.A0E);
        mapA0w.put(AnonymousClass000.A00(81), tfm3.A0F);
        mapA0w.put("cache_key", tfm3.A0D);
        mapA0w.putAll(tfm3.A00());
        mapA0w.put("additional_metadata", tfm3.A0G);
        mapA0w.put("tracking_start_time_ms", Long.valueOf(tfm3.A0C));
        mapA0w.put("last_known_existence", Boolean.valueOf(tfm3.A0J));
        mapA0w.put("had_known_existence", Boolean.valueOf(tfm3.A0I));
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Iterator itA12 = AnonymousClass001.A12(tfm3.A0H);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            TCZ tcz = (TCZ) entryA13.getValue();
            JSONObject jSONObjectA152 = AnonymousClass001.A15();
            jSONObjectA152.put("get_count", tcz.A00);
            jSONObjectA152.put("insert_count", tcz.A01);
            jSONObjectA152.put("remove_count", tcz.A02);
            jSONObjectA15.put(strA0j, jSONObjectA152);
        }
        mapA0w.put("origin_data", jSONObjectA15);
        editorEdit.putString(strA0e, new JSONObject(mapA0w).toString()).apply();
        int iIntValue2 = num.intValue();
        if (iIntValue2 != zA0Q) {
            if (iIntValue2 == 2) {
                long j = this.A00;
                lightweightQuickPerformanceLogger = c118065gu.A01;
                if (lightweightQuickPerformanceLogger == null) {
                    return;
                }
                String strA002 = C118065gu.A00(c58398TDa, j);
                iHashCode = strA002.hashCode();
                i = 731123731;
                lightweightQuickPerformanceLogger.markerStart(731123731, iHashCode);
                lightweightQuickPerformanceLogger.markerAnnotate(731123731, iHashCode, "cache", str2);
                lightweightQuickPerformanceLogger.markerAnnotate(731123731, iHashCode, "item_hash", strA002);
                int iHashCode2 = str5.hashCode();
                if (iHashCode2 == -1373135192) {
                    strA00 = "evicted";
                } else if (iHashCode2 != 3599307) {
                    if (iHashCode2 == 109757337) {
                        strA00 = "stale";
                    }
                    strA00 = XplatRemoteAsset.UNKNOWN;
                    str = "reason";
                } else {
                    strA00 = "user";
                }
                if (!str5.equals(strA00)) {
                    strA00 = XplatRemoteAsset.UNKNOWN;
                }
                str = "reason";
            } else {
                if (iIntValue2 != 0) {
                    if (iIntValue2 != 3) {
                        throw C18N.A16();
                    }
                    return;
                }
                long j2 = this.A00;
                lightweightQuickPerformanceLogger = c118065gu.A01;
                if (lightweightQuickPerformanceLogger == null) {
                    return;
                }
                strA00 = C118065gu.A00(c58398TDa, j2);
                iHashCode = strA00.hashCode();
                i = 731124468;
                lightweightQuickPerformanceLogger.markerStart(731124468, iHashCode);
                lightweightQuickPerformanceLogger.markerAnnotate(731124468, iHashCode, "cache", str2);
                str = "item_hash";
            }
            lightweightQuickPerformanceLogger.markerAnnotate(i, iHashCode, str, strA00);
        } else {
            long j3 = this.A00;
            lightweightQuickPerformanceLogger = c118065gu.A01;
            if (lightweightQuickPerformanceLogger == null) {
                return;
            }
            String strA003 = C118065gu.A00(c58398TDa, j3);
            iHashCode = strA003.hashCode();
            i = 731125969;
            lightweightQuickPerformanceLogger.markerStart(731125969, iHashCode);
            lightweightQuickPerformanceLogger.markerAnnotate(731125969, iHashCode, "cache", str2);
            lightweightQuickPerformanceLogger.markerAnnotate(731125969, iHashCode, "item_hash", strA003);
            lightweightQuickPerformanceLogger.markerAnnotate(731125969, iHashCode, "refresh", C24750yX.areEqual(str5, "refresh") ? 1 : 0);
        }
        lightweightQuickPerformanceLogger.markerEnd(i, iHashCode, i3 != 2 ? (short) 3 : (short) 2);
    }
}
