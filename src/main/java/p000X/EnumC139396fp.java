package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6fp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC139396fp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC139396fp[] A01;
    public static final EnumC139396fp A02;
    public static final EnumC139396fp A03;
    public static final EnumC139396fp A04;
    public static final EnumC139396fp A05;

    static {
        EnumC139396fp enumC139396fp = new EnumC139396fp("NOT_LOADED", 0);
        A04 = enumC139396fp;
        EnumC139396fp enumC139396fp2 = new EnumC139396fp("LAUNCHING", 1);
        A03 = enumC139396fp2;
        EnumC139396fp enumC139396fp3 = new EnumC139396fp("PAGE_LOADING", 2);
        A05 = enumC139396fp3;
        EnumC139396fp enumC139396fp4 = new EnumC139396fp("FULLY_LOADED", 3);
        A02 = enumC139396fp4;
        EnumC139396fp[] enumC139396fpArr = {enumC139396fp, enumC139396fp2, enumC139396fp3, enumC139396fp4};
        A01 = enumC139396fpArr;
        A00 = AbstractC269016z.A00(enumC139396fpArr);
    }

    public EnumC139396fp(String str, int i) {
    }

    public static EnumC139396fp valueOf(String str) {
        return (EnumC139396fp) Enum.valueOf(EnumC139396fp.class, str);
    }

    public static EnumC139396fp[] values() {
        return (EnumC139396fp[]) A01.clone();
    }
}
