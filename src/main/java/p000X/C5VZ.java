package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5VZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5VZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C5VZ[] A01;
    public static final C5VZ A02;
    public static final C5VZ A03;
    public static final C5VZ A04;
    public static final C5VZ A05;
    public static final C5VZ A06;
    public static final C5VZ A07;
    public static final C5VZ A08;
    public String analyticsName;

    static {
        C5VZ c5vz = new C5VZ("CAPTURE", 0, "Capture");
        A02 = c5vz;
        C5VZ c5vz2 = new C5VZ("COLOR_CANVAS", 1, "ColorCanvas");
        A03 = c5vz2;
        C5VZ c5vz3 = new C5VZ("EDIT", 2, "Edit");
        A05 = c5vz3;
        C5VZ c5vz4 = new C5VZ("PICK", 3, "Pick");
        A07 = c5vz4;
        C5VZ c5vz5 = new C5VZ("FORWARD", 4, "Forward");
        A06 = c5vz5;
        C5VZ c5vz6 = new C5VZ("UNSPECIFIED", 5, "Unspecified");
        A08 = c5vz6;
        C5VZ c5vz7 = new C5VZ("CUSTOM_IMAGE", 6, "CustomImage");
        A04 = c5vz7;
        C5VZ[] c5vzArr = {c5vz, c5vz2, c5vz3, c5vz4, c5vz5, c5vz6, c5vz7};
        A01 = c5vzArr;
        A00 = AbstractC269016z.A00(c5vzArr);
    }

    public C5VZ(String str, int i, String str2) {
        this.analyticsName = str2;
    }

    public static C5VZ valueOf(String str) {
        return (C5VZ) Enum.valueOf(C5VZ.class, str);
    }

    public static C5VZ[] values() {
        return (C5VZ[]) A01.clone();
    }
}
