package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32446FKo {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32446FKo[] A01;
    public static final EnumC32446FKo A02;
    public static final EnumC32446FKo A03;
    public static final EnumC32446FKo A04;
    public static final EnumC32446FKo A05;

    static {
        EnumC32446FKo enumC32446FKo = new EnumC32446FKo("FACEBOOK", 0);
        A02 = enumC32446FKo;
        EnumC32446FKo enumC32446FKo2 = new EnumC32446FKo("MESSENGER", 1);
        A04 = enumC32446FKo2;
        EnumC32446FKo enumC32446FKo3 = new EnumC32446FKo("GAMES", 2);
        A03 = enumC32446FKo3;
        EnumC32446FKo enumC32446FKo4 = new EnumC32446FKo("NO_BADGE", 3);
        A05 = enumC32446FKo4;
        EnumC32446FKo[] enumC32446FKoArr = {enumC32446FKo, enumC32446FKo2, enumC32446FKo3, enumC32446FKo4};
        A01 = enumC32446FKoArr;
        A00 = AbstractC269016z.A00(enumC32446FKoArr);
    }

    public EnumC32446FKo(String str, int i) {
    }

    public static EnumC32446FKo valueOf(String str) {
        return (EnumC32446FKo) Enum.valueOf(EnumC32446FKo.class, str);
    }

    public static EnumC32446FKo[] values() {
        return (EnumC32446FKo[]) A01.clone();
    }
}
