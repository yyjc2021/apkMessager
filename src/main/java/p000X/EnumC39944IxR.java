package p000X;

import com.facebook.orca.R$drawable.C01903;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IxR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39944IxR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39944IxR[] A01;
    public static final EnumC39944IxR A02;
    public static final EnumC39944IxR A03;
    public static final EnumC39944IxR A04;
    public static final EnumC39944IxR A05;
    public final int bodyResId;
    public final int iconResId;
    public final int specificTitleResId;
    public final int titleResId;

    static {
        EnumC39944IxR enumC39944IxR = new EnumC39944IxR("GENERAL_ERROR", 0, C01903.facebook_null_states_null_state_gears_two_132, 2132022494, 2132022499, 2132022495);
        A02 = enumC39944IxR;
        EnumC39944IxR enumC39944IxR2 = new EnumC39944IxR("NETWORK_ERROR", 1, C01903.facebook_null_states_null_state_wifi_slash_132, 2132022490, 2132022490, 2132022489);
        A03 = enumC39944IxR2;
        EnumC39944IxR enumC39944IxR3 = new EnumC39944IxR("NOT_FOUND_ERROR", 2, C01903.facebook_null_states_null_state_book_cut_132, 2132022491, 2132022493, 2132022492);
        A04 = enumC39944IxR3;
        EnumC39944IxR enumC39944IxR4 = new EnumC39944IxR("PERMISSION_ERROR", 3, C01903.facebook_null_states_null_state_lock_paper_132, 2132022496, 2132022496, 2132022497);
        A05 = enumC39944IxR4;
        EnumC39944IxR[] enumC39944IxRArr = {enumC39944IxR, enumC39944IxR2, enumC39944IxR3, enumC39944IxR4};
        A01 = enumC39944IxRArr;
        A00 = AbstractC269016z.A00(enumC39944IxRArr);
    }

    public EnumC39944IxR(String str, int i, int i2, int i3, int i4, int i5) {
        this.iconResId = i2;
        this.titleResId = i3;
        this.specificTitleResId = i4;
        this.bodyResId = i5;
    }

    public static EnumC39944IxR valueOf(String str) {
        return (EnumC39944IxR) Enum.valueOf(EnumC39944IxR.class, str);
    }

    public static EnumC39944IxR[] values() {
        return (EnumC39944IxR[]) A01.clone();
    }
}
