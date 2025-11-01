package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class PfL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ PfL[] A01;
    public static final PfL A02;
    public static final PfL A03;
    public static final PfL A04;
    public static final PfL A05;
    public final boolean required;

    static {
        PfL pfL = new PfL("ON_INITIAL_MEDIA_DISPLAYED", 0, true);
        A02 = pfL;
        PfL pfL2 = new PfL("PHOTO_STICKERS_DRAWN", 1, false);
        A03 = pfL2;
        PfL pfL3 = new PfL("POST_CAPTURE_BOTTOM_BAR_DRAWN", 2, true);
        A04 = pfL3;
        PfL pfL4 = new PfL("POST_CAPTURE_RENDER_MEDIA_END", 3, true);
        A05 = pfL4;
        PfL[] pfLArr = {pfL, pfL2, pfL3, pfL4, new PfL("POST_CAPTURE_TOP_BAR_DRAWN", 4, true)};
        A01 = pfLArr;
        A00 = AbstractC269016z.A00(pfLArr);
    }

    public PfL(String str, int i, boolean z) {
        this.required = z;
    }

    public static PfL valueOf(String str) {
        return (PfL) Enum.valueOf(PfL.class, str);
    }

    public static PfL[] values() {
        return (PfL[]) A01.clone();
    }
}
