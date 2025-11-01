package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MFp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46562MFp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46562MFp[] A01;
    public static final EnumC46562MFp A02;
    public static final EnumC46562MFp A03;

    static {
        EnumC46562MFp enumC46562MFp = new EnumC46562MFp("CHAT_D", 0);
        A02 = enumC46562MFp;
        EnumC46562MFp enumC46562MFp2 = new EnumC46562MFp("DGW", 1);
        A03 = enumC46562MFp2;
        EnumC46562MFp[] enumC46562MFpArr = {enumC46562MFp, enumC46562MFp2};
        A01 = enumC46562MFpArr;
        A00 = AbstractC269016z.A00(enumC46562MFpArr);
    }

    public EnumC46562MFp(String str, int i) {
    }

    public static EnumC46562MFp valueOf(String str) {
        return (EnumC46562MFp) Enum.valueOf(EnumC46562MFp.class, str);
    }

    public static EnumC46562MFp[] values() {
        return (EnumC46562MFp[]) A01.clone();
    }
}
