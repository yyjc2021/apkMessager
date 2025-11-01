package p000X;

import java.util.Arrays;

/* renamed from: X.Aqo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22740Aqo {
    public static final EnumC25952CKy A04 = EnumC25952CKy.ROW;
    public static final CLD A05 = CLD.FLEX_START;
    public static final CKF A02 = CKF.STRETCH;
    public static final EnumC25910CJi A03 = EnumC25910CJi.STRETCH;
    public static final EnumC25937CKj A06 = EnumC25937CKj.NO_WRAP;
    public float[] A01 = new float[0];
    public int A00 = 0;

    public static void A00(C22740Aqo c22740Aqo, int i) {
        int i2 = c22740Aqo.A00 + i;
        float[] fArr = c22740Aqo.A01;
        int length = fArr.length;
        if (i2 > length) {
            int i3 = length * 2;
            if (i3 < i2) {
                i3 += i2 - i3;
            }
            c22740Aqo.A01 = Arrays.copyOf(fArr, i3);
        }
    }

    public String toString() {
        Object obj;
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        while (i < this.A00) {
            Integer[] numArrA00 = C0RG.A00(11);
            float[] fArr = this.A01;
            switch (numArrA00[(int) fArr[i]].intValue()) {
                case 0:
                    int i2 = (int) fArr[i + 1];
                    if (i2 == 0) {
                        obj = EnumC25936CKi.INHERIT;
                    } else if (i2 == 1) {
                        obj = EnumC25936CKi.LTR;
                    } else {
                        if (i2 != 2) {
                            throw AbstractC10760Rg.A03("Unknown enum value: ", i2);
                        }
                        obj = EnumC25936CKi.RTL;
                    }
                    str = "  direction: ";
                    sbA0k.append(str);
                    sbA0k.append(obj);
                    sbA0k.append("\n");
                    i += 2;
                case 1:
                    int i3 = (int) fArr[i + 1];
                    if (i3 == 0) {
                        obj = EnumC25952CKy.ROW;
                    } else if (i3 == 1) {
                        obj = EnumC25952CKy.ROW_REVERSE;
                    } else if (i3 == 2) {
                        obj = EnumC25952CKy.COLUMN;
                    } else {
                        if (i3 != 3) {
                            throw AbstractC10760Rg.A03("Unknown enum value: ", i3);
                        }
                        obj = EnumC25952CKy.COLUMN_REVERSE;
                    }
                    str = "  flexDirection: ";
                    sbA0k.append(str);
                    sbA0k.append(obj);
                    sbA0k.append("\n");
                    i += 2;
                case 2:
                    int i4 = (int) fArr[i + 1];
                    if (i4 == 0) {
                        obj = CLD.FLEX_START;
                    } else if (i4 == 1) {
                        obj = CLD.CENTER;
                    } else if (i4 == 2) {
                        obj = CLD.FLEX_END;
                    } else if (i4 == 3) {
                        obj = CLD.SPACE_BETWEEN;
                    } else if (i4 == 4) {
                        obj = CLD.SPACE_AROUND;
                    } else {
                        if (i4 != 5) {
                            throw AbstractC10760Rg.A03("Unknown enum value: ", i4);
                        }
                        obj = CLD.SPACE_EVENLY;
                    }
                    str = "  justifyContent: ";
                    sbA0k.append(str);
                    sbA0k.append(obj);
                    sbA0k.append("\n");
                    i += 2;
                case 3:
                    obj = CKF.values()[(int) this.A01[i + 1]];
                    str = "  alignContent: ";
                    sbA0k.append(str);
                    sbA0k.append(obj);
                    sbA0k.append("\n");
                    i += 2;
                case 4:
                    obj = EnumC25910CJi.values()[(int) this.A01[i + 1]];
                    str = "  alignItems: ";
                    sbA0k.append(str);
                    sbA0k.append(obj);
                    sbA0k.append("\n");
                    i += 2;
                case 5:
                    obj = EnumC25937CKj.values()[(int) this.A01[i + 1]];
                    str = "  flexWrap: ";
                    sbA0k.append(str);
                    sbA0k.append(obj);
                    sbA0k.append("\n");
                    i += 2;
                case 6:
                    obj = EnumC25933CKf.values()[(int) this.A01[i + 1]];
                    str = "  overflow: ";
                    sbA0k.append(str);
                    sbA0k.append(obj);
                    sbA0k.append("\n");
                    i += 2;
                case 7:
                    AbstractC27811D5m.A02("  padding", sbA0k, fArr, i);
                    sbA0k.append("\n");
                    i += 3;
                case 8:
                    AbstractC27811D5m.A02("  padding", sbA0k, fArr, i);
                    sbA0k.append("%\n");
                    i += 3;
                case 9:
                    Integer numA00 = AbstractC27811D5m.A00((int) fArr[i + 1]);
                    float f = fArr[i + 2];
                    sbA0k.append("  border");
                    sbA0k.append(AbstractC27811D5m.A01(numA00));
                    sbA0k.append(": ");
                    sbA0k.append(f);
                    sbA0k.append("\n");
                    i += 3;
                case 10:
                    float f2 = fArr[i + 1];
                    sbA0k.append(" pointScalingFactor: ");
                    sbA0k.append(f2);
                    sbA0k.append("\n");
            }
        }
        return sbA0k.length() > 0 ? AbstractC10760Rg.A0k("{\n", sbA0k.toString(), "}") : "";
    }
}
