package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32447FKp {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32447FKp[] A01;
    public static final EnumC32447FKp A02;
    public static final EnumC32447FKp A03;
    public static final EnumC32447FKp A04;
    public static final EnumC32447FKp A05;

    static {
        EnumC32447FKp enumC32447FKp = new EnumC32447FKp("ERROR_SERVER", 0);
        A03 = enumC32447FKp;
        EnumC32447FKp enumC32447FKp2 = new EnumC32447FKp("ERROR_THREAD_FULL", 1);
        A04 = enumC32447FKp2;
        EnumC32447FKp enumC32447FKp3 = new EnumC32447FKp("ERROR_CONNECTION", 2);
        A02 = enumC32447FKp3;
        EnumC32447FKp enumC32447FKp4 = new EnumC32447FKp("SUCCESS", 3);
        A05 = enumC32447FKp4;
        EnumC32447FKp[] enumC32447FKpArr = {enumC32447FKp, enumC32447FKp2, enumC32447FKp3, enumC32447FKp4};
        A01 = enumC32447FKpArr;
        A00 = AbstractC269016z.A00(enumC32447FKpArr);
    }

    public EnumC32447FKp(String str, int i) {
    }

    public static EnumC32447FKp valueOf(String str) {
        return (EnumC32447FKp) Enum.valueOf(EnumC32447FKp.class, str);
    }

    public static EnumC32447FKp[] values() {
        return (EnumC32447FKp[]) A01.clone();
    }
}
