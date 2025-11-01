package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MFL {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MFL[] A01;
    public static final MFL A02;

    static {
        MFL mfl = new MFL("FACEBOOK", 0);
        A02 = mfl;
        MFL[] mflArr = {mfl, new MFL("INSTAGRAM", 1)};
        A01 = mflArr;
        A00 = AbstractC269016z.A00(mflArr);
    }

    public MFL(String str, int i) {
    }

    public static MFL valueOf(String str) {
        return (MFL) Enum.valueOf(MFL.class, str);
    }

    public static MFL[] values() {
        return (MFL[]) A01.clone();
    }
}
