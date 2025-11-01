package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuT, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39760IuT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39760IuT[] A01;
    public static final EnumC39760IuT A02;
    public static final EnumC39760IuT A03;
    public static final EnumC39760IuT A04;

    static {
        EnumC39760IuT enumC39760IuT = new EnumC39760IuT("ACCEPTED", 0);
        A02 = enumC39760IuT;
        EnumC39760IuT enumC39760IuT2 = new EnumC39760IuT("DECLINED", 1);
        A04 = enumC39760IuT2;
        EnumC39760IuT enumC39760IuT3 = new EnumC39760IuT("CANCELLED", 2);
        A03 = enumC39760IuT3;
        EnumC39760IuT[] enumC39760IuTArr = {enumC39760IuT, enumC39760IuT2, enumC39760IuT3};
        A01 = enumC39760IuTArr;
        A00 = AbstractC269016z.A00(enumC39760IuTArr);
    }

    public EnumC39760IuT(String str, int i) {
    }

    public static EnumC39760IuT valueOf(String str) {
        return (EnumC39760IuT) Enum.valueOf(EnumC39760IuT.class, str);
    }

    public static EnumC39760IuT[] values() {
        return (EnumC39760IuT[]) A01.clone();
    }
}
