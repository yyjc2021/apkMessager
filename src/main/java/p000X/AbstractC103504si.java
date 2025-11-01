package p000X;

import java.io.File;
import java.io.IOException;

/* renamed from: X.4si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC103504si {
    public static boolean A00;

    public static final int[] A00(String... strArr) throws Throwable {
        String strA0k;
        int length = strArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = -1;
        }
        C09U c09uA00 = C09T.A00(new File("/proc/self/task/").list());
        int i2 = 0;
        while (c09uA00.hasNext()) {
            String str = (String) c09uA00.next();
            if (length <= i2) {
                break;
            }
            try {
                if (A00) {
                    byte[] bArrA00 = C0O9.A00(AnonymousClass001.A0G(AbstractC10760Rg.A0k("/proc/self/task/", str, "/comm")));
                    C24750yX.A0C(bArrA00);
                    String str2 = new String(bArrA00, AnonymousClass062.A05);
                    int length2 = str2.length() - 1;
                    int i3 = 0;
                    boolean z = false;
                    while (i3 <= length2) {
                        int i4 = length2;
                        if (!z) {
                            i4 = i3;
                        }
                        boolean z2 = C24750yX.A00(str2.charAt(i4), 32) <= 0;
                        if (z) {
                            if (!z2) {
                                break;
                            }
                            length2--;
                        } else if (z2) {
                            i3++;
                        } else {
                            z = true;
                        }
                    }
                    strA0k = AbstractC10760Rg.A0k("(", AbstractC93754aD.A0o(length2, i3, str2), ")");
                } else {
                    byte[] bArrA002 = C0O9.A00(new File(AbstractC10760Rg.A0k("/proc/self/task/", str, "/stat")));
                    C24750yX.A0C(bArrA002);
                    String[] strArr2 = (String[]) new C03L(" ").A04(new String(bArrA002, AnonymousClass062.A05), 0).toArray(new String[0]);
                    if (strArr2.length < 2 || (strA0k = strArr2[1]) == null) {
                        strA0k = null;
                    }
                }
                if (strA0k != null) {
                    for (int i5 = 0; i5 < length; i5++) {
                        try {
                            if (iArr[i5] == -1 && strA0k.equals(strArr[i5])) {
                                if (str == null) {
                                    C24750yX.A0F(str);
                                }
                                iArr[i5] = Integer.parseInt(str);
                                i2++;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
            } catch (IOException unused2) {
            }
        }
        return iArr;
    }
}
