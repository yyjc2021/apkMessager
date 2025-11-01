package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeL[] A01;
    public static final PeL A02;
    public static final PeL A03;
    public static final PeL A04;

    static {
        PeL peL = new PeL("NONE", 0);
        A03 = peL;
        PeL peL2 = new PeL("FILL_SCREEN", 1);
        A02 = peL2;
        PeL peL3 = new PeL("SQUARE_CROP", 2);
        A04 = peL3;
        PeL[] peLArr = {peL, peL2, peL3, new PeL("CLIP_TRANSFORM", 3)};
        A01 = peLArr;
        A00 = AbstractC269016z.A00(peLArr);
    }

    public PeL(String str, int i) {
    }

    public static PeL valueOf(String str) {
        return (PeL) Enum.valueOf(PeL.class, str);
    }

    public static PeL[] values() {
        return (PeL[]) A01.clone();
    }
}
