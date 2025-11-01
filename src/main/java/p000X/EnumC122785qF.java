package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5qF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC122785qF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC122785qF[] A01;
    public static final EnumC122785qF A02;
    public static final EnumC122785qF A03;
    public static final EnumC122785qF A04;
    public static final EnumC122785qF A05;

    static {
        EnumC122785qF enumC122785qF = new EnumC122785qF("SECURITY_ALERT", 0);
        A04 = enumC122785qF;
        EnumC122785qF enumC122785qF2 = new EnumC122785qF("CLIENT", 1);
        A03 = enumC122785qF2;
        EnumC122785qF enumC122785qF3 = new EnumC122785qF("SERVER", 2);
        A05 = enumC122785qF3;
        EnumC122785qF enumC122785qF4 = new EnumC122785qF("AGGREGATED_JEWEL", 3);
        A02 = enumC122785qF4;
        EnumC122785qF[] enumC122785qFArr = {enumC122785qF, enumC122785qF2, enumC122785qF3, enumC122785qF4};
        A01 = enumC122785qFArr;
        A00 = AbstractC269016z.A00(enumC122785qFArr);
    }

    public EnumC122785qF(String str, int i) {
    }

    public static EnumC122785qF valueOf(String str) {
        return (EnumC122785qF) Enum.valueOf(EnumC122785qF.class, str);
    }

    public static EnumC122785qF[] values() {
        return (EnumC122785qF[]) A01.clone();
    }
}
