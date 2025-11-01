package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32450FKs {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32450FKs[] A01;
    public static final EnumC32450FKs A02;
    public static final EnumC32450FKs A03;
    public static final EnumC32450FKs A04;
    public static final EnumC32450FKs A05;

    static {
        EnumC32450FKs enumC32450FKs = new EnumC32450FKs("NOT_PRELOADED", 0);
        A02 = enumC32450FKs;
        EnumC32450FKs enumC32450FKs2 = new EnumC32450FKs("PRELOADED", 1);
        A03 = enumC32450FKs2;
        EnumC32450FKs enumC32450FKs3 = new EnumC32450FKs("PRERENDERED", 2);
        A04 = enumC32450FKs3;
        EnumC32450FKs enumC32450FKs4 = new EnumC32450FKs("REUSED", 3);
        A05 = enumC32450FKs4;
        EnumC32450FKs[] enumC32450FKsArr = {enumC32450FKs, enumC32450FKs2, enumC32450FKs3, enumC32450FKs4};
        A01 = enumC32450FKsArr;
        A00 = AbstractC269016z.A00(enumC32450FKsArr);
    }

    public EnumC32450FKs(String str, int i) {
    }

    public static EnumC32450FKs valueOf(String str) {
        return (EnumC32450FKs) Enum.valueOf(EnumC32450FKs.class, str);
    }

    public static EnumC32450FKs[] values() {
        return (EnumC32450FKs[]) A01.clone();
    }
}
