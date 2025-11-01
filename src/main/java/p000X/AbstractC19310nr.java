package p000X;

/* renamed from: X.0nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC19310nr {
    public static String A00;
    public static final C19300nq A01 = new C19300nq();

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00() {
        String str;
        C19300nq c19300nq = A01;
        if (A00 == null) {
            synchronized (c19300nq) {
                str = A00;
                if (str == null) {
                    String string = Long.toString(System.currentTimeMillis());
                    C24750yX.A0C(string);
                    A00 = AbstractC10760Rg.A0b(string, C14050cv.A00(), '-');
                    str = A00;
                    if (str == null) {
                        C24750yX.A08();
                        throw C0RU.createAndThrow();
                    }
                }
            }
        } else {
            str = A00;
            if (str == null) {
            }
        }
        return str;
    }
}
