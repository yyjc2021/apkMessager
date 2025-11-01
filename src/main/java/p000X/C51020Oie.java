package p000X;

import java.util.ArrayList;
import java.util.TreeSet;

/* renamed from: X.Oie */
/* loaded from: classes10.dex */
public final class C51020Oie {
    public C51018Oic A00;
    public final int A01;
    public final String A02;
    public final TreeSet A04 = new TreeSet();
    public final ArrayList A03 = new ArrayList();

    public C51020Oie(C51018Oic c51018Oic, String str, int i) {
        this.A01 = i;
        this.A02 = str;
        this.A00 = c51018Oic;
    }

    public C51014OiY A00(long j, long j2) {
        long jMin = j2;
        String str = this.A02;
        C51014OiY c51014OiY = new C51014OiY(null, str, j, -1L, -9223372036854775807L);
        TreeSet treeSet = this.A04;
        C51014OiY c51014OiY2 = (C51014OiY) treeSet.floor(c51014OiY);
        if (c51014OiY2 != null && c51014OiY2.A04 + c51014OiY2.A03 > j) {
            return c51014OiY2;
        }
        C116825eJ c116825eJ = (C116825eJ) treeSet.ceiling(c51014OiY);
        if (c116825eJ != null) {
            long j3 = c116825eJ.A04 - j;
            jMin = j2 == -1 ? j3 : Math.min(j3, jMin);
        }
        return new C51014OiY(null, str, j, jMin, -9223372036854775807L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x001e, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(long j, long j2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A03;
            if (i >= arrayList.size()) {
                return false;
            }
            C52485PoA c52485PoA = (C52485PoA) arrayList.get(i);
            long j3 = c52485PoA.A00;
            if (j3 != -1) {
                if (j2 != -1) {
                    long j4 = c52485PoA.A01;
                    if (j4 <= j && j + j2 <= j4 + j3) {
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (j >= c52485PoA.A01) {
                    break;
                }
                i++;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51020Oie c51020Oie = (C51020Oie) obj;
                if (this.A01 != c51020Oie.A01 || !this.A02.equals(c51020Oie.A02) || !this.A04.equals(c51020Oie.A04) || !this.A00.equals(c51020Oie.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AnonymousClass001.A04(this.A02, this.A01 * 31));
    }
}
