package p000X;

import java.util.Set;

/* renamed from: X.7zH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C171387zH {
    public static final String A01;
    public static final String A02;
    public volatile Set A00;

    static {
        char[] chars = Character.toChars(10084);
        C24750yX.A0C(chars);
        A01 = new String(chars);
        A02 = new String(new int[]{10084, 65039}, 0, 2);
    }

    public static final boolean A00(String str) {
        if (str == null || AbstractC18130li.A0Q(str)) {
            return false;
        }
        return str.equals(A01) || str.equals(A02) || str.equals("<3") || str.equals("&lt;3");
    }

    public final boolean A01(String str) {
        if (str == null || AbstractC18130li.A0Q(str)) {
            return false;
        }
        if (this.A00 == null) {
            this.A00 = AbstractC171487zR.A00(AbstractC184708mS.A00);
        }
        Set set = this.A00;
        if (set != null) {
            return set.contains(str);
        }
        throw AnonymousClass001.A0O();
    }
}
