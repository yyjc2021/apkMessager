package p000X;

/* renamed from: X.CcS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26376CcS {
    public static final EnumC25999CMt A00(String str) {
        if (str != null) {
            for (EnumC25999CMt enumC25999CMt : EnumC25999CMt.values()) {
                String strName = enumC25999CMt.name();
                if (strName != null && strName.equalsIgnoreCase(str)) {
                    return enumC25999CMt;
                }
            }
        }
        return null;
    }
}
