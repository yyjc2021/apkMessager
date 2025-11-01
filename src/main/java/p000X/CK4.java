package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CK4 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CK4[] A01;
    public static final CK4 A02;
    public static final CK4 A03;
    public static final CK4 A04;
    public static final CK4 A05;
    public static final CK4 A06;

    static {
        CK4 ck4 = new CK4("FAILED_FETCH_AVATAR_DETAIL", 0);
        A03 = ck4;
        CK4 ck42 = new CK4("FAILED_FETCH_ENVIRONMENTS", 1);
        A05 = ck42;
        CK4 ck43 = new CK4("FAILED_FETCH_POSES", 2);
        A06 = ck43;
        CK4 ck44 = new CK4("FAILED_FETCH_CURRENT_USER", 3);
        A04 = ck44;
        CK4 ck45 = new CK4("AVATAR_DELETED", 4);
        A02 = ck45;
        CK4[] ck4Arr = {ck4, ck42, ck43, ck44, ck45};
        A01 = ck4Arr;
        A00 = AbstractC269016z.A00(ck4Arr);
    }

    public CK4(String str, int i) {
    }

    public static CK4 valueOf(String str) {
        return (CK4) Enum.valueOf(CK4.class, str);
    }

    public static CK4[] values() {
        return (CK4[]) A01.clone();
    }
}
