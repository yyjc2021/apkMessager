package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pea, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52170Pea {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52170Pea[] A01;
    public static final EnumC52170Pea A02;
    public static final EnumC52170Pea A03;
    public static final EnumC52170Pea A04;
    public static final EnumC52170Pea A05;
    public static final EnumC52170Pea A06;

    static {
        EnumC52170Pea enumC52170Pea = new EnumC52170Pea("DENSE", 0);
        A03 = enumC52170Pea;
        EnumC52170Pea enumC52170Pea2 = new EnumC52170Pea("ID_LIST", 1);
        A05 = enumC52170Pea2;
        EnumC52170Pea enumC52170Pea3 = new EnumC52170Pea("ID_SCORE_LIST", 2);
        A06 = enumC52170Pea3;
        EnumC52170Pea enumC52170Pea4 = new EnumC52170Pea("EMBEDDING", 3);
        A04 = enumC52170Pea4;
        EnumC52170Pea enumC52170Pea5 = new EnumC52170Pea("CROP", 4);
        A02 = enumC52170Pea5;
        EnumC52170Pea[] enumC52170PeaArr = {enumC52170Pea, enumC52170Pea2, enumC52170Pea3, enumC52170Pea4, enumC52170Pea5, new EnumC52170Pea("STRING", 5)};
        A01 = enumC52170PeaArr;
        A00 = AbstractC269016z.A00(enumC52170PeaArr);
    }

    public EnumC52170Pea(String str, int i) {
    }

    public static EnumC52170Pea valueOf(String str) {
        return (EnumC52170Pea) Enum.valueOf(EnumC52170Pea.class, str);
    }

    public static EnumC52170Pea[] values() {
        return (EnumC52170Pea[]) A01.clone();
    }
}
