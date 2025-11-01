package p000X;

import android.app.ActivityManager;
import com.facebook.common.dextricks.stats.ClassLoadingStats;

/* renamed from: X.2i5 */
/* loaded from: classes2.dex */
public final class C57632i5 implements InterfaceC76333f4 {
    @Override // p000X.InterfaceC76333f4
    public String ANL() {
        return "perf_stats";
    }

    @Override // p000X.InterfaceC76333f4
    public long BkF() {
        return 4294968080L;
    }

    @Override // p000X.InterfaceC76333f4
    public void CLx(InterfaceC09780Mr interfaceC09780Mr) {
        ActivityManager.MemoryInfo memoryInfo;
        long j;
        InterfaceC14350dS interfaceC14350dSB5C = interfaceC09780Mr.B5C();
        if (interfaceC14350dSB5C != null) {
            AbstractC14360dT abstractC14360dT = (AbstractC14360dT) interfaceC14350dSB5C;
            if (abstractC14360dT.A0H) {
                C0EF c0efB04 = interfaceC09780Mr.B04();
                C0EF.A00(c0efB04);
                c0efB04.A01.add("cpu_stats");
                interfaceC09780Mr.B04().A02("start_pri", abstractC14360dT.A00);
                interfaceC09780Mr.B04().A02("stop_pri", abstractC14360dT.A01);
                interfaceC09780Mr.B04().A03("ps_cpu_ms", abstractC14360dT.A07);
                long j2 = abstractC14360dT.A0A;
                if (j2 != -1) {
                    interfaceC09780Mr.B04().A03("th_cpu_ms", j2);
                }
                interfaceC09780Mr.B04().A07("low_power_state", abstractC14360dT.A0G);
            }
        }
        InterfaceC14350dS interfaceC14350dSB5C2 = interfaceC09780Mr.B5C();
        if (interfaceC14350dSB5C2 != null) {
            AbstractC14360dT abstractC14360dT2 = (AbstractC14360dT) interfaceC14350dSB5C2;
            if (abstractC14360dT2.A0H) {
                C0EF c0efB042 = interfaceC09780Mr.B04();
                C0EF.A00(c0efB042);
                c0efB042.A01.add("io_stats");
                interfaceC09780Mr.B04().A03("ps_flt", abstractC14360dT2.A08);
                interfaceC09780Mr.B04().A03("proc_delayacct_blkio_ticks", abstractC14360dT2.A06);
                C0EF c0efB043 = interfaceC09780Mr.B04();
                C16830j8 c16830j8 = abstractC14360dT2.A0F;
                c0efB043.A02("loaded_libs", c16830j8 != null ? c16830j8.A00 : -1);
                long j3 = abstractC14360dT2.A0B;
                if (j3 != -1) {
                    interfaceC09780Mr.B04().A03("th_flt", j3);
                }
                C0EF c0efB044 = interfaceC09780Mr.B04();
                C14370dU c14370dU = (C14370dU) interfaceC14350dSB5C2;
                ClassLoadingStats.SnapshotStats snapshotStats = c14370dU.A0A;
                if (snapshotStats != null) {
                    c0efB044.A02("class_load_attempts", snapshotStats.A00);
                    C0EF c0efB045 = interfaceC09780Mr.B04();
                    ClassLoadingStats.SnapshotStats snapshotStats2 = c14370dU.A0A;
                    if (snapshotStats2 != null) {
                        c0efB045.A02("dex_queries", snapshotStats2.A02);
                        C0EF c0efB046 = interfaceC09780Mr.B04();
                        ClassLoadingStats.SnapshotStats snapshotStats3 = c14370dU.A0A;
                        if (snapshotStats3 != null) {
                            c0efB046.A02("class_loads_failed", snapshotStats3.A01);
                            C0EF c0efB047 = interfaceC09780Mr.B04();
                            ClassLoadingStats.SnapshotStats snapshotStats4 = c14370dU.A0A;
                            if (snapshotStats4 != null) {
                                c0efB047.A02("locator_assists", snapshotStats4.A04);
                                C0EF c0efB048 = interfaceC09780Mr.B04();
                                ClassLoadingStats.SnapshotStats snapshotStats5 = c14370dU.A0A;
                                if (snapshotStats5 != null) {
                                    c0efB048.A02("wrong_dfa_guesses", snapshotStats5.A03);
                                    long j4 = abstractC14360dT2.A03;
                                    if (j4 != -1) {
                                        interfaceC09780Mr.B04().A03("allocstall", j4);
                                    }
                                    long j5 = abstractC14360dT2.A04;
                                    if (j5 != -1) {
                                        interfaceC09780Mr.B04().A03("pages_in", j5);
                                    }
                                    long j6 = abstractC14360dT2.A05;
                                    if (j6 != -1) {
                                        interfaceC09780Mr.B04().A03("pages_out", j6);
                                    }
                                    interfaceC09780Mr.B04().A03("ps_min_flt", abstractC14360dT2.A09);
                                    C0EF c0efB049 = interfaceC09780Mr.B04();
                                    if (abstractC14360dT2.A0E != null) {
                                        C06o c06o = AbstractC065306n.A00;
                                        c06o.A00.block();
                                        j = c06o.A03.get();
                                    } else {
                                        j = -1;
                                    }
                                    c0efB049.A03("avail_disk_spc_kb", j);
                                    C14330dQ c14330dQ = abstractC14360dT2.A0D;
                                    if (c14330dQ != null) {
                                        long j7 = c14330dQ.A01;
                                        if (j7 != -1) {
                                            interfaceC09780Mr.B04().A03("io_readbytes", j7);
                                            C0EF c0efB0410 = interfaceC09780Mr.B04();
                                            C14330dQ c14330dQ2 = abstractC14360dT2.A0D;
                                            c0efB0410.A03("io_readchars", c14330dQ2 != null ? c14330dQ2.A02 : -1L);
                                            C0EF c0efB0411 = interfaceC09780Mr.B04();
                                            C14330dQ c14330dQ3 = abstractC14360dT2.A0D;
                                            c0efB0411.A03("io_readsyscalls", c14330dQ3 != null ? c14330dQ3.A03 : -1L);
                                            C0EF c0efB0412 = interfaceC09780Mr.B04();
                                            C14330dQ c14330dQ4 = abstractC14360dT2.A0D;
                                            c0efB0412.A03("io_writebytes", c14330dQ4 != null ? c14330dQ4.A04 : -1L);
                                            C0EF c0efB0413 = interfaceC09780Mr.B04();
                                            C14330dQ c14330dQ5 = abstractC14360dT2.A0D;
                                            c0efB0413.A03("io_writechars", c14330dQ5 != null ? c14330dQ5.A05 : -1L);
                                            C0EF c0efB0414 = interfaceC09780Mr.B04();
                                            C14330dQ c14330dQ6 = abstractC14360dT2.A0D;
                                            c0efB0414.A03("io_writesyscalls", c14330dQ6 != null ? c14330dQ6.A06 : -1L);
                                            C0EF c0efB0415 = interfaceC09780Mr.B04();
                                            C14330dQ c14330dQ7 = abstractC14360dT2.A0D;
                                            c0efB0415.A03("io_cancelledwb", c14330dQ7 != null ? c14330dQ7.A00 : -1L);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
        }
        InterfaceC14350dS interfaceC14350dSB5C3 = interfaceC09780Mr.B5C();
        if (interfaceC14350dSB5C3 != null) {
            AbstractC14360dT abstractC14360dT3 = (AbstractC14360dT) interfaceC14350dSB5C3;
            if (abstractC14360dT3.A0H && (memoryInfo = abstractC14360dT3.A0C) != null) {
                C0EF c0efB0416 = interfaceC09780Mr.B04();
                C0EF.A00(c0efB0416);
                c0efB0416.A01.add("memory_stats");
                interfaceC09780Mr.B04().A03(AbstractC93724aA.A00(303), memoryInfo.availMem);
                interfaceC09780Mr.B04().A03("low_mem", memoryInfo.threshold);
                interfaceC09780Mr.B04().A03(AbstractC93724aA.A00(480), memoryInfo.totalMem);
                C14370dU c14370dU2 = (C14370dU) interfaceC14350dSB5C3;
                interfaceC09780Mr.B04().A03("native_heap_at_start", c14370dU2.A01);
                interfaceC09780Mr.B04().A03("java_heap_at_start", c14370dU2.A00);
            }
        }
        InterfaceC14350dS interfaceC14350dSB5C4 = interfaceC09780Mr.B5C();
        if (interfaceC14350dSB5C4 == null || !((AbstractC14360dT) interfaceC14350dSB5C4).A0H) {
            return;
        }
        C14370dU c14370dU3 = (C14370dU) interfaceC14350dSB5C4;
        long j8 = c14370dU3.A04;
        long j9 = c14370dU3.A07;
        long j10 = c14370dU3.A06;
        long j11 = c14370dU3.A09;
        long j12 = c14370dU3.A05;
        long j13 = c14370dU3.A08;
        long j14 = c14370dU3.A02;
        long j15 = c14370dU3.A03;
        if (j8 == -1 && j10 == -1 && j12 == -1 && j14 == -1 && j15 == -1) {
            return;
        }
        C0EF c0efB0417 = interfaceC09780Mr.B04();
        C0EF.A00(c0efB0417);
        c0efB0417.A01.add("perf_event_info");
        if (j8 != -1) {
            interfaceC09780Mr.B04().A03("user_instruction_count", j8);
        }
        if (j9 != -1) {
            interfaceC09780Mr.B04().A03("user_kernel_instruction_count", j9);
        }
        if (j10 != -1) {
            interfaceC09780Mr.B04().A03("user_instruction_count_ps", j10);
        }
        if (j11 != -1) {
            interfaceC09780Mr.B04().A03("user_kernel_instruction_count_ps", j11);
        }
        if (j12 != -1) {
            interfaceC09780Mr.B04().A03("user_instruction_count_main_th", j12);
        }
        if (j13 != -1) {
            interfaceC09780Mr.B04().A03("user_kernel_instruction_count_main_th", j13);
        }
        if (j14 != -1) {
            interfaceC09780Mr.B04().A03("perf_cpu_clock", j14);
        }
        if (j15 != -1) {
            interfaceC09780Mr.B04().A03("perf_task_clock", j15);
        }
    }
}
