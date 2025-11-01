package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CMn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25993CMn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25993CMn[] A01;
    public static final EnumC25993CMn A02;
    public static final EnumC25993CMn A03;
    public static final EnumC25993CMn A04;
    public final String value;

    static {
        EnumC25993CMn enumC25993CMn = new EnumC25993CMn("FLIP_SPIN", 0, "flip_spin");
        A02 = enumC25993CMn;
        EnumC25993CMn enumC25993CMn2 = new EnumC25993CMn("TWIST_SPIN", 1, "twist_spin");
        A04 = enumC25993CMn2;
        EnumC25993CMn enumC25993CMn3 = new EnumC25993CMn("SPIN", 2, "spin");
        A03 = enumC25993CMn3;
        EnumC25993CMn[] enumC25993CMnArr = {enumC25993CMn, enumC25993CMn2, enumC25993CMn3};
        A01 = enumC25993CMnArr;
        A00 = AbstractC269016z.A00(enumC25993CMnArr);
    }

    public EnumC25993CMn(String str, int i, String str2) {
        this.value = str2;
    }

    public static EnumC25993CMn valueOf(String str) {
        return (EnumC25993CMn) Enum.valueOf(EnumC25993CMn.class, str);
    }

    public static EnumC25993CMn[] values() {
        return (EnumC25993CMn[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
