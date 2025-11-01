package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CJn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25915CJn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25915CJn[] A01;
    public static final EnumC25915CJn A02;
    public static final EnumC25915CJn A03;
    public static final EnumC25915CJn A04;
    public static final EnumC25915CJn A05;

    static {
        EnumC25915CJn enumC25915CJn = new EnumC25915CJn("INTRO", 0);
        A03 = enumC25915CJn;
        EnumC25915CJn enumC25915CJn2 = new EnumC25915CJn("SELECTING", 1);
        A05 = enumC25915CJn2;
        EnumC25915CJn enumC25915CJn3 = new EnumC25915CJn("ATTEMPT_SAVE_LOADING", 2);
        A02 = enumC25915CJn3;
        EnumC25915CJn enumC25915CJn4 = new EnumC25915CJn("SAVE_SUCCESS", 3);
        A04 = enumC25915CJn4;
        EnumC25915CJn[] enumC25915CJnArr = {enumC25915CJn, enumC25915CJn2, enumC25915CJn3, enumC25915CJn4};
        A01 = enumC25915CJnArr;
        A00 = AbstractC269016z.A00(enumC25915CJnArr);
    }

    public EnumC25915CJn(String str, int i) {
    }

    public static EnumC25915CJn valueOf(String str) {
        return (EnumC25915CJn) Enum.valueOf(EnumC25915CJn.class, str);
    }

    public static EnumC25915CJn[] values() {
        return (EnumC25915CJn[]) A01.clone();
    }
}
