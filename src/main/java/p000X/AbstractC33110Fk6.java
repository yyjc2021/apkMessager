package p000X;

/* renamed from: X.Fk6 */
/* loaded from: classes7.dex */
public abstract class AbstractC33110Fk6 {
    public static final LL8 A00(C0X0 c0x0, String str) {
        String str2;
        C24750yX.A0I(str, c0x0);
        int iHashCode = str.hashCode();
        if (iHashCode == 1161540277) {
            if (str.equals("remove_member")) {
                str2 = "removeMemberOperation";
                return LL8.A01(c0x0, str2);
            }
            throw C18O.A0S("Unable to process Operation Type: ", str, " for AdminDialogFragment.");
        }
        if (iHashCode == 1358248696) {
            if (str.equals("add_admins_to_group")) {
                str2 = "addAdminsOperation";
                return LL8.A01(c0x0, str2);
            }
            throw C18O.A0S("Unable to process Operation Type: ", str, " for AdminDialogFragment.");
        }
        if (iHashCode == 1888614090 && str.equals("remove_admins_from_group")) {
            str2 = "removeAdminsOperation";
            return LL8.A01(c0x0, str2);
        }
        throw C18O.A0S("Unable to process Operation Type: ", str, " for AdminDialogFragment.");
    }
}
