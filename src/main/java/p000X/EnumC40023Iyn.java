package p000X;

/* renamed from: X.Iyn */
/* loaded from: classes8.dex */
public enum EnumC40023Iyn {
    CUSTOM,
    PORT,
    INVALID,
    MESSAGE,
    RADIO,
    CHECKBOX,
    DROPDOWN,
    TEXT,
    RATINGMATRIX,
    STARS,
    LIKERT,
    CONSTANTSUM,
    FLOWNODE,
    ICONSCALE;

    public static EnumC40023Iyn A00(C58462jc c58462jc) throws J05 {
        EnumC39966Ixn enumC39966Ixn = (EnumC39966Ixn) c58462jc.A0h(EnumC39966Ixn.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1891286049);
        if (enumC39966Ixn == null) {
            throw new J05("Unset or Unrecognized Question Class");
        }
        switch (enumC39966Ixn.ordinal()) {
            case 1:
                return CHECKBOX;
            case 2:
                return CONSTANTSUM;
            case 3:
            case 10:
            case 12:
            case 13:
            case 16:
            case 18:
            default:
                throw new J05("Unset or Unrecognized Question Class");
            case 4:
                return CUSTOM;
            case 5:
                return DROPDOWN;
            case 6:
                return FLOWNODE;
            case 7:
                return ICONSCALE;
            case 8:
                return INVALID;
            case 9:
                return LIKERT;
            case 11:
                return MESSAGE;
            case 14:
                return PORT;
            case 15:
                return RADIO;
            case 17:
                return RATINGMATRIX;
            case 19:
                return STARS;
            case 20:
                return TEXT;
        }
    }
}
