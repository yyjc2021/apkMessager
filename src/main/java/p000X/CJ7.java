package p000X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CJ7 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CJ7[] A01;

    @Deprecated(message = "Please use MdsSingleLineTextInput in jcf/mds/litho/components instead")
    public static final CJ7 A02;
    public static final CJ7 A03;

    static {
        CJ7 cj7 = new CJ7("BORDERED", 0);
        A02 = cj7;
        CJ7 cj72 = new CJ7("TRANSPARENT", 1);
        A03 = cj72;
        CJ7[] cj7Arr = {cj7, cj72};
        A01 = cj7Arr;
        A00 = AbstractC269016z.A00(cj7Arr);
    }

    public CJ7(String str, int i) {
    }

    public static CJ7 valueOf(String str) {
        return (CJ7) Enum.valueOf(CJ7.class, str);
    }

    public static CJ7[] values() {
        return (CJ7[]) A01.clone();
    }
}
