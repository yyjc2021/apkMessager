package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25884CIe {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25884CIe[] A01;
    public static final EnumC25884CIe A02;
    public static final EnumC25884CIe A03;

    static {
        EnumC25884CIe enumC25884CIe = new EnumC25884CIe("SHOW_DIALOG", 0);
        A03 = enumC25884CIe;
        EnumC25884CIe enumC25884CIe2 = new EnumC25884CIe("HIDE_DIALOG", 1);
        A02 = enumC25884CIe2;
        EnumC25884CIe[] enumC25884CIeArr = {enumC25884CIe, enumC25884CIe2};
        A01 = enumC25884CIeArr;
        A00 = AbstractC269016z.A00(enumC25884CIeArr);
    }

    public EnumC25884CIe(String str, int i) {
    }

    public static EnumC25884CIe valueOf(String str) {
        return (EnumC25884CIe) Enum.valueOf(EnumC25884CIe.class, str);
    }

    public static EnumC25884CIe[] values() {
        return (EnumC25884CIe[]) A01.clone();
    }
}
