package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0G0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0G0 implements Comparable {
    public static final C0G0 A04;
    public static final C0G0 A05;
    public static final C0G0 A06;
    public static final C0G0 A07;
    public static final C0G0 A08;
    public static final C0G0 A09;
    public static final C0G0 A0A;
    public static final C0G0 A0B;
    public static final C0G0 A0C;
    public static final C0G0 A0D;
    public static final C0G0 A0E;
    public static final C0G0 A0F;
    public static final C0G0 A0G;
    public static final C0G0 A0H;
    public static final C0G0 A0I;
    public static final C0G0 A0J;
    public static final C0G0 A0K;
    public static final C0G0 A0L;
    public static final C0G0 A0M;
    public static final C0G0 A0N;
    public static final C0G0 A0O;
    public static final C0G0 A0P;
    public static final C0G0 A0Q;
    public static final C0G0 A0R;
    public static final C0G0 A0S;
    public static final C0G0 A0T;
    public static final C0G0 A0U;
    public static final C0G0 A0V;
    public static final C0G0 A0W;
    public static final C0G0 A0X;
    public static final C0G0 A0Y;
    public static final C0G0 A0Z;
    public static final C0G0 A0a;
    public static final C0G0 A0b;
    public static final C0G0 A0c;
    public static final C0G0 A0d;
    public static final C0G0 A0e;
    public static final C0G0 A0f;
    public static final C0G0 A0g;
    public static final C0G0 A0h;
    public static final C0G0 A0i;
    public static final C0G0 A0j;
    public static final C0G0 A0k;
    public static final C0G0 A0l;
    public static final C0G0 A0m;
    public static final C0G0 A0n;
    public static final C0G0 A0o;
    public static final C0G0 A0p;
    public static final C0G0 A0q;
    public static final C0G0 A0r;
    public static final C0G0 A0s;
    public static final C0G0 A0t;
    public static final C0G0 A0u;
    public static final C0G0 A0v;
    public static final C0G0 A0w;
    public static final C0G0 A0x;
    public static final C0G0 A0y;
    public static final C0G0 A0z;
    public static final C0G0 A10;
    public static final C0G0 A11;
    public static final C0G0 A12;
    public static final C0G0 A13;
    public static final C0G0 A14;
    public static final C0G0 A15;
    public static final C0G0 A16;
    public static final C0G0 A17;
    public static final C0G0 A18;
    public static final C0G0 A19;
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0G0 c0g0 = (C0G0) obj;
                if (!this.A03.equals(c0g0.A03) || !this.A02.equals(c0g0.A02) || this.A00 != c0g0.A00 || this.A01 != c0g0.A01) {
                }
            }
            return false;
        }
        return true;
    }

    static {
        Integer num = C0RG.A00;
        A0X = new C0G0("java_heap_used", num);
        A0W = new C0G0("java_heap_limit", num);
        A0u = new C0G0("native_heap_used", num);
        A0s = new C0G0("native_heap_arena", num);
        A0t = new C0G0("native_heap_mmaped", num);
        A16 = new C0G0("system_nonevictable", num);
        A13 = new C0G0("system_kernel", num);
        A17 = new C0G0("system_shared", num);
        A0z = new C0G0("system_anonymous", num);
        A10 = new C0G0("system_available", num);
        A0r = new C0G0("memory_pressure_some_10s", C0RG.A0j);
        A0q = new C0G0("memcg_memory_usage", num);
        A0p = new C0G0("memcg_memory_plus_swap_usage", num);
        A11 = new C0G0("system_ion_heap", num);
        A12 = new C0G0("system_ion_pagepool", num);
        Integer num2 = C0RG.A01;
        Integer num3 = C0RG.A0N;
        A14 = new C0G0("system_memory_red_time", num3);
        A06 = new C0G0("address_space_memory_red_time", num3);
        A0Y = new C0G0("java_memory_red_time", num3);
        A15 = new C0G0("system_memory_yellow_time", num3);
        A07 = new C0G0("address_space_memory_yellow_time", num3);
        A0Z = new C0G0("java_memory_yellow_time", num3);
        A19 = new C0G0("total_foreground_time", num3);
        C0G0 c0g0 = new C0G0();
        c0g0.A03 = "";
        c0g0.A02 = "address_space_largest_free_chunk";
        c0g0.A01 = num;
        c0g0.A00 = num2;
        A05 = c0g0;
        A08 = new C0G0("address_space_used", num);
        A18 = new C0G0("thread_count", num2);
        A0c = new C0G0("major_faults_per_second", num2);
        A0A = new C0G0("block_io_delays_per_second", num3);
        A0I = new C0G0("fresco_bitmap_cache_used", num);
        A0J = new C0G0("fresco_bitmap_pool_total", num);
        A0H = new C0G0("fresco_in_use_bitmaps", num);
        A0K = new C0G0("fresco_encoded_cache_used", num);
        A04 = new C0G0("active_media_codecs", num2);
        A0F = new C0G0("own_resident_anonymous", num);
        A0G = new C0G0("own_rss", num);
        A09 = new C0G0("all_process_resident_anonymous", num);
        A0T = new C0G0("hermes_allocated", num);
        A0U = new C0G0("hermes_heap_size", num);
        A0V = new C0G0("hermes_malloc_size", num);
        A0S = new C0G0("hermes_address_space", num);
        Integer num4 = C0RG.A0C;
        A0w = new C0G0("oom_adj", num4);
        A0x = new C0G0("oom_score", num4);
        A0y = new C0G0("oom_score_adj", num4);
        A0j = new C0G0("maps_ion_heap", num);
        A0k = new C0G0("maps_malloc", num);
        A0l = new C0G0("maps_opengl", num);
        A0i = new C0G0("maps_gralloc", num);
        A0n = new C0G0("maps_so_files", num);
        A0f = new C0G0("maps_art_files", num);
        A0e = new C0G0("maps_apk_jar_zip_files", num);
        A0o = new C0G0("maps_stacks", num);
        A0h = new C0G0("maps_dalvik", num);
        A0g = new C0G0("maps_ashmem", num);
        A0d = new C0G0("maps_anonymous", num);
        A0m = new C0G0("maps_other", num);
        A0L = new C0G0("gc", num2);
        A0R = new C0G0("gpu_total_used", num);
        A0Q = new C0G0("gpu_purgeable", num);
        A0M = new C0G0("gpu_cache_image_texture", num);
        A0N = new C0G0("gpu_cache_mask_texture", num);
        A0P = new C0G0("gpu_cache_scratch", num);
        A0O = new C0G0("gpu_cache_other", num);
        A0D = new C0G0("cpu_memory_used", num);
        A0E = new C0G0("cpu_purgeable", num);
        A0B = new C0G0("cpu_cache_glyph", num);
        A0C = new C0G0("cpu_cache_other", num);
        A0a = new C0G0("layers_memory_used", num);
        A0b = new C0G0("layers", num2);
        A0v = new C0G0("null_metric", num2);
    }

    @NeverInline
    public C0G0(String str, Integer num) {
        Integer num2 = C0RG.A00;
        this.A03 = "";
        this.A02 = str;
        this.A01 = num;
        this.A00 = num2;
    }

    @NeverInline
    public String A00() {
        String str = this.A03;
        return !"".equals(str) ? AbstractC10760Rg.A0k(this.A02, "-", str) : this.A02;
    }

    public String A01(String str) {
        return AbstractC10760Rg.A12("cur", str, A00(), str, C0QY.A00(this.A01));
    }

    public String A02(String str) {
        return AbstractC10760Rg.A12("max", str, A00(), str, C0QY.A00(this.A01));
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        C0G0 c0g0 = (C0G0) obj;
        int iCompareTo = this.A02.compareTo(c0g0.A02);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = this.A03.compareTo(c0g0.A03);
        if (iCompareTo2 != 0) {
            return iCompareTo2;
        }
        int iCompareTo3 = this.A01.compareTo(c0g0.A01);
        return iCompareTo3 == 0 ? this.A00.compareTo(c0g0.A00) : iCompareTo3;
    }

    public int hashCode() {
        String str;
        int iHashCode = (this.A03.hashCode() * 7) + (this.A02.hashCode() * 5);
        int iIntValue = this.A00.intValue();
        int iHashCode2 = iHashCode + (((1 != iIntValue ? "HIGHER_IS_WORSE" : "HIGHER_IS_BETTER").hashCode() + iIntValue) * 3);
        int iIntValue2 = this.A01.intValue();
        switch (iIntValue2) {
            case 1:
                str = "COUNT";
                break;
            case 2:
                str = "SCORE";
                break;
            case 3:
                str = "MILLISECONDS";
                break;
            case 4:
                str = "BYTES";
                break;
            case 5:
                str = "PERCENT";
                break;
            default:
                str = "KILOBYTES";
                break;
        }
        return iHashCode2 + str.hashCode() + iIntValue2;
    }

    public String toString() {
        return AbstractC10760Rg.A0k("MemoryTimelineMetric[", A00(), "]");
    }
}
