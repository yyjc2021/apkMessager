package p000X;

import com.facebook.common.dextricks.Constants;
import java.util.Arrays;

/* renamed from: X.6M3 */
/* loaded from: classes4.dex */
public final class C6M3 {
    public int A00;
    public final int A01;
    public final int A02;
    public final String A03;
    public final C132756Mc[] A04;

    public C6M3(String str, C132756Mc... c132756McArr) {
        String str2;
        int length = c132756McArr.length;
        if (length <= 0) {
            AbstractC116205dI.A05(false);
            throw C0RU.createAndThrow();
        }
        this.A03 = str;
        this.A04 = c132756McArr;
        this.A01 = length;
        int iA00 = AbstractC116985ea.A00(c132756McArr[0].A0b);
        this.A02 = iA00 == -1 ? AbstractC116985ea.A00(c132756McArr[0].A0X) : iA00;
        C132756Mc[] c132756McArr2 = this.A04;
        C132756Mc c132756Mc = c132756McArr2[0];
        String binaryString = c132756Mc.A0a;
        String str3 = (binaryString == null || binaryString.equals("und")) ? "" : binaryString;
        int i = c132756Mc.A0J;
        int i2 = i | Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        for (int i3 = 1; i3 < c132756McArr2.length; i3++) {
            String binaryString2 = c132756McArr2[i3].A0a;
            if (str3.equals((binaryString2 == null || binaryString2.equals("und")) ? "" : binaryString2)) {
                int i4 = c132756McArr2[i3].A0J;
                if (i2 != (i4 | Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET)) {
                    binaryString = Integer.toBinaryString(i);
                    binaryString2 = Integer.toBinaryString(i4);
                    str2 = "role flags";
                }
            } else {
                str2 = "languages";
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Different ");
            sbA0k.append(str2);
            sbA0k.append(" combined in one TrackGroup: '");
            sbA0k.append(binaryString);
            sbA0k.append("' (track 0) and '");
            sbA0k.append(binaryString2);
            sbA0k.append("' (track ");
            sbA0k.append(i3);
            AbstractC116545dq.A05("TrackGroup", "", AnonymousClass001.A0Q(")", sbA0k));
            return;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C6M3 c6m3 = (C6M3) obj;
                if (!this.A03.equals(c6m3.A03) || !Arrays.equals(this.A04, c6m3.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A00;
        if (i != 0) {
            return i;
        }
        int iA04 = AnonymousClass001.A04(this.A03, 527) + Arrays.hashCode(this.A04);
        this.A00 = iA04;
        return iA04;
    }

    public String toString() {
        return AbstractC10760Rg.A0k(this.A03, ": ", Arrays.toString(this.A04));
    }
}
