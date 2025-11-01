package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CIT {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CIT[] A01;
    public static final CIT A02;

    static {
        CIT cit = new CIT();
        A02 = cit;
        CIT[] citArr = {cit};
        A01 = citArr;
        A00 = AbstractC269016z.A00(citArr);
    }

    public static CIT valueOf(String str) {
        return (CIT) Enum.valueOf(CIT.class, str);
    }

    public static CIT[] values() {
        return (CIT[]) A01.clone();
    }
}
