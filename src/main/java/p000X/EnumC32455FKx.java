package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKx, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32455FKx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32455FKx[] A01;
    public static final EnumC32455FKx A02;
    public static final EnumC32455FKx A03;
    public static final EnumC32455FKx A04;
    public static final EnumC32455FKx A05;

    static {
        EnumC32455FKx enumC32455FKx = new EnumC32455FKx("EVERYONE", 0);
        A04 = enumC32455FKx;
        EnumC32455FKx enumC32455FKx2 = new EnumC32455FKx("ALL_FRIENDS", 1);
        A02 = enumC32455FKx2;
        EnumC32455FKx enumC32455FKx3 = new EnumC32455FKx("FRIENDS_OF_FRIENDS", 2);
        A05 = enumC32455FKx3;
        EnumC32455FKx enumC32455FKx4 = new EnumC32455FKx("CUSTOM", 3);
        A03 = enumC32455FKx4;
        EnumC32455FKx[] enumC32455FKxArr = {enumC32455FKx, enumC32455FKx2, enumC32455FKx3, enumC32455FKx4, new EnumC32455FKx("SELF", 4)};
        A01 = enumC32455FKxArr;
        A00 = AbstractC269016z.A00(enumC32455FKxArr);
    }

    public EnumC32455FKx(String str, int i) {
    }

    public static EnumC32455FKx valueOf(String str) {
        return (EnumC32455FKx) Enum.valueOf(EnumC32455FKx.class, str);
    }

    public static EnumC32455FKx[] values() {
        return (EnumC32455FKx[]) A01.clone();
    }
}
