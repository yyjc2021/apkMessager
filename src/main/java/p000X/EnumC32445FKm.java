package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32445FKm {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32445FKm[] A01;
    public static final EnumC32445FKm A02;
    public static final EnumC32445FKm A03;
    public static final EnumC32445FKm A04;

    static {
        EnumC32445FKm enumC32445FKm = new EnumC32445FKm("DECORATION_SMALL", 0);
        A02 = enumC32445FKm;
        EnumC32445FKm enumC32445FKm2 = new EnumC32445FKm("DECORATION_STANDARD", 1);
        A03 = enumC32445FKm2;
        EnumC32445FKm enumC32445FKm3 = new EnumC32445FKm("STORY_VIEWER_BACKGROUND", 2);
        A04 = enumC32445FKm3;
        EnumC32445FKm[] enumC32445FKmArr = {enumC32445FKm, enumC32445FKm2, enumC32445FKm3, new EnumC32445FKm("TOP_OF_HOME_BACKGROUND", 3)};
        A01 = enumC32445FKmArr;
        A00 = AbstractC269016z.A00(enumC32445FKmArr);
    }

    public EnumC32445FKm(String str, int i) {
    }

    public static EnumC32445FKm valueOf(String str) {
        return (EnumC32445FKm) Enum.valueOf(EnumC32445FKm.class, str);
    }

    public static EnumC32445FKm[] values() {
        return (EnumC32445FKm[]) A01.clone();
    }
}
