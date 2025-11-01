package p000X;

/* renamed from: X.Cg4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26579Cg4 {
    public static final EnumC25989CMj A00(String str) {
        if (str != null) {
            EnumC25989CMj enumC25989CMj = EnumC25989CMj.ELIGIBLE_FOR_PARODY_PENDING_ACKNOWLEDGEMENT;
            String string = enumC25989CMj.toString();
            if (string != null && string.equalsIgnoreCase(str)) {
                return enumC25989CMj;
            }
            EnumC25989CMj enumC25989CMj2 = EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED;
            String string2 = enumC25989CMj2.toString();
            if (string2 != null && string2.equalsIgnoreCase(str)) {
                return enumC25989CMj2;
            }
            EnumC25989CMj enumC25989CMj3 = EnumC25989CMj.NOT_ELIGIBLE_FOR_PARODY;
            String string3 = enumC25989CMj3.toString();
            if (string3 != null && string3.equalsIgnoreCase(str)) {
                return enumC25989CMj3;
            }
        }
        return null;
    }
}
