package p000X;

import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public abstract class EDT {
    @NeverInline
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "montage";
            case 2:
                return "active_now_and_montage";
            case 3:
                return C18M.A00(196);
            case 4:
                return "see_all_active";
            default:
                return "active_now";
        }
    }
}
