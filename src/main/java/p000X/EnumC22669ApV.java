package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.ApV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC22669ApV {
    public static final EnumC22669ApV[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC22669ApV[] A02;
    public static final EnumC22669ApV A03;
    public static final EnumC22669ApV A04;
    public static final EnumC22669ApV A05;
    public static final EnumC22669ApV A06;
    public static final EnumC22669ApV A07;

    static {
        EnumC22669ApV enumC22669ApV = new EnumC22669ApV("COMPOSE", 0);
        A03 = enumC22669ApV;
        EnumC22669ApV enumC22669ApV2 = new EnumC22669ApV("COMPOSE_BLANK_STATE", 1);
        A04 = enumC22669ApV2;
        EnumC22669ApV enumC22669ApV3 = new EnumC22669ApV("READ_MONTAGE", 2);
        A06 = enumC22669ApV3;
        EnumC22669ApV enumC22669ApV4 = new EnumC22669ApV("UNREAD_MONTAGE", 3);
        A07 = enumC22669ApV4;
        EnumC22669ApV enumC22669ApV5 = new EnumC22669ApV("MY_MONTAGE", 4);
        A05 = enumC22669ApV5;
        EnumC22669ApV[] enumC22669ApVArr = {enumC22669ApV, enumC22669ApV2, enumC22669ApV3, enumC22669ApV4, enumC22669ApV5, new EnumC22669ApV("MY_MONTAGE_WITH_COMPOSE", 5)};
        A02 = enumC22669ApVArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC22669ApVArr);
        A01 = c268916yA00;
        A00 = (EnumC22669ApV[]) c268916yA00.toArray(new EnumC22669ApV[0]);
    }

    public EnumC22669ApV(String str, int i) {
    }

    public static EnumC22669ApV valueOf(String str) {
        return (EnumC22669ApV) Enum.valueOf(EnumC22669ApV.class, str);
    }

    public static EnumC22669ApV[] values() {
        return (EnumC22669ApV[]) A02.clone();
    }
}
