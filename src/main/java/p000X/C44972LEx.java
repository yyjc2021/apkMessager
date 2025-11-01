package p000X;

/* renamed from: X.LEx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public class C44972LEx {
    public final C4N1 A00;

    public C44972LEx(C4N1 c4n1) {
        this.A00 = c4n1;
    }

    public void A00(C84793wt c84793wt, String str, int i) {
        if (this instanceof C154927Lg) {
            C1279160u.A00();
            if (i == 3) {
                try {
                    C06A c06aA0E = ECF.A0E(0);
                    c06aA0E.put("request_source", str);
                    String strValueOf = String.valueOf(false);
                    c06aA0E.put("is_notification_unread", strValueOf);
                    c06aA0E.put("has_blue_badge", strValueOf);
                    String strValueOf2 = String.valueOf(0);
                    c06aA0E.put("rank_index", strValueOf2);
                    String strValueOf3 = String.valueOf(0.0d);
                    c06aA0E.put("d_profile_click", strValueOf3);
                    c06aA0E.put("d_profile_visit", strValueOf3);
                    c06aA0E.put("is_target_fbshorts", strValueOf);
                    c06aA0E.put("num_profile_prefetched", strValueOf2);
                    c84793wt.A05 = c06aA0E;
                } finally {
                    C1279160u.A00();
                }
            }
        }
    }

    public C44972LEx() {
        this(null);
    }
}
