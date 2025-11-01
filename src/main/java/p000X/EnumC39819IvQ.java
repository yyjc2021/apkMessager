package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvQ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39819IvQ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39819IvQ[] A01;
    public static final EnumC39819IvQ A02;
    public static final EnumC39819IvQ A03;
    public static final EnumC39819IvQ A04;
    public static final EnumC39819IvQ A05;
    public static final EnumC39819IvQ A06;

    static {
        EnumC39819IvQ enumC39819IvQ = new EnumC39819IvQ("DEFAULT", 0);
        A02 = enumC39819IvQ;
        EnumC39819IvQ enumC39819IvQ2 = new EnumC39819IvQ("TRAVEL_DISTANCE", 1);
        A04 = enumC39819IvQ2;
        EnumC39819IvQ enumC39819IvQ3 = new EnumC39819IvQ("VELOCITY", 2);
        A06 = enumC39819IvQ3;
        EnumC39819IvQ enumC39819IvQ4 = new EnumC39819IvQ("TRAVEL_OR_VELOCITY", 3);
        A05 = enumC39819IvQ4;
        EnumC39819IvQ enumC39819IvQ5 = new EnumC39819IvQ("TRAVEL_AND_VELOCITY", 4);
        A03 = enumC39819IvQ5;
        EnumC39819IvQ[] enumC39819IvQArr = {enumC39819IvQ, enumC39819IvQ2, enumC39819IvQ3, enumC39819IvQ4, enumC39819IvQ5};
        A01 = enumC39819IvQArr;
        A00 = AbstractC269016z.A00(enumC39819IvQArr);
    }

    public EnumC39819IvQ(String str, int i) {
    }

    public static EnumC39819IvQ valueOf(String str) {
        return (EnumC39819IvQ) Enum.valueOf(EnumC39819IvQ.class, str);
    }

    public static EnumC39819IvQ[] values() {
        return (EnumC39819IvQ[]) A01.clone();
    }
}
