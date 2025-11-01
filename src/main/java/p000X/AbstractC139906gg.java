package p000X;

/* renamed from: X.6gg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC139906gg {
    public static int A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            default:
                return -1;
        }
    }

    public static final EnumC142696ls A01(Integer num) {
        int iIntValue = num.intValue();
        return iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? EnumC142696ls.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : EnumC142696ls.VERIFIED_FOOTER : EnumC142696ls.DEFAULT : EnumC142696ls.NOT_VERIFIED;
    }
}
