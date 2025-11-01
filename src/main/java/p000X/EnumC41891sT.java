package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1sT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC41891sT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC41891sT[] A01;
    public static final EnumC41891sT A02;
    public static final EnumC41891sT A03;
    public static final EnumC41891sT A04;

    static {
        EnumC41891sT enumC41891sT = new EnumC41891sT("CHATD", 0);
        A02 = enumC41891sT;
        EnumC41891sT enumC41891sT2 = new EnumC41891sT("DGW", 1);
        A03 = enumC41891sT2;
        EnumC41891sT enumC41891sT3 = new EnumC41891sT("MQTT", 2);
        A04 = enumC41891sT3;
        EnumC41891sT[] enumC41891sTArr = {enumC41891sT, enumC41891sT2, enumC41891sT3};
        A01 = enumC41891sTArr;
        A00 = AbstractC269016z.A00(enumC41891sTArr);
    }

    public EnumC41891sT(String str, int i) {
    }

    public static EnumC41891sT valueOf(String str) {
        return (EnumC41891sT) Enum.valueOf(EnumC41891sT.class, str);
    }

    public static EnumC41891sT[] values() {
        return (EnumC41891sT[]) A01.clone();
    }
}
