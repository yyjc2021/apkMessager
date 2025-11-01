package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pen, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52182Pen {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52182Pen[] A01;
    public static final EnumC52182Pen A02;
    public static final EnumC52182Pen A03;
    public static final EnumC52182Pen A04;
    public static final EnumC52182Pen A05;
    public static final EnumC52182Pen A06;
    public static final EnumC52182Pen A07;
    public static final EnumC52182Pen A08;
    public static final EnumC52182Pen A09;

    static {
        EnumC52182Pen enumC52182Pen = new EnumC52182Pen("DEBUG_OVERLAY", 0);
        A02 = enumC52182Pen;
        EnumC52182Pen enumC52182Pen2 = new EnumC52182Pen("FEATURES", 1);
        A03 = enumC52182Pen2;
        EnumC52182Pen enumC52182Pen3 = new EnumC52182Pen("GATEKEEPER", 2);
        A04 = enumC52182Pen3;
        EnumC52182Pen enumC52182Pen4 = new EnumC52182Pen("MOBILECONFIG", 3);
        A07 = enumC52182Pen4;
        EnumC52182Pen enumC52182Pen5 = new EnumC52182Pen("MIG_PLAYGROUND", 4);
        A06 = enumC52182Pen5;
        EnumC52182Pen enumC52182Pen6 = new EnumC52182Pen("SANDBOX", 5);
        A08 = enumC52182Pen6;
        EnumC52182Pen enumC52182Pen7 = new EnumC52182Pen("SEARCH_EXAMPLES", 6);
        A09 = enumC52182Pen7;
        EnumC52182Pen enumC52182Pen8 = new EnumC52182Pen("MDS_COMPOSE_PLAYGROUND", 7);
        A05 = enumC52182Pen8;
        EnumC52182Pen[] enumC52182PenArr = {enumC52182Pen, enumC52182Pen2, enumC52182Pen3, enumC52182Pen4, enumC52182Pen5, enumC52182Pen6, enumC52182Pen7, enumC52182Pen8};
        A01 = enumC52182PenArr;
        A00 = AbstractC269016z.A00(enumC52182PenArr);
    }

    public EnumC52182Pen(String str, int i) {
    }

    public static EnumC52182Pen valueOf(String str) {
        return (EnumC52182Pen) Enum.valueOf(EnumC52182Pen.class, str);
    }

    public static EnumC52182Pen[] values() {
        return (EnumC52182Pen[]) A01.clone();
    }
}
