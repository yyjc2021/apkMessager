package p000X;

import com.facebook.orca.R$drawable.C01903;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39905Iwo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39905Iwo[] A01;
    public static final EnumC39905Iwo A02;
    public static final EnumC39905Iwo A03;
    public static final EnumC39905Iwo A04;
    public static final EnumC39905Iwo A05;
    public static final EnumC39905Iwo A06;
    public static final EnumC39905Iwo A07;
    public static final EnumC39905Iwo A08;
    public static final EnumC39905Iwo A09;
    public static final EnumC39905Iwo A0A;
    public final int iconResId;

    static {
        EnumC39905Iwo enumC39905Iwo = new EnumC39905Iwo("CONTENT", 0, C01903.facebook_null_states_null_state_folder_paper_132);
        A03 = enumC39905Iwo;
        EnumC39905Iwo enumC39905Iwo2 = new EnumC39905Iwo("NOTIFICATIONS", 1, C01903.facebook_null_states_null_state_notification_132);
        A07 = enumC39905Iwo2;
        EnumC39905Iwo enumC39905Iwo3 = new EnumC39905Iwo("MESSAGE", 2, C01903.facebook_null_states_null_state_envelop_paper_132);
        A06 = enumC39905Iwo3;
        EnumC39905Iwo enumC39905Iwo4 = new EnumC39905Iwo("PEOPLE", 3, C01903.facebook_null_states_null_state_badge_lines_132);
        A09 = enumC39905Iwo4;
        EnumC39905Iwo enumC39905Iwo5 = new EnumC39905Iwo("MEDIA", 4, C01903.facebook_null_states_null_state_clapper_play_132);
        A05 = enumC39905Iwo5;
        EnumC39905Iwo enumC39905Iwo6 = new EnumC39905Iwo("LISTS", 5, C01903.facebook_null_states_null_state_drawer_paper_132);
        A04 = enumC39905Iwo6;
        EnumC39905Iwo enumC39905Iwo7 = new EnumC39905Iwo("PRIVACY", 6, C01903.facebook_null_states_null_state_lock_paper_132);
        A0A = enumC39905Iwo7;
        EnumC39905Iwo enumC39905Iwo8 = new EnumC39905Iwo("NO_RESULTS", 7, C01903.facebook_null_states_null_state_magnifying_glass_paper_132);
        A08 = enumC39905Iwo8;
        EnumC39905Iwo enumC39905Iwo9 = new EnumC39905Iwo("ALBUM", 8, C01903.facebook_null_states_null_state_polaroids_132);
        A02 = enumC39905Iwo9;
        EnumC39905Iwo[] enumC39905IwoArr = {enumC39905Iwo, enumC39905Iwo2, enumC39905Iwo3, enumC39905Iwo4, enumC39905Iwo5, enumC39905Iwo6, enumC39905Iwo7, enumC39905Iwo8, enumC39905Iwo9};
        A01 = enumC39905IwoArr;
        A00 = AbstractC269016z.A00(enumC39905IwoArr);
    }

    public EnumC39905Iwo(String str, int i, int i2) {
        this.iconResId = i2;
    }

    public static EnumC39905Iwo valueOf(String str) {
        return (EnumC39905Iwo) Enum.valueOf(EnumC39905Iwo.class, str);
    }

    public static EnumC39905Iwo[] values() {
        return (EnumC39905Iwo[]) A01.clone();
    }
}
