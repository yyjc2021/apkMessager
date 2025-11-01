package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CL8 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CL8[] A01;
    public static final CL8 A02;
    public static final CL8 A03;
    public static final CL8 A04;
    public static final CL8 A05;
    public final int valueForMailbox;

    static {
        CL8 cl8 = new CL8("ALL_MEMBERS", 0, 0);
        A03 = cl8;
        CL8 cl82 = new CL8("ADMINS", 1, 1);
        A02 = cl82;
        CL8 cl83 = new CL8("MODERATORS", 2, 2);
        A05 = cl83;
        CL8 cl84 = new CL8("CHAT_CAPTAINS", 3, 3);
        A04 = cl84;
        CL8[] cl8Arr = {cl8, cl82, cl83, cl84};
        A01 = cl8Arr;
        A00 = AbstractC269016z.A00(cl8Arr);
    }

    public CL8(String str, int i, int i2) {
        this.valueForMailbox = i2;
    }

    public static CL8 valueOf(String str) {
        return (CL8) Enum.valueOf(CL8.class, str);
    }

    public static CL8[] values() {
        return (CL8[]) A01.clone();
    }
}
