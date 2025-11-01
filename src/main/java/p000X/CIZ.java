package p000X;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CIZ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CIZ[] A01;

    @SerializedName("PIP")
    public static final CIZ A02;

    static {
        CIZ ciz = new CIZ("PIP", 0);
        A02 = ciz;
        CIZ[] cizArr = {ciz, new CIZ("RESET", 1)};
        A01 = cizArr;
        A00 = AbstractC269016z.A00(cizArr);
    }

    public CIZ(String str, int i) {
    }

    public static CIZ valueOf(String str) {
        return (CIZ) Enum.valueOf(CIZ.class, str);
    }

    public static CIZ[] values() {
        return (CIZ[]) A01.clone();
    }
}
