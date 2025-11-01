package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FLJ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FLJ[] A01;
    public static final FLJ A02;
    public static final FLJ A03;
    public final String value;

    static {
        FLJ flj = new FLJ("LIKED_POSTS", 0, "liked");
        A02 = flj;
        FLJ flj2 = new FLJ("SAVED_POST", 1, "saved");
        A03 = flj2;
        FLJ[] fljArr = {flj, flj2};
        A01 = fljArr;
        A00 = AbstractC269016z.A00(fljArr);
    }

    public FLJ(String str, int i, String str2) {
        this.value = str2;
    }

    public static FLJ valueOf(String str) {
        return (FLJ) Enum.valueOf(FLJ.class, str);
    }

    public static FLJ[] values() {
        return (FLJ[]) A01.clone();
    }
}
