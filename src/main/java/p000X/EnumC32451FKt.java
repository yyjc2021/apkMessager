package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32451FKt {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32451FKt[] A01;
    public static final EnumC32451FKt A02;
    public static final EnumC32451FKt A03;
    public static final EnumC32451FKt A04;
    public static final EnumC32451FKt A05;

    static {
        EnumC32451FKt enumC32451FKt = new EnumC32451FKt("USER", 0);
        A05 = enumC32451FKt;
        EnumC32451FKt enumC32451FKt2 = new EnumC32451FKt("PAGE", 1);
        A03 = enumC32451FKt2;
        EnumC32451FKt enumC32451FKt3 = new EnumC32451FKt("ALTERNATE_PERSONA", 2);
        A02 = enumC32451FKt3;
        EnumC32451FKt enumC32451FKt4 = new EnumC32451FKt("SOAP", 3);
        A04 = enumC32451FKt4;
        EnumC32451FKt[] enumC32451FKtArr = {enumC32451FKt, enumC32451FKt2, enumC32451FKt3, enumC32451FKt4};
        A01 = enumC32451FKtArr;
        A00 = AbstractC269016z.A00(enumC32451FKtArr);
    }

    public EnumC32451FKt(String str, int i) {
    }

    public static EnumC32451FKt valueOf(String str) {
        return (EnumC32451FKt) Enum.valueOf(EnumC32451FKt.class, str);
    }

    public static EnumC32451FKt[] values() {
        return (EnumC32451FKt[]) A01.clone();
    }
}
