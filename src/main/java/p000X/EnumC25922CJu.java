package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25922CJu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25922CJu[] A01;
    public static final EnumC25922CJu A02;
    public static final EnumC25922CJu A03;
    public static final EnumC25922CJu A04;
    public static final EnumC25922CJu A05;

    static {
        EnumC25922CJu enumC25922CJu = new EnumC25922CJu("ERROR", 0);
        A03 = enumC25922CJu;
        EnumC25922CJu enumC25922CJu2 = new EnumC25922CJu("OUTGOING_REQUEST", 1);
        A04 = enumC25922CJu2;
        EnumC25922CJu enumC25922CJu3 = new EnumC25922CJu("CAN_REQUEST", 2);
        A02 = enumC25922CJu3;
        EnumC25922CJu enumC25922CJu4 = new EnumC25922CJu("REMOVED", 3);
        A05 = enumC25922CJu4;
        EnumC25922CJu[] enumC25922CJuArr = {enumC25922CJu, enumC25922CJu2, enumC25922CJu3, enumC25922CJu4};
        A01 = enumC25922CJuArr;
        A00 = AbstractC269016z.A00(enumC25922CJuArr);
    }

    public EnumC25922CJu(String str, int i) {
    }

    public static EnumC25922CJu valueOf(String str) {
        return (EnumC25922CJu) Enum.valueOf(EnumC25922CJu.class, str);
    }

    public static EnumC25922CJu[] values() {
        return (EnumC25922CJu[]) A01.clone();
    }
}
