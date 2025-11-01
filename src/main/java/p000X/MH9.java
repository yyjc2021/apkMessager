package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MH9 {
    public static final C0K4 A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ MH9[] A02;
    public static final MH9 A03;
    public final String httpRepresentation;

    static {
        MH9 mh9 = new MH9("NT", 0, "nt");
        A03 = mh9;
        MH9[] mh9Arr = {mh9, new MH9("BLOKS", 1, "bloks")};
        A02 = mh9Arr;
        A01 = AbstractC269016z.A00(mh9Arr);
        A00 = AnonymousClass016.A01(OO6.A00);
    }

    public MH9(String str, int i, String str2) {
        this.httpRepresentation = str2;
    }

    public static MH9 valueOf(String str) {
        return (MH9) Enum.valueOf(MH9.class, str);
    }

    public static MH9[] values() {
        return (MH9[]) A02.clone();
    }
}
