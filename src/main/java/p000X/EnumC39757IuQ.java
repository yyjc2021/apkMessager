package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IuQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39757IuQ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39757IuQ[] A01;
    public static final EnumC39757IuQ A02;
    public static final EnumC39757IuQ A03;

    static {
        EnumC39757IuQ enumC39757IuQ = new EnumC39757IuQ("ACTIVE", 0);
        A02 = enumC39757IuQ;
        EnumC39757IuQ enumC39757IuQ2 = new EnumC39757IuQ("TERMINATED", 1);
        A03 = enumC39757IuQ2;
        EnumC39757IuQ[] enumC39757IuQArr = {enumC39757IuQ, enumC39757IuQ2};
        A01 = enumC39757IuQArr;
        A00 = AbstractC269016z.A00(enumC39757IuQArr);
    }

    public EnumC39757IuQ(String str, int i) {
    }

    public static EnumC39757IuQ valueOf(String str) {
        return (EnumC39757IuQ) Enum.valueOf(EnumC39757IuQ.class, str);
    }

    public static EnumC39757IuQ[] values() {
        return (EnumC39757IuQ[]) A01.clone();
    }
}
