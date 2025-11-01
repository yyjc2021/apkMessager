package p000X;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iz0, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC40034Iz0 {
    public static final /* synthetic */ EnumC40034Iz0[] A00;
    public static final EnumC40034Iz0 A01;
    public static final EnumC40034Iz0 A02;
    public static final EnumC40034Iz0 A03;
    public final String serverValue;

    static {
        EnumC40034Iz0 enumC40034Iz0A00 = A00("UNSET_OR_UNRECOGNIZED_ENUM_VALUE", 0);
        A03 = enumC40034Iz0A00;
        EnumC40034Iz0 enumC40034Iz0A002 = A00("BLUE_COMMENT", 1);
        EnumC40034Iz0 enumC40034Iz0A003 = A00("BOLD", 2);
        A01 = enumC40034Iz0A003;
        EnumC40034Iz0 enumC40034Iz0A004 = A00("CODE", 3);
        EnumC40034Iz0 enumC40034Iz0A005 = A00("COPYABLE", 4);
        EnumC40034Iz0 enumC40034Iz0A006 = A00("EXPANDABLE", 5);
        EnumC40034Iz0 enumC40034Iz0A007 = A00("EXPANDABLEBODY", 6);
        EnumC40034Iz0 enumC40034Iz0A008 = A00("EXPANDABLECONTAINER", 7);
        EnumC40034Iz0 enumC40034Iz0A009 = A00("EXPANDABLESUMMARY", 8);
        EnumC40034Iz0 enumC40034Iz0A0010 = A00("EXPANDABLETITLE", 9);
        EnumC40034Iz0 enumC40034Iz0A0011 = A00("HEADLINE1", 10);
        EnumC40034Iz0 enumC40034Iz0A0012 = A00("HEADLINE2", 11);
        EnumC40034Iz0 enumC40034Iz0A0013 = A00("HEADLINE3", 12);
        EnumC40034Iz0 enumC40034Iz0A0014 = A00("HEADLINE4", 13);
        EnumC40034Iz0 enumC40034Iz0A0015 = A00("HORIZONTALRULER", 14);
        EnumC40034Iz0 enumC40034Iz0A0016 = A00("ITALIC", 15);
        EnumC40034Iz0 enumC40034Iz0A0017 = A00("LIGHTSTRIKETHROUGH", 16);
        EnumC40034Iz0 enumC40034Iz0A0018 = A00("LINEBREAK", 17);
        EnumC40034Iz0 enumC40034Iz0A0019 = A00("LISTITEM", 18);
        EnumC40034Iz0 enumC40034Iz0A0020 = A00("MEDIUM_WEIGHT", 19);
        EnumC40034Iz0 enumC40034Iz0A0021 = A00("NONE", 20);
        A02 = enumC40034Iz0A0021;
        EnumC40034Iz0 enumC40034Iz0A0022 = A00("ORDEREDLIST", 21);
        EnumC40034Iz0 enumC40034Iz0A0023 = A00("PARAGRAPH", 22);
        EnumC40034Iz0 enumC40034Iz0A0024 = A00("PRE", 23);
        EnumC40034Iz0 enumC40034Iz0A0025 = A00("QUOTE", 24);
        EnumC40034Iz0 enumC40034Iz0A0026 = A00("SELECTION_ANCHOR", 25);
        EnumC40034Iz0 enumC40034Iz0A0027 = A00("SELECTION_FOCUS", 26);
        EnumC40034Iz0[] enumC40034Iz0Arr = new EnumC40034Iz0[37];
        System.arraycopy(new EnumC40034Iz0[]{A00("SEMIBOLD", 27), A00("SPOILER", 28), A00("STRIKETHROUGH", 29), A00("SUBSCRIPT", 30), A00("SUPERSCRIPT", 31), A00("TABLE", 32), A00("TABLEDATA", 33), A00("TABLEROW", 34), A00("UNDERLINE", 35), A00("UNORDEREDLIST", 36)}, C18O.A1X(new EnumC40034Iz0[]{enumC40034Iz0A00, enumC40034Iz0A002, enumC40034Iz0A003, enumC40034Iz0A004, enumC40034Iz0A005, enumC40034Iz0A006, enumC40034Iz0A007, enumC40034Iz0A008, enumC40034Iz0A009, enumC40034Iz0A0010, enumC40034Iz0A0011, enumC40034Iz0A0012, enumC40034Iz0A0013, enumC40034Iz0A0014, enumC40034Iz0A0015, enumC40034Iz0A0016, enumC40034Iz0A0017, enumC40034Iz0A0018, enumC40034Iz0A0019, enumC40034Iz0A0020, enumC40034Iz0A0021, enumC40034Iz0A0022, enumC40034Iz0A0023, enumC40034Iz0A0024, enumC40034Iz0A0025, enumC40034Iz0A0026, enumC40034Iz0A0027}, enumC40034Iz0Arr) ? 1 : 0, enumC40034Iz0Arr, 27, 10);
        A00 = enumC40034Iz0Arr;
    }

    public EnumC40034Iz0(String str, int i, String str2) {
        this.serverValue = str2;
    }

    public static EnumC40034Iz0 A00(String str, int i) {
        return new EnumC40034Iz0(str, i, str);
    }

    public static EnumC40034Iz0 valueOf(String str) {
        return (EnumC40034Iz0) Enum.valueOf(EnumC40034Iz0.class, str);
    }

    public static EnumC40034Iz0[] values() {
        return (EnumC40034Iz0[]) A00.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
