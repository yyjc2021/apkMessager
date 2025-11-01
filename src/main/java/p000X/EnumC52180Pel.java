package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pel, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52180Pel {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52180Pel[] A01;
    public static final EnumC52180Pel A02;
    public static final EnumC52180Pel A03;
    public static final EnumC52180Pel A04;
    public static final EnumC52180Pel A05;
    public static final EnumC52180Pel A06;
    public static final EnumC52180Pel A07;
    public static final EnumC52180Pel A08;

    static {
        EnumC52180Pel enumC52180Pel = new EnumC52180Pel("NOT_STARTED", 0);
        A05 = enumC52180Pel;
        EnumC52180Pel enumC52180Pel2 = new EnumC52180Pel("SEND_START_STREAM", 1);
        A07 = enumC52180Pel2;
        EnumC52180Pel enumC52180Pel3 = new EnumC52180Pel("TRANSFER", 2);
        A08 = enumC52180Pel3;
        EnumC52180Pel enumC52180Pel4 = new EnumC52180Pel("SEND_END_STREAM", 3);
        A06 = enumC52180Pel4;
        EnumC52180Pel enumC52180Pel5 = new EnumC52180Pel("DONE", 4);
        A03 = enumC52180Pel5;
        EnumC52180Pel enumC52180Pel6 = new EnumC52180Pel("CANCELED", 5);
        A02 = enumC52180Pel6;
        EnumC52180Pel enumC52180Pel7 = new EnumC52180Pel("FAILED", 6);
        A04 = enumC52180Pel7;
        EnumC52180Pel[] enumC52180PelArr = {enumC52180Pel, enumC52180Pel2, enumC52180Pel3, enumC52180Pel4, enumC52180Pel5, enumC52180Pel6, enumC52180Pel7};
        A01 = enumC52180PelArr;
        A00 = AbstractC269016z.A00(enumC52180PelArr);
    }

    public EnumC52180Pel(String str, int i) {
    }

    public static EnumC52180Pel valueOf(String str) {
        return (EnumC52180Pel) Enum.valueOf(EnumC52180Pel.class, str);
    }

    public static EnumC52180Pel[] values() {
        return (EnumC52180Pel[]) A01.clone();
    }
}
