package p000X;

import java.util.Set;

/* renamed from: X.7zJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C171407zJ {
    public static final String A01;
    public volatile Set A00;

    static {
        char[] chars = Character.toChars(127880);
        C24750yX.A0C(chars);
        A01 = new String(chars);
    }

    public final boolean A00(String str) {
        if (str == null || AbstractC18130li.A0Q(str)) {
            return false;
        }
        if (this.A00 == null) {
            this.A00 = AbstractC171487zR.A00(AbstractC184718mT.A00);
        }
        Set set = this.A00;
        if (set != null) {
            return set.contains(str);
        }
        throw AnonymousClass001.A0O();
    }
}
