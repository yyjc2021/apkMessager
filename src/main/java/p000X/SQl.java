package p000X;

import com.github.mikephil.charting.data.Entry;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class SQl extends AbstractC59358Tmu {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public List A04;

    public static Entry A00(SQl sQl, int i) {
        return (Entry) sQl.A04.get(i);
    }

    @Override // p000X.InterfaceC60133U9x
    public ArrayList AmR(float f) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        List list = this.A04;
        int iA05 = AnonymousClass001.A05(list);
        int i = 0;
        while (true) {
            if (i > iA05) {
                break;
            }
            int i2 = (iA05 + i) / 2;
            Entry entry = (Entry) list.get(i2);
            if (f == entry.A00) {
                while (i2 > 0 && ((Entry) list.get(i2 - 1)).A00 == f) {
                    i2--;
                }
                int size = list.size();
                while (i2 < size) {
                    Entry entry2 = (Entry) list.get(i2);
                    if (entry2.A00 != f) {
                        break;
                    }
                    arrayListA0t.add(entry2);
                    i2++;
                }
            } else if (f > entry.A00) {
                i = i2 + 1;
            } else {
                iA05 = i2 - 1;
            }
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC60133U9x
    public Entry AmV(Integer num, float f, float f2) {
        int i;
        Entry entry;
        List list = this.A04;
        if (list == null || list.isEmpty()) {
            return null;
        }
        int iA05 = AnonymousClass001.A05(list);
        int i2 = 0;
        while (i2 < iA05) {
            int i3 = (i2 + iA05) / 2;
            float f3 = ((Entry) list.get(i3)).A00 - f;
            float f4 = ((Entry) list.get(i3 + 1)).A00 - f;
            float fAbs = Math.abs(f3);
            float fAbs2 = Math.abs(f4);
            if (fAbs2 >= fAbs) {
                if (fAbs >= fAbs2) {
                    double d = f3;
                    if (d < 0.0d) {
                        if (d < 0.0d) {
                        }
                    }
                }
                iA05 = i3;
            }
            i2 = i3 + 1;
        }
        if (iA05 == -1) {
            return null;
        }
        float f5 = ((Entry) list.get(iA05)).A00;
        if (num == C0RG.A00) {
            if (f5 < f && iA05 < AnonymousClass001.A05(list)) {
                iA05++;
            }
        } else if (num == C0RG.A01 && f5 > f && iA05 > 0) {
            iA05--;
        }
        if (!Float.isNaN(f2)) {
            while (iA05 > 0) {
                int i4 = iA05 - 1;
                if (((Entry) list.get(i4)).A00 != f5) {
                    break;
                }
                iA05 = i4;
            }
            float f6 = ((Entry) list.get(iA05)).A01;
            loop2: while (true) {
                i = iA05;
                do {
                    iA05++;
                    if (iA05 >= list.size()) {
                        break loop2;
                    }
                    entry = (Entry) list.get(iA05);
                    if (entry.A00 != f5) {
                        break loop2;
                    }
                } while (AbstractC165607oQ.A01(entry.A01, f2) >= AbstractC165607oQ.A01(f6, f2));
                f6 = f2;
            }
            iA05 = i;
        }
        if (iA05 > -1) {
            return A00(this, iA05);
        }
        return null;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        String str = super.A03;
        if (str == null) {
            str = "";
        }
        stringBuffer2.append(AbstractC10760Rg.A0J(this.A04.size(), "DataSet, label: ", str, ", entries: ", "\n"));
        stringBuffer.append(stringBuffer2.toString());
        int i = 0;
        while (true) {
            List list = this.A04;
            if (i >= list.size()) {
                return stringBuffer.toString();
            }
            stringBuffer.append(AbstractC10760Rg.A0Z(list.get(i).toString(), " "));
            i++;
        }
    }
}
