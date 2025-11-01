package p000X;

/* renamed from: X.3D1, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3D1 {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "hits";
            case 1:
                return "misses";
            case 2:
                return "bytes";
            case 3:
                return "entries";
            case 4:
                return "eviction_on_cache_full_call";
            case 5:
                return "eviction_on_cache_full_item";
            case 6:
                return "eviction_on_cache_full_size";
            case 7:
                return "eviction_on_stale_call";
            case 8:
                return "eviction_on_stale_item";
            case 9:
                return "eviction_on_stale_size";
            case 10:
                return "eviction_on_user_forced_call";
            case 11:
                return "eviction_on_user_forced_item";
            case 12:
                return "eviction_on_user_forced_size";
            case 13:
                return "eviction_on_cache_manager_trimmed_call";
            case 14:
                return "eviction_on_cache_manager_trimmed_item";
            case 15:
                return "eviction_on_cache_manager_trimmed_size";
            case 16:
                return "insertion_item";
            case 17:
                return "insertion_size";
            case 18:
                return "write_exceptions";
            case 19:
                return "read_exceptions";
            case 20:
                return "write_attempts";
            default:
                return "hit_time_ms";
        }
    }
}
