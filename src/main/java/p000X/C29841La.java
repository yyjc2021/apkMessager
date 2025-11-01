package p000X;

import com.facebook.analytics.ClientPeriodicEventReporterManager;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.1La */
/* loaded from: classes2.dex */
public final class C29841La implements AnonymousClass471 {
    public C0M4 A00;

    public static void A00(C99114k6 c99114k6, ClientPeriodicEventReporterManager clientPeriodicEventReporterManager, C0M4 c0m4, String str, String str2, String str3, String str4, long j, long j2, boolean z) {
        if (((C28441Es) clientPeriodicEventReporterManager.A02.get()).A01(str4).A01()) {
            long j3 = j;
            long j4 = clientPeriodicEventReporterManager.A02().getLong(str2, -1L);
            if (j4 != -1) {
                clientPeriodicEventReporterManager.A03(j2, str3, z);
                j3 = j4 + j2;
            }
            if (j >= j3) {
                InterfaceC161947hw interfaceC161947hw = (InterfaceC161947hw) c0m4.get();
                clientPeriodicEventReporterManager.A03(j2, str3, z);
                C2R7 c2r7A01 = clientPeriodicEventReporterManager.A01(interfaceC161947hw, str, j);
                if (c2r7A01 == null) {
                    return;
                }
                ImmutableList.Builder builder = c99114k6.A02;
                if (builder == null) {
                    builder = ImmutableList.builder();
                    c99114k6.A02 = builder;
                }
                builder.add((Object) c2r7A01);
                C06F c06fAQD = c99114k6.A01;
                if (c06fAQD == null) {
                    c06fAQD = c99114k6.A03.A02().AQD();
                    c99114k6.A01 = c06fAQD;
                }
                c06fAQD.A09(str2, j);
                j3 = j2 + j;
            }
            c99114k6.A00 = Math.min(c99114k6.A00, j3);
        }
    }

    public static void A01(C99114k6 c99114k6, ClientPeriodicEventReporterManager clientPeriodicEventReporterManager, C0M4 c0m4, String str, String str2, String str3, String str4, long j, boolean z) {
        if (((C28441Es) clientPeriodicEventReporterManager.A02.get()).A01(str4).A01()) {
            InterfaceC76633fh interfaceC76633fh = (InterfaceC76633fh) c0m4.get();
            long jAsE = interfaceC76633fh.AsE();
            long j2 = j;
            long j3 = clientPeriodicEventReporterManager.A02().getLong(str2, -1L);
            if (j3 != -1) {
                clientPeriodicEventReporterManager.A03(jAsE, str3, z);
                j2 = j3 + jAsE;
            }
            if (j >= j2) {
                clientPeriodicEventReporterManager.A03(jAsE, str3, z);
                C2R7 c2r7A01 = clientPeriodicEventReporterManager.A01(interfaceC76633fh, str, j);
                if (c2r7A01 == null) {
                    return;
                }
                ImmutableList.Builder builder = c99114k6.A02;
                if (builder == null) {
                    builder = ImmutableList.builder();
                    c99114k6.A02 = builder;
                }
                builder.add((Object) c2r7A01);
                C06F c06fAQD = c99114k6.A01;
                if (c06fAQD == null) {
                    c06fAQD = c99114k6.A03.A02().AQD();
                    c99114k6.A01 = c06fAQD;
                }
                c06fAQD.A09(str2, j);
                j2 = jAsE + j;
            }
            c99114k6.A00 = Math.min(c99114k6.A00, j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0182 A[Catch: all -> 0x01cd, TryCatch #2 {, blocks: (B:91:0x0027, B:93:0x0054, B:95:0x0058, B:117:0x0172, B:119:0x0178, B:120:0x017c, B:122:0x0182, B:125:0x0196, B:147:0x01cc, B:130:0x01a3, B:98:0x0072, B:99:0x0076, B:101:0x0079, B:104:0x007e, B:109:0x0159, B:111:0x015d, B:112:0x0160, B:115:0x016d, B:135:0x01af, B:137:0x01b3, B:138:0x01b6, B:146:0x01c9, B:96:0x005c, B:105:0x0083, B:107:0x0153), top: B:155:0x0027, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0058 A[Catch: all -> 0x01cd, TryCatch #2 {, blocks: (B:91:0x0027, B:93:0x0054, B:95:0x0058, B:117:0x0172, B:119:0x0178, B:120:0x017c, B:122:0x0182, B:125:0x0196, B:147:0x01cc, B:130:0x01a3, B:98:0x0072, B:99:0x0076, B:101:0x0079, B:104:0x007e, B:109:0x0159, B:111:0x015d, B:112:0x0160, B:115:0x016d, B:135:0x01af, B:137:0x01b3, B:138:0x01b6, B:146:0x01c9, B:96:0x005c, B:105:0x0083, B:107:0x0153), top: B:155:0x0027, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0072 A[Catch: all -> 0x01cd, TryCatch #2 {, blocks: (B:91:0x0027, B:93:0x0054, B:95:0x0058, B:117:0x0172, B:119:0x0178, B:120:0x017c, B:122:0x0182, B:125:0x0196, B:147:0x01cc, B:130:0x01a3, B:98:0x0072, B:99:0x0076, B:101:0x0079, B:104:0x007e, B:109:0x0159, B:111:0x015d, B:112:0x0160, B:115:0x016d, B:135:0x01af, B:137:0x01b3, B:138:0x01b6, B:146:0x01c9, B:96:0x005c, B:105:0x0083, B:107:0x0153), top: B:155:0x0027, inners: #3 }] */
    @Override // p000X.AnonymousClass471
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C3g() {
        long j;
        List<C2R7> listBuild;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C99084k1 c99084k1 = (C99084k1) this.A00.get();
        synchronized (c99084k1) {
            C99094k2 c99094k2 = (C99094k2) c99084k1.A00.get();
            ClientPeriodicEventReporterManager clientPeriodicEventReporterManager = (ClientPeriodicEventReporterManager) c99094k2.A00.get();
            long jNow = ((InterfaceC17960lN) c99094k2.A01.get()).now();
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323938582680472L)) {
                C1cU c1cU = (C1cU) clientPeriodicEventReporterManager.A05.get();
                if (!C1cU.A02(c1cU, C1cU.A00(c1cU).now())) {
                }
                if (listBuild != null) {
                    while (r5.hasNext()) {
                    }
                }
            } else {
                if (clientPeriodicEventReporterManager.A08) {
                    String str = ((FbUserSessionImpl) fbUserSessionA06).A00;
                    synchronized (clientPeriodicEventReporterManager) {
                        try {
                            j = clientPeriodicEventReporterManager.A00;
                        } finally {
                        }
                    }
                    if (j <= jNow) {
                        C99114k6 c99114k6 = new C99114k6(clientPeriodicEventReporterManager);
                        try {
                            C99124k7 c99124k7 = (C99124k7) clientPeriodicEventReporterManager.A04.get();
                            A00(c99114k6, clientPeriodicEventReporterManager, c99124k7.A05, str, "ImageFetchEfficiencyReporter-android_image_fetch_efficiency", "ImageFetchEfficiencyReporter", "android_image_fetch_efficiency", jNow, 86400000L, true);
                            A00(c99114k6, clientPeriodicEventReporterManager, c99124k7.A0A, str, "VideoCachePeriodicReporter-video_cache_counters", "VideoCachePeriodicReporter", "video_cache_counters", jNow, 18000000L, false);
                            A00(c99114k6, clientPeriodicEventReporterManager, c99124k7.A0B, str, "VideoPerformancePeriodicReporter-video_daily_data_usage", "VideoPerformancePeriodicReporter", "video_daily_data_usage", jNow, 86400000L, false);
                            A00(c99114k6, clientPeriodicEventReporterManager, c99124k7.A00, str, "AppInstallationPeriodicReporter-app_installations", "AppInstallationPeriodicReporter", "app_installations", jNow, 86400000L, true);
                            A00(c99114k6, clientPeriodicEventReporterManager, c99124k7.A07, str, "PeriodicFeatureStatusReporter-features_status", "PeriodicFeatureStatusReporter", "features_status", jNow, 43200000L, true);
                            A00(c99114k6, clientPeriodicEventReporterManager, c99124k7.A08, str, "PistolFirePeriodicReporter-fbandroid_pistol_fire_crash", "PistolFirePeriodicReporter", "fbandroid_pistol_fire_crash", jNow, 86400000L, false);
                            A01(c99114k6, clientPeriodicEventReporterManager, c99124k7.A09, str, "ProcessStatusPeriodicReporter-process_status", "ProcessStatusPeriodicReporter", "process_status", jNow, false);
                            A00(c99114k6, clientPeriodicEventReporterManager, c99124k7.A02, str, "DBSizePeriodicReporter-db_size_info", "DBSizePeriodicReporter", "db_size_info", jNow, 86400000L, false);
                            A01(c99114k6, clientPeriodicEventReporterManager, c99124k7.A03, str, "DeviceInfoPeriodicReporter-device_info", "DeviceInfoPeriodicReporter", AnonymousClass000.A00(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), jNow, true);
                            A01(c99114k6, clientPeriodicEventReporterManager, c99124k7.A04, str, "DeviceStatusPeriodicReporter-device_status", "DeviceStatusPeriodicReporter", "device_status", jNow, true);
                            A00(c99114k6, clientPeriodicEventReporterManager, c99124k7.A01, str, "ContactsUploadPeriodicReporter-contacts_upload_state", "ContactsUploadPeriodicReporter", "contacts_upload_state", jNow, 86400000L, true);
                            A00(c99114k6, clientPeriodicEventReporterManager, c99124k7.A06, str, "LocationStatePeriodicEventReporter-location_state_event", "LocationStatePeriodicEventReporter", "location_state_event", jNow, 28800000L, false);
                            ImmutableList.Builder builder = c99114k6.A02;
                            listBuild = builder != null ? builder.build() : null;
                            C06F c06f = c99114k6.A01;
                            if (c06f != null) {
                                c06f.A0D();
                            }
                            long j2 = c99114k6.A00;
                            if (j2 >= Long.MAX_VALUE) {
                                j2 = -1;
                            }
                            ClientPeriodicEventReporterManager.A00(clientPeriodicEventReporterManager, j2);
                        } catch (Throwable th) {
                            C06F c06f2 = c99114k6.A01;
                            if (c06f2 != null) {
                                c06f2.A0D();
                            }
                            long j3 = c99114k6.A00;
                            if (j3 >= Long.MAX_VALUE) {
                                j3 = -1;
                            }
                            ClientPeriodicEventReporterManager.A00(clientPeriodicEventReporterManager, j3);
                            throw th;
                        }
                    }
                } else {
                    listBuild = Collections.EMPTY_LIST;
                }
                if (listBuild != null && !listBuild.isEmpty()) {
                    for (C2R7 c2r7 : listBuild) {
                        C35291fi c35291fi = (C35291fi) c99084k1.A01.get();
                        if (C110595Gn.A00 == null) {
                            synchronized (C110595Gn.class) {
                                try {
                                    if (C110595Gn.A00 == null) {
                                        C110595Gn.A00 = new C110595Gn(c35291fi);
                                    }
                                } finally {
                                }
                            }
                        }
                        C110595Gn.A00.A00.Bfk(c2r7);
                    }
                }
            }
        }
    }

    @Override // p000X.AnonymousClass471
    public void C3j(int i) {
    }
}
