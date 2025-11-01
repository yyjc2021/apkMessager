package p000X;

import java.lang.reflect.Field;

/* renamed from: X.0fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C15670fi extends AbstractC15500fO {
    public static Class A00;
    public static boolean A01;
    public static final C09990Nr A03 = C09990Nr.A00("AppThreadBinderCode");
    public static final C15670fi A02 = new C15670fi("Binder", -19842, "TRANSACTION_scheduleTransaction", "android.app.servertransaction.ClientTransaction", true);

    @Override // p000X.AbstractC15500fO
    public Field A03(C17140ji c17140ji, Class cls, String str) throws SecurityException {
        Field fieldA0O = c17140ji.A0O(null, cls, str);
        if (fieldA0O == null && (str.startsWith("TRANSACTION_") || str.endsWith("_TRANSACTION") || (fieldA0O = c17140ji.A0O(null, cls, AbstractC10760Rg.A0Z("TRANSACTION_", str))) == null)) {
            return null;
        }
        return fieldA0O;
    }

    @Override // p000X.AbstractC15500fO
    public Class A02(C15620fd c15620fd, C17140ji c17140ji) throws ClassNotFoundException {
        boolean z = A01;
        Class cls = A00;
        if (z || cls != null) {
            return cls;
        }
        Class clsA0L = c17140ji.A0L("android.app.IApplicationThread$Stub");
        Class clsA0L2 = c17140ji.A0L("android.app.IApplicationThread");
        if (clsA0L == null) {
            clsA0L = clsA0L2;
            if (clsA0L2 == null) {
                C09990Nr.A02(A03, "Could not find binder key class to use.");
                clsA0L = null;
            }
        }
        A00 = clsA0L;
        A01 = true;
        return clsA0L;
    }
}
