package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PeR {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PeR[] A01;
    public static final PeR A02;
    public static final PeR A03;
    public static final PeR A04;
    public static final PeR A05;

    static {
        PeR peR = new PeR("NONE", 0);
        A04 = peR;
        PeR peR2 = new PeR("STORIES_ARCHIVE_MEMORIES", 1);
        A05 = peR2;
        PeR peR3 = new PeR("FEED_MEMORIES", 2);
        A02 = peR3;
        PeR peR4 = new PeR("FEED_POST", 3);
        A03 = peR4;
        PeR[] peRArr = {peR, peR2, peR3, peR4, new PeR("ACTIVE_STORIES", 4)};
        A01 = peRArr;
        A00 = AbstractC269016z.A00(peRArr);
    }

    public PeR(String str, int i) {
    }

    public static PeR valueOf(String str) {
        return (PeR) Enum.valueOf(PeR.class, str);
    }

    public static PeR[] values() {
        return (PeR[]) A01.clone();
    }
}
