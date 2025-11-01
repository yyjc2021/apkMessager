package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pg2 {
    public static final /* synthetic */ Pg2[] A00;
    public final PdW zzab;
    public final int zzac;
    public final Class zzad;

    static {
        PdW pdW = PdW.A05;
        Pg2 pg2A00 = A00(pdW, "DOUBLE", 0, 1);
        PdW pdW2 = PdW.A04;
        Pg2 pg2 = new Pg2(pdW2, "FLOAT", 1, 1, 1);
        PdW pdW3 = PdW.A03;
        Pg2 pg2A002 = A00(pdW3, "INT64", 2, 1);
        Pg2 pg2A003 = A00(pdW3, "UINT64", 3, 1);
        PdW pdW4 = PdW.A02;
        Pg2 pg2A004 = A00(pdW4, "INT32", 4, 1);
        Pg2 pg2A005 = A00(pdW3, "FIXED64", 5, 1);
        Pg2 pg2A006 = A00(pdW4, "FIXED32", 6, 1);
        PdW pdW5 = PdW.A06;
        Pg2 pg2A007 = A00(pdW5, "BOOL", 7, 1);
        PdW pdW6 = PdW.A07;
        Pg2 pg2A008 = A00(pdW6, "STRING", 8, 1);
        PdW pdW7 = PdW.A0A;
        Pg2 pg2A009 = A00(pdW7, "MESSAGE", 9, 1);
        PdW pdW8 = PdW.A08;
        Pg2 pg2A0010 = A00(pdW8, "BYTES", 10, 1);
        Pg2 pg2A0011 = A00(pdW4, "UINT32", 11, 1);
        PdW pdW9 = PdW.A09;
        Pg2 pg2A0012 = A00(pdW9, "ENUM", 12, 1);
        Pg2 pg2A0013 = A00(pdW4, "SFIXED32", 13, 1);
        Pg2 pg2A0014 = A00(pdW3, "SFIXED64", 14, 1);
        Pg2 pg2A0015 = A00(pdW4, "SINT32", 15, 1);
        Pg2 pg2A0016 = A00(pdW3, "SINT64", 16, 1);
        Pg2 pg2A0017 = A00(pdW7, "GROUP", 17, 1);
        Pg2 pg2A0018 = A00(pdW, "DOUBLE_LIST", 18, 2);
        Pg2 pg2A0019 = A00(pdW2, "FLOAT_LIST", 19, 2);
        Pg2 pg2A0020 = A00(pdW3, "INT64_LIST", 20, 2);
        Pg2 pg2A0021 = A00(pdW3, "UINT64_LIST", 21, 2);
        Pg2 pg2A0022 = A00(pdW4, "INT32_LIST", 22, 2);
        Pg2 pg2A0023 = A00(pdW3, "FIXED64_LIST", 23, 2);
        Pg2 pg2A0024 = A00(pdW4, "FIXED32_LIST", 24, 2);
        Pg2 pg2A0025 = A00(pdW5, "BOOL_LIST", 25, 2);
        Pg2 pg2A0026 = A00(pdW6, "STRING_LIST", 26, 2);
        Pg2[] pg2Arr = new Pg2[51];
        System.arraycopy(new Pg2[]{A00(pdW7, "MESSAGE_LIST", 27, 2), A00(pdW8, "BYTES_LIST", 28, 2), A00(pdW4, "UINT32_LIST", 29, 2), A00(pdW9, "ENUM_LIST", 30, 2), A00(pdW4, "SFIXED32_LIST", 31, 2), A00(pdW3, "SFIXED64_LIST", 32, 2), A00(pdW4, "SINT32_LIST", 33, 2), A00(pdW3, "SINT64_LIST", 34, 2), A00(pdW, "DOUBLE_LIST_PACKED", 35, 3), A00(pdW2, "FLOAT_LIST_PACKED", 36, 3), A00(pdW3, "INT64_LIST_PACKED", 37, 3), A00(pdW3, "UINT64_LIST_PACKED", 38, 3), A00(pdW4, "INT32_LIST_PACKED", 39, 3), A00(pdW3, "FIXED64_LIST_PACKED", 40, 3), A00(pdW4, "FIXED32_LIST_PACKED", 41, 3), A00(pdW5, "BOOL_LIST_PACKED", 42, 3), A00(pdW4, "UINT32_LIST_PACKED", 43, 3), A00(pdW9, "ENUM_LIST_PACKED", 44, 3), A00(pdW4, "SFIXED32_LIST_PACKED", 45, 3), A00(pdW3, "SFIXED64_LIST_PACKED", 46, 3), A00(pdW4, "SINT32_LIST_PACKED", 47, 3), A00(pdW3, "SINT64_LIST_PACKED", 48, 3), A00(pdW7, "GROUP_LIST", 49, 2), A00(PdW.A01, "MAP", 50, 4)}, C18O.A1X(new Pg2[]{pg2A00, pg2, pg2A002, pg2A003, pg2A004, pg2A005, pg2A006, pg2A007, pg2A008, pg2A009, pg2A0010, pg2A0011, pg2A0012, pg2A0013, pg2A0014, pg2A0015, pg2A0016, pg2A0017, pg2A0018, pg2A0019, pg2A0020, pg2A0021, pg2A0022, pg2A0023, pg2A0024, pg2A0025, pg2A0026}, pg2Arr) ? 1 : 0, pg2Arr, 27, 24);
        A00 = pg2Arr;
        for (int i = 0; i < values().length; i++) {
        }
    }

    public Pg2(PdW pdW, String str, int i, int i2, int i3) {
        this.zzac = i2;
        this.zzab = pdW;
        int i4 = i3 - 1;
        this.zzad = (i4 == 1 || i4 == 3) ? pdW.A00() : null;
        if (i3 == 1) {
            PdW pdW2 = PdW.A01;
        }
    }

    public static Pg2 A00(PdW pdW, String str, int i, int i2) {
        return new Pg2(pdW, str, i, i, i2);
    }

    public static Pg2[] values() {
        return (Pg2[]) A00.clone();
    }
}
