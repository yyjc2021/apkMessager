package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iwb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39892Iwb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39892Iwb[] A01;
    public static final EnumC39892Iwb A02;
    public static final EnumC39892Iwb A03;
    public static final EnumC39892Iwb A04;
    public static final EnumC39892Iwb A05;
    public static final EnumC39892Iwb A06;
    public final String jsonValue;

    static {
        EnumC39892Iwb enumC39892Iwb = new EnumC39892Iwb("PHOTO", 0, "PHOTO");
        A04 = enumC39892Iwb;
        EnumC39892Iwb enumC39892Iwb2 = new EnumC39892Iwb("ANIMATION", 1, "ANIMATION");
        A02 = enumC39892Iwb2;
        EnumC39892Iwb enumC39892Iwb3 = new EnumC39892Iwb("VIDEO", 2, "VIDEO");
        A06 = enumC39892Iwb3;
        EnumC39892Iwb enumC39892Iwb4 = new EnumC39892Iwb("STICKER", 3, "STICKER");
        A05 = enumC39892Iwb4;
        EnumC39892Iwb enumC39892Iwb5 = new EnumC39892Iwb("AVATAR_STICKER", 4, "AVATAR_STICKER");
        A03 = enumC39892Iwb5;
        EnumC39892Iwb[] enumC39892IwbArr = {enumC39892Iwb, enumC39892Iwb2, enumC39892Iwb3, enumC39892Iwb4, enumC39892Iwb5};
        A01 = enumC39892IwbArr;
        A00 = AbstractC269016z.A00(enumC39892IwbArr);
    }

    public EnumC39892Iwb(String str, int i, String str2) {
        this.jsonValue = str2;
    }

    public static EnumC39892Iwb valueOf(String str) {
        return (EnumC39892Iwb) Enum.valueOf(EnumC39892Iwb.class, str);
    }

    public static EnumC39892Iwb[] values() {
        return (EnumC39892Iwb[]) A01.clone();
    }
}
