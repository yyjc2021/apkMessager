package p000X;

/* renamed from: X.NNs */
/* loaded from: classes9.dex */
public abstract class AbstractC48727NNs {
    public static String A00(int i, int i2, String str) {
        Object[] objArrA1Z;
        String str2;
        if (i < 0) {
            objArrA1Z = AnonymousClass001.A1a(str, i);
            str2 = "%s (%s) must not be negative";
        } else {
            if (i2 < 0) {
                throw AbstractC10760Rg.A03("negative size: ", i2);
            }
            objArrA1Z = AbstractC44815L6u.A1Z(str, i, i2);
            str2 = "%s (%s) must not be greater than size (%s)";
        }
        return AbstractC47431Mi1.A00(str2, objArrA1Z);
    }

    public static void A01(int i, int i2) {
        Object[] objArrA1a;
        String str;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                objArrA1a = AnonymousClass001.A1a("index", i);
                str = "%s (%s) must not be negative";
            } else {
                if (i2 < 0) {
                    throw AbstractC10760Rg.A03("negative size: ", i2);
                }
                objArrA1a = AbstractC44815L6u.A1Z("index", i, i2);
                str = "%s (%s) must be less than size (%s)";
            }
            throw new IndexOutOfBoundsException(AbstractC47431Mi1.A00(str, objArrA1a));
        }
    }

    public static void A02(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(A00(i, i2, "index"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(int i, int i2, int i3) {
        String strA00;
        if (i < 0) {
            strA00 = A00(i, i3, "start index");
        } else {
            if (i2 >= i && i2 <= i3) {
                return;
            }
            if (i <= i3) {
                strA00 = (i2 < 0 || i2 > i3) ? A00(i2, i3, "end index") : AbstractC47431Mi1.A00("end index (%s) must not be less than start index (%s)", AbstractC44813L6s.A1b(i2, i));
            }
        }
        throw new IndexOutOfBoundsException(strA00);
    }

    public static void A04(Object obj, Object obj2) {
        if (obj == null) {
            throw AnonymousClass001.A0R((String) obj2);
        }
    }
}
