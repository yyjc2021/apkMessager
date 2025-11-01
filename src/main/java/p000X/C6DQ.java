package p000X;

import com.facebook.p116ui.emoji.model.Emoji;

/* renamed from: X.6DQ, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6DQ {
    public static final C6FP A00(String str, int i) {
        if (i != 0) {
            C56642gE c56642gE = Emoji.A02;
            int[] iArrA05 = C56642gE.A05();
            int iA06 = c56642gE.A06(iArrA05, C56642gE.A00(str, iArrA05), true);
            int[] iArrA052 = C56642gE.A05();
            if (iA06 == c56642gE.A06(iArrA052, C56642gE.A00("\u1f44d", iArrA052), true)) {
                for (int i2 = 0; i2 < iA06; i2++) {
                    try {
                        if (iArrA05[i2] == iArrA052[i2]) {
                        }
                    } finally {
                        C56642gE.A04(iArrA05);
                        C56642gE.A04(iArrA052);
                    }
                }
                C56642gE.A04(iArrA05);
                C56642gE.A04(iArrA052);
                C6FP c6fp = new C6FP();
                String str2 = "369239263222822";
                if (i != 1) {
                    if (i == 2) {
                        str2 = "369239343222814";
                    } else if (i == 3) {
                        str2 = "369239383222810";
                    }
                }
                c6fp.A03 = str2;
                return c6fp;
            }
        }
        return null;
    }
}
