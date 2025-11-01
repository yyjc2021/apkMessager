package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CL3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ CL3[] A01;
    public static final CL3 A02;
    public static final CL3 A03;
    public static final CL3 A04;
    public static final CL3 A05;
    public final Number value;

    static {
        CL3 cl3 = new CL3(0, "MESSENGER_ENCRYPTED_BACKUP", 0);
        A05 = cl3;
        CL3 cl32 = new CL3(1, "FBLITE_ENCRYPTED_BACKUP", 1);
        A03 = cl32;
        CL3 cl33 = new CL3(2, "FBAPP_ENCRYPTED_BACKUP", 2);
        A02 = cl33;
        CL3 cl34 = new CL3(3, "IGD_ENCRYPTED_BACKUP", 3);
        A04 = cl34;
        CL3[] cl3Arr = {cl3, cl32, cl33, cl34, new CL3(4, "AR_MESSENGER_ENCRYPTED_BACKUP", 4)};
        A01 = cl3Arr;
        A00 = AbstractC269016z.A00(cl3Arr);
    }

    public CL3(Number number, String str, int i) {
        this.value = number;
    }

    public static CL3 valueOf(String str) {
        return (CL3) Enum.valueOf(CL3.class, str);
    }

    public static CL3[] values() {
        return (CL3[]) A01.clone();
    }
}
