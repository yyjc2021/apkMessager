package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: X.064, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass064 {
    public List A05;
    public List A06;
    public final ArrayList A0A = new ArrayList();
    public final ArrayList A0B = new ArrayList();
    public double[] A08 = new double[15];
    public int A00 = 0;
    public long[] A09 = new long[15];
    public int A02 = 0;
    public byte[] A07 = new byte[20];
    public int A03 = 0;
    public int A01 = -1;
    public String A04 = null;

    public synchronized List A02() {
        List listEmptyList;
        int i;
        String string;
        int i2;
        List list = this.A06;
        listEmptyList = list;
        if (list == null) {
            int i3 = this.A03;
            if (i3 == 0) {
                listEmptyList = Collections.emptyList();
            } else {
                ArrayList arrayList = new ArrayList(i3 * 2);
                int i4 = 0;
                int i5 = 0;
                int i6 = 0;
                int i7 = 0;
                while (i4 < this.A03) {
                    byte[] bArr = this.A07;
                    switch (bArr[i4]) {
                        case 1:
                            i = i5 + 1;
                            string = (String) this.A0B.get(i5);
                            continue;
                            arrayList.add((String) this.A0A.get(i4));
                            arrayList.add(string);
                            i4++;
                            i5 = i;
                        case 2:
                            i2 = i6 + 1;
                            string = Integer.toString((int) this.A09[i6]);
                            break;
                        case 3:
                            i2 = i6 + 1;
                            string = Long.toString(this.A09[i6]);
                            break;
                        case 4:
                            i = i5 + 1;
                            string = AbstractC065806v.A03((String[]) this.A0B.get(i5));
                            continue;
                            arrayList.add((String) this.A0A.get(i4));
                            arrayList.add(string);
                            i4++;
                            i5 = i;
                        case 5:
                            i = i5 + 1;
                            string = AbstractC065806v.A01((int[]) this.A0B.get(i5));
                            continue;
                            arrayList.add((String) this.A0A.get(i4));
                            arrayList.add(string);
                            i4++;
                            i5 = i;
                        case 6:
                            string = Double.toString(this.A08[i7]);
                            i = i5;
                            i7++;
                            continue;
                            arrayList.add((String) this.A0A.get(i4));
                            arrayList.add(string);
                            i4++;
                            i5 = i;
                        case 7:
                            i = i5 + 1;
                            string = AbstractC065806v.A00((double[]) this.A0B.get(i5));
                            continue;
                            arrayList.add((String) this.A0A.get(i4));
                            arrayList.add(string);
                            i4++;
                            i5 = i;
                        case 8:
                            i2 = i6 + 1;
                            string = Boolean.toString(this.A09[i6] != 0);
                            break;
                        case 9:
                            i = i5 + 1;
                            string = AbstractC065806v.A04((boolean[]) this.A0B.get(i5));
                            continue;
                            arrayList.add((String) this.A0A.get(i4));
                            arrayList.add(string);
                            i4++;
                            i5 = i;
                        case 10:
                            i = i5 + 1;
                            string = AbstractC065806v.A02((long[]) this.A0B.get(i5));
                            continue;
                            arrayList.add((String) this.A0A.get(i4));
                            arrayList.add(string);
                            i4++;
                            i5 = i;
                        default:
                            throw AnonymousClass001.A0q(AbstractC10760Rg.A0V("Unsupported type ", bArr[i4]));
                    }
                    i = i5;
                    i6 = i2;
                    arrayList.add((String) this.A0A.get(i4));
                    arrayList.add(string);
                    i4++;
                    i5 = i;
                }
                this.A06 = arrayList;
                listEmptyList = arrayList;
            }
        }
        return listEmptyList;
    }

    public static void A00(AnonymousClass064 anonymousClass064, byte b) {
        int i = anonymousClass064.A03;
        byte[] bArrCopyOf = anonymousClass064.A07;
        int length = bArrCopyOf.length;
        if (i == length) {
            bArrCopyOf = length == 0 ? new byte[20] : Arrays.copyOf(bArrCopyOf, (int) (length * 1.4d));
            anonymousClass064.A07 = bArrCopyOf;
        }
        int i2 = anonymousClass064.A03;
        anonymousClass064.A03 = i2 + 1;
        bArrCopyOf[i2] = b;
    }

    public static void A01(AnonymousClass064 anonymousClass064, long j) {
        int i = anonymousClass064.A02;
        long[] jArrCopyOf = anonymousClass064.A09;
        int length = jArrCopyOf.length;
        if (i == length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, (int) (length * 1.4d));
            anonymousClass064.A09 = jArrCopyOf;
        }
        int i2 = anonymousClass064.A02;
        anonymousClass064.A02 = i2 + 1;
        jArrCopyOf[i2] = j;
    }
}
