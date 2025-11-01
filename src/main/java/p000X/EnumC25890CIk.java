package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25890CIk {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25890CIk[] A01;
    public static final EnumC25890CIk A02;
    public static final EnumC25890CIk A03;

    static {
        EnumC25890CIk enumC25890CIk = new EnumC25890CIk("SUCCESS", 0);
        A03 = enumC25890CIk;
        EnumC25890CIk enumC25890CIk2 = new EnumC25890CIk("FAILURE", 1);
        A02 = enumC25890CIk2;
        EnumC25890CIk[] enumC25890CIkArr = {enumC25890CIk, enumC25890CIk2};
        A01 = enumC25890CIkArr;
        A00 = AbstractC269016z.A00(enumC25890CIkArr);
    }

    public EnumC25890CIk(String str, int i) {
    }

    public static EnumC25890CIk valueOf(String str) {
        return (EnumC25890CIk) Enum.valueOf(EnumC25890CIk.class, str);
    }

    public static EnumC25890CIk[] values() {
        return (EnumC25890CIk[]) A01.clone();
    }
}
