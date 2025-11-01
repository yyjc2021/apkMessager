package p000X;

import com.facebook.mobileconfig.common.MobileConfigContextTracker;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.19U, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C19U implements C4DD {
    public static C19U A03;
    public static final ImmutableMap A04 = RegularImmutableMap.A00(null, new Object[]{"mobileconfig_freshinstall_track_version", 0, "mc_freshinstall_time", 0, "mc_1st_part_fetch_comp", 3, "mc_1st_full_fetch_comp", 3, "mobileconfig_first_user_session_id", 1, "mc_1st_clear_cache", 4, "mc_1st_set_latest_cache", 5, "mc_xapp_1st_dir_cleanup", 6, "mc_last_part_fetch_comp", 0, "mc_last_full_fetch_comp", 0}, 10);
    public MobileConfigContextTracker A00;
    public final AtomicBoolean A02 = new AtomicBoolean(false);
    public final Object A01 = new Object();

    public C19U(MobileConfigContextTracker mobileConfigContextTracker) {
        this.A00 = mobileConfigContextTracker;
    }

    private int A00(int i, String str, String str2) {
        ImmutableMap immutableMap = A04;
        if (!immutableMap.containsKey(str2)) {
            return -1;
        }
        int iA01 = AnonymousClass001.A01(immutableMap.get(str2));
        MobileConfigContextTracker mobileConfigContextTracker = this.A00;
        if (mobileConfigContextTracker.getIntForKey("mobileconfig_freshinstall_track_version") < iA01) {
            return -1;
        }
        StringBuilder sbA0n = AnonymousClass001.A0n("time_ms");
        sbA0n.append("_");
        sbA0n.append(i);
        if (!str.isEmpty()) {
            sbA0n.append("_");
            sbA0n.append(str);
        }
        return mobileConfigContextTracker.checkExitForSubkeyInNamespace(str2, sbA0n.toString()) ? 1 : 0;
    }

    public static synchronized C19U A01(MobileConfigContextTracker mobileConfigContextTracker) {
        C19U c19u;
        c19u = A03;
        if (c19u == null) {
            c19u = new C19U(mobileConfigContextTracker);
            A03 = c19u;
        }
        return c19u;
    }

    private String A02(String str, String str2, int i) {
        ImmutableMap immutableMap = A04;
        if (!immutableMap.containsKey(str2)) {
            return "";
        }
        int iA01 = AnonymousClass001.A01(immutableMap.get(str2));
        MobileConfigContextTracker mobileConfigContextTracker = this.A00;
        if (mobileConfigContextTracker.getIntForKey("mobileconfig_freshinstall_track_version") < iA01) {
            return "";
        }
        StringBuilder sbA0n = AnonymousClass001.A0n("time_ms");
        sbA0n.append("_");
        sbA0n.append(i);
        if (!str.isEmpty()) {
            sbA0n.append("_");
            sbA0n.append(str);
        }
        return mobileConfigContextTracker.getStringForSubkeyInNamespace(str2, sbA0n.toString());
    }

    public void A03(String str, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str.isEmpty()) {
            str = "sessionless";
        }
        synchronized (this.A01) {
            MobileConfigContextTracker mobileConfigContextTracker = this.A00;
            mobileConfigContextTracker.setSessionStartTime(str, i, jCurrentTimeMillis);
            if (i == 1) {
                mobileConfigContextTracker.setSessionStartTime(str, 3, 0L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b4  */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v26, types: [int] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v40 */
    @Override // p000X.C4DD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map getContextData(int i, String str, long j) {
        ?? Equals;
        String sessionStartTimesStrInternal;
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("fullSyncComp", String.valueOf(A00(i, str, "mc_1st_full_fetch_comp")));
        mapA0w.put("partSyncComp", String.valueOf(A00(i, str, "mc_1st_part_fetch_comp")));
        int iA00 = A00(i, str, "mc_1st_full_fetch_comp");
        mapA0w.put("1stFullSyncCompTime", iA00 == -1 ? "-1" : iA00 == 0 ? ConstantsKt.CAMERA_ID_FRONT : A02(str, "mc_1st_full_fetch_comp", i));
        int iA002 = A00(i, str, "mc_1st_part_fetch_comp");
        mapA0w.put("1stPartSyncCompTime", iA002 == -1 ? "-1" : iA002 == 0 ? ConstantsKt.CAMERA_ID_FRONT : A02(str, "mc_1st_part_fetch_comp", i));
        int iA003 = A00(i, str, "mc_1st_set_latest_cache");
        mapA0w.put("1stSetCacheTime", iA003 == -1 ? "-1" : iA003 == 0 ? ConstantsKt.CAMERA_ID_FRONT : A02(str, "mc_1st_set_latest_cache", i));
        MobileConfigContextTracker mobileConfigContextTracker = this.A00;
        mapA0w.put("freshInstallTime", String.valueOf(mobileConfigContextTracker.getLongForKey("mc_freshinstall_time")));
        boolean zIsEmpty = str.isEmpty();
        if (zIsEmpty) {
            Equals = 1;
        } else {
            ImmutableMap immutableMap = A04;
            if (immutableMap.containsKey("mobileconfig_first_user_session_id")) {
                String stringForKey = mobileConfigContextTracker.getIntForKey("mobileconfig_freshinstall_track_version") >= AnonymousClass001.A01(immutableMap.get("mobileconfig_first_user_session_id")) ? mobileConfigContextTracker.getStringForKey("mobileconfig_first_user_session_id") : "";
                Equals = stringForKey.isEmpty() ? -1 : stringForKey.equals(str);
            }
        }
        mapA0w.put("is1stUser", String.valueOf((int) Equals));
        int iA004 = A00(i, str, "mc_1st_clear_cache");
        mapA0w.put("1stClearCacheTime", iA004 == -1 ? "-1" : iA004 == 0 ? ConstantsKt.CAMERA_ID_FRONT : A02(str, "mc_1st_clear_cache", i));
        if (zIsEmpty) {
            str = "sessionless";
        }
        synchronized (this.A01) {
            sessionStartTimesStrInternal = mobileConfigContextTracker.getSessionStartTimesStrInternal(str);
        }
        mapA0w.put("sessionStartTimes", String.valueOf(sessionStartTimesStrInternal));
        return mapA0w;
    }
}
