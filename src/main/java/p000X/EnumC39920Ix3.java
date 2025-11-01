package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ix3, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39920Ix3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39920Ix3[] A01;
    public static final EnumC39920Ix3 A02;
    public static final EnumC39920Ix3 A03;
    public static final EnumC39920Ix3 A04;
    public static final EnumC39920Ix3 A05;
    public final EnumC41571rt backgroundColor;
    public final EnumC41571rt textColor;

    static {
        EnumC41571rt enumC41571rt = EnumC41571rt.A29;
        EnumC41571rt enumC41571rt2 = EnumC41571rt.A20;
        EnumC39920Ix3 enumC39920Ix3 = new EnumC39920Ix3(enumC41571rt, enumC41571rt2, "DEFAULT", 0);
        A03 = enumC39920Ix3;
        EnumC39920Ix3 enumC39920Ix32 = new EnumC39920Ix3(EnumC41571rt.A2U, EnumC41571rt.A1X, "WASH", 1);
        A05 = enumC39920Ix32;
        EnumC39920Ix3 enumC39920Ix33 = new EnumC39920Ix3(EnumC41571rt.A0G, enumC41571rt2, "DEEMPHASIZED", 2);
        A02 = enumC39920Ix33;
        EnumC39920Ix3 enumC39920Ix34 = new EnumC39920Ix3(EnumC41571rt.A0X, EnumC41571rt.A1Y, "ON_DEVICE_BACKGROUND", 3);
        A04 = enumC39920Ix34;
        EnumC39920Ix3[] enumC39920Ix3Arr = {enumC39920Ix3, enumC39920Ix32, enumC39920Ix33, enumC39920Ix34};
        A01 = enumC39920Ix3Arr;
        A00 = AbstractC269016z.A00(enumC39920Ix3Arr);
    }

    public EnumC39920Ix3(EnumC41571rt enumC41571rt, EnumC41571rt enumC41571rt2, String str, int i) {
        this.backgroundColor = enumC41571rt;
        this.textColor = enumC41571rt2;
    }

    public static EnumC39920Ix3 valueOf(String str) {
        return (EnumC39920Ix3) Enum.valueOf(EnumC39920Ix3.class, str);
    }

    public static EnumC39920Ix3[] values() {
        return (EnumC39920Ix3[]) A01.clone();
    }
}
