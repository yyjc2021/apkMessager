package com.facebook.distribgw.client.regionhint;

import com.facebook.prefs.shared.FbSharedPreferences;
import p000X.AbstractC10760Rg;
import p000X.C1XY;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C28051Cd;
import p000X.C48c;
import p000X.InterfaceC17960lN;

/* loaded from: classes2.dex */
public final class DGWRegionHintManager {
    public static final String CACHE_TIME_PREFIX = "dgw_region_hint_cache_time_";
    public static final C1XY Companion = new C1XY();
    public static final String REGION_HINT_PREFIX = "dgw_region_hint_";
    public static final String SERVICE_KEY_CHATD = "chatd";
    public static final String SERVICE_KEY_MSYS = "msys";
    public static final String TAG = "DGWRegionHintManager";
    public static InterfaceC17960lN clock;
    public static FbSharedPreferences fbSharedPreferences;

    static {
        C20050pB.loadLibrary("regionhint-android-jni");
    }

    public static final long getCacheTime(String str) {
        C24750yX.A0G(str, 0);
        FbSharedPreferences fbSharedPreferences2 = fbSharedPreferences;
        if (fbSharedPreferences2 != null) {
            return fbSharedPreferences2.AxM(new C28051Cd(AbstractC10760Rg.A0Z("dgw_region_hint_cache_time_", str)), 0L);
        }
        return 0L;
    }

    public static final String getRegionHint(String str) {
        String strBGH;
        C24750yX.A0G(str, 0);
        FbSharedPreferences fbSharedPreferences2 = fbSharedPreferences;
        return (fbSharedPreferences2 == null || (strBGH = fbSharedPreferences2.BGH(new C28051Cd(AbstractC10760Rg.A0Z(REGION_HINT_PREFIX, str)))) == null) ? "" : strBGH;
    }

    public static final boolean hasCacheExpired(String str, long j) {
        C24750yX.A0G(str, 0);
        InterfaceC17960lN interfaceC17960lN = clock;
        if (interfaceC17960lN != null) {
            long jNow = interfaceC17960lN.now();
            FbSharedPreferences fbSharedPreferences2 = fbSharedPreferences;
            if ((jNow - (fbSharedPreferences2 != null ? fbSharedPreferences2.AxM(new C28051Cd(AbstractC10760Rg.A0Z("dgw_region_hint_cache_time_", str)), 0L) : 0L)) / 3600000 < j) {
                return false;
            }
        }
        return true;
    }

    public static final void register(InterfaceC17960lN interfaceC17960lN, FbSharedPreferences fbSharedPreferences2) {
        C24750yX.A0I(interfaceC17960lN, fbSharedPreferences2);
        clock = interfaceC17960lN;
        fbSharedPreferences = fbSharedPreferences2;
    }

    public static final void setRegionHint(String str, String str2) {
        C48c c48cEdit;
        C48c c48cEdit2;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        FbSharedPreferences fbSharedPreferences2 = fbSharedPreferences;
        if (fbSharedPreferences2 != null && (c48cEdit2 = fbSharedPreferences2.edit()) != null) {
            c48cEdit2.CkF(new C28051Cd(AbstractC10760Rg.A0Z(REGION_HINT_PREFIX, str2)), str);
            c48cEdit2.commit();
        }
        InterfaceC17960lN interfaceC17960lN = clock;
        if (interfaceC17960lN != null) {
            long jNow = interfaceC17960lN.now();
            FbSharedPreferences fbSharedPreferences3 = fbSharedPreferences;
            if (fbSharedPreferences3 == null || (c48cEdit = fbSharedPreferences3.edit()) == null) {
                return;
            }
            c48cEdit.CkB(new C28051Cd(AbstractC10760Rg.A0Z("dgw_region_hint_cache_time_", str2)), jNow);
            c48cEdit.commit();
        }
    }
}
