package p000X;

import android.os.Build;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.8xE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC190008xE {
    public static final ImmutableMap A00(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(AbstractC165627oS.A1W(Build.VERSION.SDK_INT, 30));
        boolean z2 = !z;
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        ImmutableMap.Builder builderA0O = C18O.A0O();
        if (boolValueOf != null) {
            builderA0O.put("uses_rounded_corner_for_floating_self_view", Float.valueOf(boolValueOf.booleanValue() ? 1.0f : 0.0f));
        }
        Float fValueOf = Float.valueOf(0.0f);
        builderA0O.put("prefers_square_for_two_person_grid", fValueOf);
        Float fValueOf2 = Float.valueOf(1.0f);
        builderA0O.put("prefers_floating_self_view_for_two_person_grid", fValueOf2);
        builderA0O.put("hides_items_with_video_off_if_possible", fValueOf2);
        if (boolValueOf2 != null) {
            builderA0O.put("prefers_non_square_grid", Float.valueOf(z2 ? 1.0f : 0.0f));
        }
        builderA0O.put("enables_active_speaker_only_mode", fValueOf);
        return AbstractC93744aC.A0R(builderA0O);
    }
}
