package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CIq {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CIq[] A01;
    public static final CIq A02;
    public static final CIq A03;

    static {
        CIq cIq = new CIq("NoGoogleDriveScope", 0);
        A03 = cIq;
        CIq cIq2 = new CIq("AutoRetryOnFirstInternalError", 1);
        A02 = cIq2;
        CIq[] cIqArr = {cIq, cIq2};
        A01 = cIqArr;
        A00 = AbstractC269016z.A00(cIqArr);
    }

    public CIq(String str, int i) {
    }

    public static CIq valueOf(String str) {
        return (CIq) Enum.valueOf(CIq.class, str);
    }

    public static CIq[] values() {
        return (CIq[]) A01.clone();
    }
}
