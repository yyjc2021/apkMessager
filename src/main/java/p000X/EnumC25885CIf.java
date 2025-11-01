package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25885CIf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25885CIf[] A01;
    public static final EnumC25885CIf A02;
    public static final EnumC25885CIf A03;

    static {
        EnumC25885CIf enumC25885CIf = new EnumC25885CIf("CREATE", 0);
        A02 = enumC25885CIf;
        EnumC25885CIf enumC25885CIf2 = new EnumC25885CIf("EDIT", 1);
        A03 = enumC25885CIf2;
        EnumC25885CIf[] enumC25885CIfArr = {enumC25885CIf, enumC25885CIf2};
        A01 = enumC25885CIfArr;
        A00 = AbstractC269016z.A00(enumC25885CIfArr);
    }

    public EnumC25885CIf(String str, int i) {
    }

    public static EnumC25885CIf valueOf(String str) {
        return (EnumC25885CIf) Enum.valueOf(EnumC25885CIf.class, str);
    }

    public static EnumC25885CIf[] values() {
        return (EnumC25885CIf[]) A01.clone();
    }
}
