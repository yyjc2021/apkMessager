package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.MHc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class EnumC46594MHc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC46594MHc[] A01;
    public static final EnumC46594MHc A02;
    public static final EnumC46594MHc A03;
    public static final EnumC46594MHc A04;
    public static final EnumC46594MHc A05;
    public static final EnumC46594MHc A06;
    public static final EnumC46594MHc A07;
    public static final EnumC46594MHc A08;
    public final int color;

    static {
        EnumC46594MHc enumC46594MHc = new EnumC46594MHc("CUSTOM", 0, -65536);
        A02 = enumC46594MHc;
        EnumC46594MHc enumC46594MHc2 = new EnumC46594MHc("FBUI", 1, -16776961);
        A03 = enumC46594MHc2;
        EnumC46594MHc enumC46594MHc3 = new EnumC46594MHc("FIG", 2, -256);
        A05 = enumC46594MHc3;
        EnumC46594MHc enumC46594MHc4 = new EnumC46594MHc("FDS", 3, -16711936);
        A04 = enumC46594MHc4;
        EnumC46594MHc enumC46594MHc5 = new EnumC46594MHc("GEO", 4, -65281);
        A06 = enumC46594MHc5;
        EnumC46594MHc enumC46594MHc6 = new EnumC46594MHc("IGDS", 5, -16711681);
        A07 = enumC46594MHc6;
        EnumC46594MHc enumC46594MHc7 = new EnumC46594MHc("MDS", 6, -12200360);
        A08 = enumC46594MHc7;
        EnumC46594MHc[] enumC46594MHcArr = {enumC46594MHc, enumC46594MHc2, enumC46594MHc3, enumC46594MHc4, enumC46594MHc5, enumC46594MHc6, enumC46594MHc7};
        A01 = enumC46594MHcArr;
        A00 = AbstractC269016z.A00(enumC46594MHcArr);
    }

    public EnumC46594MHc(String str, int i, int i2) {
        this.color = i2;
    }

    public static EnumC46594MHc valueOf(String str) {
        return (EnumC46594MHc) Enum.valueOf(EnumC46594MHc.class, str);
    }

    public static EnumC46594MHc[] values() {
        return (EnumC46594MHc[]) A01.clone();
    }
}
