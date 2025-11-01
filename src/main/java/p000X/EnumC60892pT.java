package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2pT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC60892pT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC60892pT[] A01;
    public static final EnumC60892pT A02;
    public static final EnumC60892pT A03;
    public static final EnumC60892pT A04;

    static {
        EnumC60892pT enumC60892pT = new EnumC60892pT("LOADED", 0);
        A02 = enumC60892pT;
        EnumC60892pT enumC60892pT2 = new EnumC60892pT("LOCAL", 1);
        A03 = enumC60892pT2;
        EnumC60892pT enumC60892pT3 = new EnumC60892pT("REMOTE", 2);
        A04 = enumC60892pT3;
        EnumC60892pT[] enumC60892pTArr = {enumC60892pT, enumC60892pT2, enumC60892pT3};
        A01 = enumC60892pTArr;
        A00 = AbstractC269016z.A00(enumC60892pTArr);
    }

    public EnumC60892pT(String str, int i) {
    }

    public static EnumC60892pT valueOf(String str) {
        return (EnumC60892pT) Enum.valueOf(EnumC60892pT.class, str);
    }

    public static EnumC60892pT[] values() {
        return (EnumC60892pT[]) A01.clone();
    }
}
