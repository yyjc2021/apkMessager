package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iyc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40013Iyc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC40013Iyc[] A01;
    public static final EnumC40013Iyc A02;
    public static final EnumC40013Iyc A03;
    public static final EnumC40013Iyc A04;
    public static final EnumC40013Iyc A05;
    public static final EnumC40013Iyc A06;
    public static final EnumC40013Iyc A07;
    public final String value;

    static {
        EnumC40013Iyc enumC40013Iyc = new EnumC40013Iyc("IMAGINE", 0, "imagine");
        A02 = enumC40013Iyc;
        EnumC40013Iyc enumC40013Iyc2 = new EnumC40013Iyc("IMAGINE_IG_PERSONALIZATION", 1, "imagine_ig_personalization");
        A03 = enumC40013Iyc2;
        EnumC40013Iyc enumC40013Iyc3 = new EnumC40013Iyc("MEMU_IG_PERSONALIZATION", 2, "memu_ig_personalization");
        A05 = enumC40013Iyc3;
        EnumC40013Iyc enumC40013Iyc4 = new EnumC40013Iyc("MEMU", 3, "memu");
        A04 = enumC40013Iyc4;
        EnumC40013Iyc enumC40013Iyc5 = new EnumC40013Iyc("MEMU_IN_FEED", 4, "memu_in_feed");
        A06 = enumC40013Iyc5;
        EnumC40013Iyc enumC40013Iyc6 = new EnumC40013Iyc("MEMU_STICKERS", 5, "memu_stickers");
        A07 = enumC40013Iyc6;
        EnumC40013Iyc[] enumC40013IycArr = {enumC40013Iyc, enumC40013Iyc2, enumC40013Iyc3, enumC40013Iyc4, enumC40013Iyc5, enumC40013Iyc6};
        A01 = enumC40013IycArr;
        A00 = AbstractC269016z.A00(enumC40013IycArr);
    }

    public EnumC40013Iyc(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC40013Iyc valueOf(String str) {
        return (EnumC40013Iyc) Enum.valueOf(EnumC40013Iyc.class, str);
    }

    public static EnumC40013Iyc[] values() {
        return (EnumC40013Iyc[]) A01.clone();
    }

    public final boolean A00() {
        return this == A04 || this == A06 || this == A05 || this == A07;
    }
}
