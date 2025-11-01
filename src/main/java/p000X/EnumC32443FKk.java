package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32443FKk {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32443FKk[] A01;
    public static final EnumC32443FKk A02;
    public static final EnumC32443FKk A03;
    public static final EnumC32443FKk A04;

    static {
        EnumC32443FKk enumC32443FKk = new EnumC32443FKk("HOW_TO_REPORT", 0);
        A03 = enumC32443FKk;
        EnumC32443FKk enumC32443FKk2 = new EnumC32443FKk("GET_HELP", 1);
        A02 = enumC32443FKk2;
        EnumC32443FKk enumC32443FKk3 = new EnumC32443FKk("SEE_COMMUNITY_STANDARDS", 2);
        A04 = enumC32443FKk3;
        EnumC32443FKk[] enumC32443FKkArr = {enumC32443FKk, enumC32443FKk2, enumC32443FKk3};
        A01 = enumC32443FKkArr;
        A00 = AbstractC269016z.A00(enumC32443FKkArr);
    }

    public EnumC32443FKk(String str, int i) {
    }

    public static EnumC32443FKk valueOf(String str) {
        return (EnumC32443FKk) Enum.valueOf(EnumC32443FKk.class, str);
    }

    public static EnumC32443FKk[] values() {
        return (EnumC32443FKk[]) A01.clone();
    }
}
