package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5oT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC121855oT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC121855oT[] A01;
    public static final EnumC121855oT A02;
    public static final EnumC121855oT A03;
    public final int value;

    static {
        EnumC121855oT enumC121855oT = new EnumC121855oT("DEFAULT", 0, 0);
        A02 = enumC121855oT;
        EnumC121855oT enumC121855oT2 = new EnumC121855oT("END_CARD", 1, 1);
        A03 = enumC121855oT2;
        EnumC121855oT[] enumC121855oTArr = {enumC121855oT, enumC121855oT2};
        A01 = enumC121855oTArr;
        A00 = AbstractC269016z.A00(enumC121855oTArr);
    }

    public EnumC121855oT(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC121855oT valueOf(String str) {
        return (EnumC121855oT) Enum.valueOf(EnumC121855oT.class, str);
    }

    public static EnumC121855oT[] values() {
        return (EnumC121855oT[]) A01.clone();
    }
}
