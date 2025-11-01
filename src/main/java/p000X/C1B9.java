package p000X;

/* renamed from: X.1B9, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C1B9 {
    public static String A00(int i) {
        switch (i) {
            case 0:
                return "NULL_VALUE";
            case 1:
                return "SESSIONLESS";
            case 2:
                return "SESSIONBASED";
            case 3:
                return "PAGEID";
            case 4:
                return "ADMINID";
            case 5:
            default:
                throw C18O.A0T("%d is not a MobileConfigUnitType", AnonymousClass001.A1Z(i));
            case 6:
                return "GROUP";
            case 7:
                return "FAMILY_DEVICE_ID";
            case 8:
                return "FRLID";
        }
    }
}
