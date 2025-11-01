package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CIU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CIU[] A01;
    public static final CIU A02;

    static {
        CIU ciu = new CIU();
        A02 = ciu;
        CIU[] ciuArr = {ciu};
        A01 = ciuArr;
        A00 = AbstractC269016z.A00(ciuArr);
    }

    public static CIU valueOf(String str) {
        return (CIU) Enum.valueOf(CIU.class, str);
    }

    public static CIU[] values() {
        return (CIU[]) A01.clone();
    }
}
