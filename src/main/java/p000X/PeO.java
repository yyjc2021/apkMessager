package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeO[] A01;
    public static final PeO A02;
    public static final PeO A03;
    public static final PeO A04;
    public static final PeO A05;

    static {
        PeO peO = new PeO("AI_EXPANDER", 0);
        A03 = peO;
        PeO peO2 = new PeO("AI_BACKDROP", 1);
        A02 = peO2;
        PeO peO3 = new PeO("PHOTO_MOD_EDIT", 2);
        A05 = peO3;
        PeO peO4 = new PeO("IMAGINE_ANIMATE", 3);
        A04 = peO4;
        PeO[] peOArr = {peO, peO2, peO3, peO4};
        A01 = peOArr;
        A00 = AbstractC269016z.A00(peOArr);
    }

    public PeO(String str, int i) {
    }

    public static PeO valueOf(String str) {
        return (PeO) Enum.valueOf(PeO.class, str);
    }

    public static PeO[] values() {
        return (PeO[]) A01.clone();
    }
}
