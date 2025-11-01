package p000X;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Qm5 {
    public String[] A00;

    public Qm5(QQW qqw) {
        List list = qqw.A00;
        this.A00 = C18N.A1b(list, list.size());
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static QQW A00(Qm5 qm5) {
        QQW qqw = new QQW();
        Collections.addAll(qqw.A00, qm5.A00);
        return qqw;
    }

    public static Qm5 A01(String... strArr) {
        String[] strArr2 = (String[]) strArr.clone();
        int i = 0;
        while (true) {
            int length = strArr2.length;
            if (i >= length) {
                for (int i2 = 0; i2 < length; i2 += 2) {
                    String str = strArr2[i2];
                    String str2 = strArr2[i2 + 1];
                    A02(str);
                    A03(str2, str);
                }
                Qm5 qm5 = new Qm5();
                qm5.A00 = strArr2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return qm5;
            }
            String str3 = strArr2[i];
            if (str3 == null) {
                throw AnonymousClass001.A0L("Headers cannot be null");
            }
            strArr2[i] = str3.trim();
            i++;
        }
    }

    public static void A02(String str) {
        if (str == null) {
            throw AnonymousClass001.A0R("name == null");
        }
        if (str.isEmpty()) {
            throw AnonymousClass001.A0L("name is empty");
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= ' ' || cCharAt >= '\u007f') {
                throw AnonymousClass001.A0L(AbstractC50865Og0.A0v("Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(cCharAt), Integer.valueOf(i), str}));
            }
        }
    }

    public static void A03(String str, String str2) {
        if (str == null) {
            throw AnonymousClass001.A0R(AbstractC10760Rg.A0k("value for name ", str2, " == null"));
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31) {
                if (cCharAt != '\t') {
                    throw AnonymousClass001.A0L(AbstractC50865Og0.A0v("Unexpected char %#04x at %d in %s value: %s", new Object[]{Integer.valueOf(cCharAt), Integer.valueOf(i), str2, str}));
                }
            } else {
                if (cCharAt >= '\u007f') {
                    throw AnonymousClass001.A0L(AbstractC50865Og0.A0v("Unexpected char %#04x at %d in %s value: %s", new Object[]{Integer.valueOf(cCharAt), Integer.valueOf(i), str2, str}));
                }
            }
        }
    }

    public String A04(String str) {
        String[] strArr = this.A00;
        int length = strArr.length;
        do {
            length -= 2;
            if (length < 0) {
                return null;
            }
        } while (!str.equalsIgnoreCase(strArr[length]));
        return strArr[length + 1];
    }

    public boolean equals(Object obj) {
        return (obj instanceof Qm5) && Arrays.equals(((Qm5) obj).A00, this.A00);
    }

    public int hashCode() {
        return Arrays.hashCode(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String[] strArr = this.A00;
        int length = strArr.length / 2;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            sbA0k.append(strArr[i2]);
            sbA0k.append(": ");
            sbA0k.append(strArr[i2 + 1]);
            sbA0k.append("\n");
        }
        return sbA0k.toString();
    }
}
