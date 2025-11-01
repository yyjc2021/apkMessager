package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CIn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25893CIn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25893CIn[] A01;
    public static final EnumC25893CIn A02;
    public static final EnumC25893CIn A03;

    static {
        EnumC25893CIn enumC25893CIn = new EnumC25893CIn("DURATION", 0);
        A02 = enumC25893CIn;
        EnumC25893CIn enumC25893CIn2 = new EnumC25893CIn("REASON", 1);
        A03 = enumC25893CIn2;
        EnumC25893CIn[] enumC25893CInArr = {enumC25893CIn, enumC25893CIn2};
        A01 = enumC25893CInArr;
        A00 = AbstractC269016z.A00(enumC25893CInArr);
    }

    public EnumC25893CIn(String str, int i) {
    }

    public static EnumC25893CIn valueOf(String str) {
        return (EnumC25893CIn) Enum.valueOf(EnumC25893CIn.class, str);
    }

    public static EnumC25893CIn[] values() {
        return (EnumC25893CIn[]) A01.clone();
    }
}
