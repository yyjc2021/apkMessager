package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuR, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39758IuR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39758IuR[] A01;
    public static final EnumC39758IuR A02;
    public static final EnumC39758IuR A03;

    static {
        EnumC39758IuR enumC39758IuR = new EnumC39758IuR("ALLOWED", 0);
        A02 = enumC39758IuR;
        EnumC39758IuR enumC39758IuR2 = new EnumC39758IuR("NOT_ALLOWED", 1);
        A03 = enumC39758IuR2;
        EnumC39758IuR[] enumC39758IuRArr = {enumC39758IuR, enumC39758IuR2};
        A01 = enumC39758IuRArr;
        A00 = AbstractC269016z.A00(enumC39758IuRArr);
    }

    public EnumC39758IuR(String str, int i) {
    }

    public static EnumC39758IuR valueOf(String str) {
        return (EnumC39758IuR) Enum.valueOf(EnumC39758IuR.class, str);
    }

    public static EnumC39758IuR[] values() {
        return (EnumC39758IuR[]) A01.clone();
    }
}
