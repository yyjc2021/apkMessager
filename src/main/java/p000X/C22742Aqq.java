package p000X;

import java.util.Arrays;

/* renamed from: X.Aqq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22742Aqq {
    public static final CK2 A02 = CK2.AUTO;
    public float[] A01 = new float[0];
    public int A00 = 0;

    public static void A00(C22742Aqq c22742Aqq, int i) {
        int i2 = c22742Aqq.A00 + i;
        float[] fArr = c22742Aqq.A01;
        int length = fArr.length;
        if (i2 > length) {
            int i3 = length * 2;
            if (i3 < i2) {
                i3 += i2 - i3;
            }
            c22742Aqq.A01 = Arrays.copyOf(fArr, i3);
        }
    }

    public static boolean A01(float f) {
        return Float.compare(f, Float.NaN) == 0;
    }

    public String toString() {
        String str;
        Object obj;
        String str2;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int i = 0;
        while (i < this.A00) {
            Integer[] numArrA00 = C0RG.A00(32);
            float[] fArr = this.A01;
            String str3 = "  flexBasis: ";
            switch (numArrA00[(int) fArr[i]].intValue()) {
                case 0:
                    str3 = "  flex: ";
                    sbA0k.append(str3);
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 1:
                    str3 = "  flexGrow: ";
                    sbA0k.append(str3);
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 2:
                    str3 = "  flexShrink: ";
                    sbA0k.append(str3);
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 3:
                    sbA0k.append(str3);
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 4:
                    sbA0k.append("  flexBasis: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("%\n");
                    i += 2;
                    break;
                case 6:
                    sbA0k.append("  width: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 7:
                    sbA0k.append("  width: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("%\n");
                    i += 2;
                    break;
                case 9:
                    sbA0k.append("  minWidth: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 10:
                    sbA0k.append("  minWidth: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("%\n");
                    i += 2;
                    break;
                case 11:
                    sbA0k.append("  maxWidth: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 12:
                    sbA0k.append("  maxWidth: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("%\n");
                    i += 2;
                    break;
                case 13:
                    sbA0k.append("  height: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 14:
                    sbA0k.append("  height: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("%\n");
                    i += 2;
                    break;
                case 16:
                    sbA0k.append("  minHeight: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 17:
                    sbA0k.append("  minHeight: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("%\n");
                    i += 2;
                    break;
                case 18:
                    sbA0k.append("  maxHeight: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 19:
                    sbA0k.append("  maxHeight: ");
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("%\n");
                    i += 2;
                    break;
                case 20:
                    obj = CK2.values()[(int) this.A01[i + 1]];
                    str2 = "  alignSelf: ";
                    sbA0k.append(str2);
                    sbA0k.append(obj);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 21:
                    obj = EnumC25934CKg.values()[(int) this.A01[i + 1]];
                    str2 = "  positionType: ";
                    sbA0k.append(str2);
                    sbA0k.append(obj);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 22:
                    str3 = "  aspectRatio: ";
                    sbA0k.append(str3);
                    sbA0k.append(fArr[i + 1]);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 23:
                    obj = EnumC25929CKb.values()[(int) this.A01[i + 1]];
                    str2 = "  display: ";
                    sbA0k.append(str2);
                    sbA0k.append(obj);
                    sbA0k.append("\n");
                    i += 2;
                    break;
                case 24:
                    AbstractC27811D5m.A02("  margin", sbA0k, fArr, i);
                    sbA0k.append("\n");
                    i += 3;
                    break;
                case 25:
                    AbstractC27811D5m.A02("  margin", sbA0k, fArr, i);
                    sbA0k.append("%\n");
                    i += 3;
                    break;
                case 26:
                    Integer numA00 = AbstractC27811D5m.A00((int) fArr[i + 1]);
                    sbA0k.append("  margin");
                    sbA0k.append(AbstractC27811D5m.A01(numA00));
                    sbA0k.append(": ");
                    sbA0k.append("auto\n");
                    i += 2;
                    break;
                case 27:
                    AbstractC27811D5m.A02("  position", sbA0k, fArr, i);
                    sbA0k.append("\n");
                    i += 3;
                    break;
                case 28:
                    AbstractC27811D5m.A02("  position", sbA0k, fArr, i);
                    sbA0k.append("%\n");
                    i += 3;
                    break;
                case 29:
                    str = "  hasMeasureFunction: true\n";
                    sbA0k.append(str);
                    i++;
                    break;
                case 30:
                    str = "  hasBaselineFunction: true\n";
                    sbA0k.append(str);
                    i++;
                    break;
                case 31:
                    str = "  enableTextRounding: true\n";
                    sbA0k.append(str);
                    i++;
                    break;
            }
        }
        return sbA0k.length() > 0 ? AbstractC10760Rg.A0k("{\n", sbA0k.toString(), "}") : "";
    }
}
