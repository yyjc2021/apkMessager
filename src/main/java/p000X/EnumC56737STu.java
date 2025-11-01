package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.STu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56737STu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56737STu[] A01;
    public static final EnumC56737STu A02;
    public static final EnumC56737STu A03;

    static {
        EnumC56737STu enumC56737STu = new EnumC56737STu("On", 0);
        A03 = enumC56737STu;
        EnumC56737STu enumC56737STu2 = new EnumC56737STu("Off", 1);
        A02 = enumC56737STu2;
        EnumC56737STu[] enumC56737STuArr = {enumC56737STu, enumC56737STu2, new EnumC56737STu("Indeterminate", 2)};
        A01 = enumC56737STuArr;
        A00 = AbstractC269016z.A00(enumC56737STuArr);
    }

    public EnumC56737STu(String str, int i) {
    }

    public static EnumC56737STu valueOf(String str) {
        return (EnumC56737STu) Enum.valueOf(EnumC56737STu.class, str);
    }

    public static EnumC56737STu[] values() {
        return (EnumC56737STu[]) A01.clone();
    }
}
