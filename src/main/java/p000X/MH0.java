package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MH0 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MH0[] A01;
    public static final MH0 A02;
    public final String typeName;

    static {
        MH0 mh0 = new MH0("FACEBOOK", 0, "FACEBOOK");
        A02 = mh0;
        MH0[] mh0Arr = {mh0, new MH0("INSTAGRAM", 1, "INSTAGRAM")};
        A01 = mh0Arr;
        A00 = AbstractC269016z.A00(mh0Arr);
    }

    public MH0(String str, int i, String str2) {
        this.typeName = str2;
    }

    public static MH0 valueOf(String str) {
        return (MH0) Enum.valueOf(MH0.class, str);
    }

    public static MH0[] values() {
        return (MH0[]) A01.clone();
    }
}
