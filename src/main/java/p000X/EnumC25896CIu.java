package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25896CIu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25896CIu[] A01;
    public static final EnumC25896CIu A02;
    public static final EnumC25896CIu A03;

    static {
        EnumC25896CIu enumC25896CIu = new EnumC25896CIu("STEP_ONE", 0);
        A02 = enumC25896CIu;
        EnumC25896CIu enumC25896CIu2 = new EnumC25896CIu("STEP_TWO", 1);
        A03 = enumC25896CIu2;
        EnumC25896CIu[] enumC25896CIuArr = {enumC25896CIu, enumC25896CIu2};
        A01 = enumC25896CIuArr;
        A00 = AbstractC269016z.A00(enumC25896CIuArr);
    }

    public EnumC25896CIu(String str, int i) {
    }

    public static EnumC25896CIu valueOf(String str) {
        return (EnumC25896CIu) Enum.valueOf(EnumC25896CIu.class, str);
    }

    public static EnumC25896CIu[] values() {
        return (EnumC25896CIu[]) A01.clone();
    }
}
