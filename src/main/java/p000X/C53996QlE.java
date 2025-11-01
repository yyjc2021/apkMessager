package p000X;

import java.util.Arrays;
import java.util.Map;
import java.util.Random;

/* renamed from: X.QlE */
/* loaded from: classes10.dex */
public final class C53996QlE {
    public static JRU A07;
    public static final C53996QlE A08;
    public static final C53996QlE A09;
    public static final C53996QlE A0A;
    public static final C53996QlE A0B;
    public static final C53996QlE A0C;
    public static final C53996QlE A0D;
    public static final C53996QlE A0E;
    public static final C53996QlE A0F;
    public static final C53996QlE A0G;
    public static final C53996QlE A0H;
    public static final C53996QlE A0I;
    public static final C53996QlE A0J;
    public static final C53996QlE A0K;
    public static final C53996QlE A0L;
    public static final C53996QlE A0M;
    public static final C53996QlE A0N;
    public static final C53996QlE A0O;
    public static final C53996QlE A0P;
    public static final C53996QlE A0Q;
    public static final C53996QlE A0R;
    public static final C53996QlE A0S;
    public static final C53996QlE A0T;
    public static final C53996QlE A0U;
    public static final C53996QlE A0V;
    public static final C53996QlE A0W;
    public static final C53996QlE A0X;
    public static final C53996QlE[] A0Y;
    public static final Random A0Z;
    public int A00 = 0;
    public long A01 = Long.MIN_VALUE;
    public long A02 = Long.MAX_VALUE;
    public long A03 = 0;
    public long[] A04;
    public final String A05;
    public final boolean A06;

    static {
        C53996QlE c53996QlE = new C53996QlE("oxygen_map_draw_time_ns", false);
        A0F = c53996QlE;
        C53996QlE c53996QlE2 = new C53996QlE("oxygen_map_layout_time_ns", false);
        A0K = c53996QlE2;
        A0W = new C53996QlE("oxygen_map_touch_event_time_ns", false);
        C53996QlE c53996QlE3 = new C53996QlE("oxygen_map_tile_download_time_ns", true);
        A0V = c53996QlE3;
        C53996QlE c53996QlE4 = new C53996QlE("oxygen_map_tile_download_size", true);
        A0U = c53996QlE4;
        C53996QlE c53996QlE5 = new C53996QlE("oxygen_map_tree_compaction_time", true);
        A0X = c53996QlE5;
        C53996QlE c53996QlE6 = new C53996QlE("oxygen_map_marker_draw_time", false);
        A0M = c53996QlE6;
        C53996QlE c53996QlE7 = new C53996QlE("oxygen_map_marker_touch_detection_time", false);
        A0N = c53996QlE7;
        C53996QlE c53996QlE8 = new C53996QlE("oxygen_map_info_window_draw_time", false);
        A0J = c53996QlE8;
        A0L = new C53996QlE("oxygen_map_tile_overlay_draw_time_ns", false);
        A0Y = new C53996QlE[]{c53996QlE, c53996QlE2, c53996QlE3, c53996QlE4, c53996QlE5, c53996QlE6, c53996QlE7, c53996QlE8};
        A08 = new C53996QlE("oxygen_map_bitmap_reuse_error", true);
        A0C = new C53996QlE("oxygen_map_disk_cache_null_key_error", true);
        A0E = new C53996QlE("oxygen_map_disk_cache_write_error", true);
        A0D = new C53996QlE("oxygen_map_disk_cache_read_error", true);
        A0B = new C53996QlE("oxygen_map_disk_cache_init_error", true);
        A09 = new C53996QlE("oxygen_map_config_fetch_error", true);
        A0T = new C53996QlE("oxygen_map_tile_download_error", true);
        A0P = new C53996QlE("oxygen_map_static_map_image_download_error", true);
        A0S = new C53996QlE("oxygen_map_suppressed_drain_to_byte_array_error", true);
        A0O = new C53996QlE("oxygen_map_runtime_permission_error", true);
        A0Q = new C53996QlE("oxygen_map_static_map_report_button_clicked", false);
        A0A = new C53996QlE("oxygen_map_default_reporter_dialog_clicked", false);
        A0R = new C53996QlE("oxygen_map_static_map_view_impression", false);
        A0I = new C53996QlE("oxygen_map_dynamic_map_warm_tti_ns", false);
        A0G = new C53996QlE("oxygen_map_dynamic_map_cold_tti_ns", false);
        A0H = new C53996QlE("oxygen_map_dynamic_map_stats_per_impression", false);
        A0Z = new Random();
    }

    public C53996QlE(String str, boolean z) {
        this.A05 = str;
        this.A06 = z;
    }

    private void A00(long j) {
        long[] jArr = this.A04;
        if (jArr == null) {
            jArr = new long[256];
            this.A04 = jArr;
        }
        long j2 = this.A01;
        if (j2 <= j) {
            j2 = j;
        }
        this.A01 = j2;
        long j3 = this.A02;
        if (j3 >= j) {
            j3 = j;
        }
        this.A02 = j3;
        this.A03 += j;
        int i = this.A00;
        if (i < 256) {
            jArr[i] = j;
        } else {
            int iNextInt = A0Z.nextInt(i + 1);
            if (iNextInt < 256) {
                jArr[iNextInt] = j;
            }
        }
        int i2 = i + 1;
        this.A00 = i2;
        if (i2 == 256) {
            if (!this.A06) {
                A01(this);
            } else {
                synchronized (this) {
                    A01(this);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0011 A[PHI: r1
      0x0011: PHI (r1v1 int) = (r1v0 int), (r1v7 int) binds: [B:26:0x000c, B:28:0x000f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C53996QlE c53996QlE) {
        JRU jru = A07;
        if (jru != null) {
            int i = c53996QlE.A00;
            int i2 = 256;
            if (i < 256) {
                i2 = i;
                if (i > 0) {
                    String str = c53996QlE.A05;
                    long[] jArr = c53996QlE.A04;
                    long[] jArr2 = new long[5];
                    if (i2 > 0) {
                        long[] jArrCopyOf = Arrays.copyOf(jArr, i2);
                        Arrays.sort(jArrCopyOf);
                        int i3 = i2 - 1;
                        int i4 = i3 >> 2;
                        int i5 = 0;
                        int i6 = i3 >> 1;
                        int i7 = i3 - i4;
                        double d = i3;
                        int[] iArr = {i4, i6, i7, (int) ((d * 0.9d) + 0.5d), (int) ((d * 0.99d) + 0.5d)};
                        do {
                            jArr2[i5] = jArrCopyOf[iArr[i5]];
                            i5++;
                        } while (i5 < 5);
                    }
                    int i8 = c53996QlE.A00;
                    long j = c53996QlE.A01;
                    long j2 = c53996QlE.A02;
                    long j3 = c53996QlE.A03;
                    AbstractC62122ri abstractC62122riA3q = C51585Ovr.A00((C35291fi) jru.A02.get()).A00.A3q(str);
                    if (abstractC62122riA3q.A0C()) {
                        abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "oxygen_map");
                        abstractC62122riA3q.A08("percentile_25", jArr2[0]);
                        abstractC62122riA3q.A08("percentile_50", jArr2[1]);
                        abstractC62122riA3q.A08("percentile_75", jArr2[2]);
                        abstractC62122riA3q.A08("percentile_90", jArr2[3]);
                        abstractC62122riA3q.A08("percentile_99", jArr2[4]);
                        abstractC62122riA3q.A07("instance_size", i8);
                        abstractC62122riA3q.A08("max_sample_value", j);
                        abstractC62122riA3q.A08("min_sample_value", j2);
                        abstractC62122riA3q.A08("sum_sample_value", j3);
                        abstractC62122riA3q.A03();
                    }
                }
            }
        }
        c53996QlE.A01 = Long.MIN_VALUE;
        c53996QlE.A02 = Long.MAX_VALUE;
        c53996QlE.A03 = 0L;
        c53996QlE.A00 = 0;
    }

    public void A02(long j) {
        if (!this.A06) {
            A00(j);
        } else {
            synchronized (this) {
                A00(j);
            }
        }
    }

    public void A03(String str) {
        synchronized (this) {
            JRU jru = A07;
            if (jru != null) {
                ((C0NH) jru.A01.get()).DBI(this.A05, str);
            }
        }
    }

    public void A04(Throwable th) {
        synchronized (this) {
            JRU jru = A07;
            if (jru != null) {
                ((C0NH) jru.A01.get()).softReport(this.A05, "", th);
            }
        }
    }

    public void A05(Map map) {
        JRU jru = A07;
        if (jru != null) {
            AbstractC62122ri abstractC62122riA3q = C51585Ovr.A00((C35291fi) jru.A02.get()).A00.A3q(this.A05);
            if (abstractC62122riA3q.A0C()) {
                abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "oxygen_map");
                abstractC62122riA3q.A0B(map);
                abstractC62122riA3q.A03();
            }
        }
    }
}
