package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.7yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class EnumC171237yz {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC171237yz[] A01;
    public static final EnumC171237yz A02;
    public static final EnumC171237yz A03;

    static {
        EnumC171237yz enumC171237yz = new EnumC171237yz("HIDDEN", 0);
        A02 = enumC171237yz;
        EnumC171237yz enumC171237yz2 = new EnumC171237yz("VISIBLE", 1);
        A03 = enumC171237yz2;
        EnumC171237yz[] enumC171237yzArr = {enumC171237yz, enumC171237yz2};
        A01 = enumC171237yzArr;
        A00 = AbstractC269016z.A00(enumC171237yzArr);
    }

    public EnumC171237yz(String str, int i) {
    }

    public static EnumC171237yz valueOf(String str) {
        return (EnumC171237yz) Enum.valueOf(EnumC171237yz.class, str);
    }

    public static EnumC171237yz[] values() {
        return (EnumC171237yz[]) A01.clone();
    }
}
