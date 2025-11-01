package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.google.common.collect.ImmutableMap;
import kotlin.Deprecated;

/* renamed from: X.7Ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC152417Ay {
    public static final int A00(C6I3 c6i3, PlayerOrigin playerOrigin, String str, String str2) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(':');
        sbA0n.append(playerOrigin);
        sbA0n.append(':');
        sbA0n.append(c6i3);
        sbA0n.append(':');
        return AnonymousClass001.A0e(str2, sbA0n).hashCode();
    }

    public static void A01(C7B3 c7b3, ImmutableMap.Builder builder, String str) {
        String strA0Z = AbstractC10760Rg.A0Z("before_started_playing_", str);
        Long lValueOf = Long.valueOf(c7b3.A02);
        long j = c7b3.A03;
        builder.put(strA0Z, StringFormatUtil.formatStrLocaleSafe("position=%d;start_time=%d;end_time=%d", lValueOf, Long.valueOf(j), Long.valueOf(j + c7b3.A01)));
    }

    @Deprecated(message = "")
    public static final void A02(C50966Ohm c50966Ohm, ImmutableMap.Builder builder) {
        C51101Ok7 c51101Ok7A01 = c50966Ohm.A01();
        AbstractC93734aB.A1Q(builder, AbstractC10760Rg.A0Z("before_started_playing_", "stall_time"), (int) (c51101Ok7A01.A02 * 1000.0f));
        AbstractC93734aB.A1Q(builder, AbstractC10760Rg.A0Z("before_started_playing_", "stall_count"), c51101Ok7A01.A04);
        AbstractC93734aB.A1R(builder, AbstractC10760Rg.A0Z("before_started_playing_", "is_stalling"), false);
        C7B3 c7b3 = c51101Ok7A01.A07;
        if (c7b3 != null) {
            A01(c7b3, builder, "first_stall");
        }
        C7B3 c7b32 = c51101Ok7A01.A08;
        if (c7b32 != null) {
            A01(c7b32, builder, "last_stall");
        }
    }
}
