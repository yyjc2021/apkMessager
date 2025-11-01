package p000X;

import com.facebook.user.model.Name;
import com.google.common.collect.ImmutableSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.3Mk */
/* loaded from: classes2.dex */
public final class C3Mk {
    public static final int[] A07 = {4352, 4353, 0, 4354, 0, 0, 4355, 4356, 4357, 0, 0, 0, 0, 0, 0, 0, 4358, 4359, 4360, 0, 4361, 4362, 4363, 4364, 4365, 4366, 4367, 4368, 4369, 4370};
    public final C50252Jf A02;
    public final C176578Mj A03;
    public final Set A05;
    public final C0M4 A06;
    public final StringBuilder A04 = AnonymousClass001.A0k();
    public String[] A01 = null;
    public int A00 = 4;

    public C3Mk() {
        C176578Mj c176578Mj = (C176578Mj) AbstractC272018e.A05(66401);
        C50252Jf c50252Jf = (C50252Jf) C272118f.A01(16771);
        C271818c c271818cA00 = C271818c.A00(65675);
        this.A03 = c176578Mj;
        this.A02 = c50252Jf;
        this.A06 = c271818cA00;
        this.A05 = new C0SN(0);
    }

    private ImmutableSet A00(String str, String str2, String str3) {
        C50782Lq c50782Lq;
        int i;
        C1F6 c1f6 = new C1F6();
        String[] strArr = new String[10];
        C50302Jk c50302Jk = (C50302Jk) this.A06.get();
        int i2 = 0;
        if (str != null && (i = (c50782Lq = new C50782Lq(str)).A03) != c50782Lq.A02) {
            String[] strArr2 = c50782Lq.A04;
            if (c50302Jk.A03.contains(strArr2[i].toUpperCase(c50302Jk.A05))) {
                c50782Lq.A03++;
            }
            int i3 = c50782Lq.A03;
            while (i3 < c50782Lq.A02) {
                strArr[i2] = strArr2[i3];
                i3++;
                i2++;
            }
            for (int i4 = 0; i4 < i2; i4++) {
                c1f6.A08(strArr[i4]);
            }
        }
        if (str3 != null) {
            c1f6.A08(str3);
        }
        if (str2 != null) {
            c1f6.A08(str2);
        }
        return c1f6.build();
    }

    private void A01(int i) {
        StringBuilder sb = this.A04;
        sb.setLength(0);
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 != 0) {
                sb.append('.');
            }
            sb.append(this.A01[i2]);
        }
        Set set = this.A05;
        set.add(sb.toString());
        sb.setLength(0);
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(this.A01[i3]);
        }
        set.add(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02(int i, int i2, boolean z) {
        boolean z2;
        if (i == i2) {
            A01(i2);
            return;
        }
        String[] strArr = this.A01;
        String str = strArr[i];
        for (int i3 = i; i3 < i2; i3++) {
            strArr[i] = strArr[i3];
            strArr[i3] = str;
            int i4 = i + 1;
            if (z) {
                z2 = true;
                if (i3 != i) {
                    z2 = false;
                }
            }
            A02(i4, i2, z2);
            strArr = this.A01;
            strArr[i3] = strArr[i];
            strArr[i] = str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00fa A[LOOP:4: B:107:0x00cb->B:122:0x00fa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x010a A[EDGE_INSN: B:139:0x010a->B:127:0x010a BREAK  A[LOOP:4: B:107:0x00cb->B:122:0x00fa], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A03(String str, String[] strArr, int i) {
        int length = strArr.length;
        this.A01 = strArr;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            String[] strArr2 = this.A01;
            if (i3 >= strArr2.length) {
                break;
            }
            strArr2[i3] = this.A03.A00(strArr2[i3]);
            i3++;
        }
        boolean z = false;
        if (length > this.A00) {
            z = true;
            A01(length);
            Arrays.sort(this.A01, 0, length, new C36130HFu(this, 6));
            String str2 = this.A01[0];
            for (int i4 = this.A00; i4 < length; i4++) {
                String[] strArr3 = this.A01;
                strArr3[0] = strArr3[i4];
                int i5 = this.A00;
                StringBuilder sb = this.A04;
                sb.setLength(0);
                for (int i6 = 0; i6 < i5; i6++) {
                    sb.append(this.A01[i6]);
                }
                this.A05.add(sb.toString());
            }
            this.A01[0] = str2;
            length = this.A00;
        }
        A02(0, length, !z);
        C50252Jf c50252Jf = this.A02;
        C1BN.A0B();
        int iIntValue = Integer.valueOf(i).intValue();
        int i7 = iIntValue;
        if (iIntValue == 2) {
            String str3 = C50252Jf.A05;
            String str4 = c50252Jf.A01;
            if (!str3.equals(str4) && !C50252Jf.A06.equals(str4)) {
                i7 = 3;
            }
        }
        int iValueOf = Integer.valueOf(i7);
        if (C50252Jf.A04.equals(c50252Jf.A01) && iIntValue == 1) {
            iValueOf = 3;
        }
        Iterator itA01 = C50252Jf.A00(c50252Jf, iValueOf).A01(str);
        if (itA01 != null) {
            while (itA01.hasNext()) {
                this.A05.add(this.A03.A00(AnonymousClass001.A0h(itA01)));
            }
        }
        if (i == 5) {
            int length2 = str.length();
            StringBuilder sb2 = this.A04;
            int i8 = 0;
            sb2.setLength(0);
            while (true) {
                int i9 = i8 + 1;
                int iCodePointAt = str.codePointAt(i8);
                if (iCodePointAt != 32) {
                    if (iCodePointAt < 4352) {
                        break;
                    }
                    if (iCodePointAt > 4370) {
                        if (iCodePointAt < 12593) {
                            break;
                        }
                        if (iCodePointAt <= 12622) {
                            if (iCodePointAt - 12593 >= 30 || (iCodePointAt = A07[iCodePointAt - 12593]) == 0) {
                                break;
                            }
                        } else if (iCodePointAt < 44032 || iCodePointAt > 55203) {
                            break;
                        } else {
                            iCodePointAt = ((iCodePointAt - 44032) / 588) + 4352;
                        }
                        if (i9 >= length2) {
                        }
                    }
                    sb2.appendCodePoint(iCodePointAt);
                    i2++;
                    if (i9 >= length2) {
                    }
                } else if (i9 >= length2) {
                    break;
                } else {
                    i8 = i9;
                }
            }
            if (i2 > 1) {
                this.A05.add(this.A03.A00(sb2.toString()));
            }
        }
    }

    public void A04(Name name) {
        if (name == null || name.displayName == null) {
            return;
        }
        A03(name.displayName, C18O.A1b(A00(name.A00(), name.firstName, name.lastName), 0), ((C50302Jk) this.A06.get()).A04(0));
    }

    public void A05(String str, String str2, String str3) {
        if (str != null) {
            A03(str, C18O.A1b(A00(str, str2, str3), 0), ((C50302Jk) this.A06.get()).A04(0));
        }
    }
}
