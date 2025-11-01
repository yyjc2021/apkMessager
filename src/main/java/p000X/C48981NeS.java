package p000X;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import com.facebook.acra.util.ProcFileReader;
import com.facebook.analytics.util.AnalyticsMemoryUtil;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.common.earlystartupperf.Odex;
import java.util.List;

/* renamed from: X.NeS */
/* loaded from: classes9.dex */
public final class C48981NeS implements InterfaceC76633fh {
    public final String A02;
    public final C0M4 A01 = AbstractC93744aC.A0F();
    public final C99274kP A00 = (C99274kP) C272118f.A01(49592);

    public C48981NeS() {
        C272118f.A01(66298);
        C17890lF c17890lFA00 = C17890lF.A00();
        C24750yX.A0C(c17890lFA00);
        this.A02 = c17890lFA00.A04();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0341  */
    @Override // p000X.InterfaceC161947hw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2R7 AVk(String str, long j) throws InterruptedException {
        String string;
        boolean z;
        C1BN.A0G(AbstractC272018e.A05(65552));
        C2R7 c2r7A0H = ECF.A0H(C18M.A00(2022));
        C99274kP c99274kP = this.A00;
        c2r7A0H.A0D("max_mem", Runtime.getRuntime().maxMemory());
        c2r7A0H.A0D("used_mem", Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory());
        c2r7A0H.A0D("free_mem", Runtime.getRuntime().freeMemory());
        c2r7A0H.A0D(AbstractC93724aA.A00(480), Runtime.getRuntime().totalMemory());
        C0M4 c0m4 = c99274kP.A08;
        C27851Bg c27851Bg = (C27851Bg) c0m4.get();
        int iMax = c27851Bg.A02;
        if (iMax == 0) {
            iMax = Math.max(Runtime.getRuntime().availableProcessors(), 1);
            c27851Bg.A02 = iMax;
        }
        c2r7A0H.A0C("core_count", iMax);
        c2r7A0H.A0C(AbstractC93724aA.A00(1541), ((C27851Bg) c0m4.get()).A08());
        C19440o4 c19440o4 = C19510oB.A04 == null ? null : C19510oB.A04.A02;
        c2r7A0H.A0D("total_fgtm_ms", c19440o4 == null ? 0L : c19440o4.A01());
        c2r7A0H.A0D("current_fgtm_ms", c19440o4 != null ? c19440o4.A00() : 0L);
        C0M4 c0m42 = c99274kP.A01;
        c2r7A0H.A0D("total_uptime_ms", ((C1GO) c0m42.get()).A09());
        c2r7A0H.A0D("peak_rss", AnalyticsMemoryUtil.getPeakRss() * OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
        if (C19510oB.A04 == null) {
            string = "";
        } else {
            StringBuilder sb = C19510oB.A04.A08;
            synchronized (sb) {
                string = sb.toString();
            }
        }
        c2r7A0H.A0E("granular_exposures", string);
        c2r7A0H.A0E("nav_module", C19510oB.A04 == null ? "" : C19510oB.A04.A04);
        Context context = c99274kP.A00;
        int memoryClass = ((ActivityManager) context.getSystemService("activity")).getMemoryClass();
        C5GT c5gtA00 = ((C86093zc) c99274kP.A04.get()).A00();
        AbstractC44810L6p.A1I(AbstractC93744aC.A0b(65552));
        ActivityManager.MemoryInfo memoryInfo = c5gtA00.A01;
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w.A0o("device_total_mem", c5gtA00.A00);
        c2l6A0w.A0o("mem_available", memoryInfo.availMem);
        c2l6A0w.A0o("mem_threshold", memoryInfo.threshold);
        c2l6A0w.A0s("mem_is_low", memoryInfo.lowMemory);
        c2l6A0w.A0n("mem_pct_total", (int) ((memoryInfo.threshold * 100) / memoryInfo.availMem));
        c2l6A0w.A0n("mem_class", memoryClass);
        c2l6A0w.A0n("gc_total_count", Debug.getGlobalGcInvocationCount());
        c2l6A0w.A0n("gc_freed_size", Debug.getGlobalFreedSize());
        c2l6A0w.A0n("gc_freed_count", Debug.getGlobalFreedCount());
        c2l6A0w.A0n(AnonymousClass000.A00(32), Thread.activeCount());
        long[] jArr = new long[1];
        AbstractC17930lJ.A02(AnonymousClass000.A00(90), jArr, C03P.A00);
        c2l6A0w.A0o("native_thread_count", jArr[0]);
        c2l6A0w.A0o("native_heap_size", Debug.getNativeHeapSize());
        c2l6A0w.A0o("native_heap_allocated", Debug.getNativeHeapAllocatedSize());
        c2l6A0w.A0o("native_heap_free", Debug.getNativeHeapFreeSize());
        C99274kP.A00(c99274kP, c2l6A0w, "jsi_", "*");
        C99274kP.A00(c99274kP, c2l6A0w, "jsi_rn_", "RN");
        C99274kP.A00(c99274kP, c2l6A0w, "jsi_cs_", "CS");
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            int iMyUid = Process.myUid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.uid == iMyUid) {
                    String str2 = runningAppProcessInfo.processName;
                    int iLastIndexOf = str2.lastIndexOf(":");
                    String strSubstring = iLastIndexOf == -1 ? "" : str2.substring(iLastIndexOf);
                    Debug.MemoryInfo[] processMemoryInfo = activityManager.getProcessMemoryInfo(new int[]{runningAppProcessInfo.pid});
                    if (processMemoryInfo != null && processMemoryInfo.length != 0) {
                        boolean zA1X = C18N.A1X(C1CO.A08(), 36313175393704788L);
                        Debug.MemoryInfo memoryInfo2 = processMemoryInfo[0];
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("total_pd", strSubstring), memoryInfo2.getTotalPrivateDirty() * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("total_pss", strSubstring), memoryInfo2.getTotalPss() * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("total_sd", strSubstring), memoryInfo2.getTotalSharedDirty() * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("total_pc", strSubstring), memoryInfo2.getTotalPrivateClean() * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("total_sc", strSubstring), memoryInfo2.getTotalSharedClean() * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("total_swappable", strSubstring), memoryInfo2.getTotalSwappablePss() * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("dalvik_pd", strSubstring), memoryInfo2.dalvikPrivateDirty * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("dalvik_pss", strSubstring), memoryInfo2.dalvikPss * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("dalvik_sd", strSubstring), memoryInfo2.dalvikSharedDirty * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("native_pd", strSubstring), memoryInfo2.nativePrivateDirty * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("native_pss", strSubstring), memoryInfo2.nativePss * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("native_sd", strSubstring), memoryInfo2.nativeSharedDirty * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("other_pd", strSubstring), memoryInfo2.otherPrivateDirty * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("other_pss", strSubstring), memoryInfo2.otherPss * 1024);
                        c2l6A0w.A0n(AbstractC10760Rg.A0Z("other_sd", strSubstring), memoryInfo2.otherSharedDirty * 1024);
                        if (zA1X) {
                            c2l6A0w.A0n(AbstractC10760Rg.A0Z("dalvik_odex_exec", strSubstring), Odex.getOdexSize(true));
                            c2l6A0w.A0n(AbstractC10760Rg.A0Z("dalvik_odex", strSubstring), Odex.getOdexSize(false));
                        }
                    }
                }
            }
        }
        c2l6A0w.A0s(AbstractC93724aA.A00(1233), ((C1GO) c0m42.get()).A0I());
        c2l6A0w.A0s("is_really_backgrounded", C14310dO.A04.A01());
        C1GO c1go = (C1GO) c0m42.get();
        if (c1go.A0b <= 0) {
            z = c1go.A0j > 0;
        }
        c2l6A0w.A0s("ever_foregrounded", z);
        c2r7A0H.A09(c2l6A0w, "memory_info");
        ((AbstractC63452u2) c99274kP.A07.get()).A05(c2r7A0H);
        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF);
        c2l6A0w2.A0n("open_fd_count", ProcFileReader.getProcFileReader().getOpenFDCount());
        ProcFileReader.OpenFDLimits openFDLimits = ProcFileReader.getProcFileReader().getOpenFDLimits();
        if (openFDLimits != null) {
            c2l6A0w2.A0n("open_fd_soft_limit", openFDLimits.softLimit);
            c2l6A0w2.A0n("open_fd_hard_limit", openFDLimits.hardLimit);
        }
        c2r7A0H.A09(c2l6A0w2, "fd_info");
        c2r7A0H.A01 = j;
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "process");
        c2r7A0H.A05 = this.A02;
        return c2r7A0H;
    }

    @Override // p000X.InterfaceC76633fh
    public long AsE() {
        return C18N.A0Q(this.A01).AxM(AbstractC56222fA.A0I, 3600000L);
    }
}
