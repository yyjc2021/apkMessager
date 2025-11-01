package p000X;

import android.net.Uri;
import android.util.Pair;
import androidx.media3.common.util.Util;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6NL, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6NL {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public long A09;
    public long A0A;
    public long A0B;
    public long A0C;
    public long A0D;
    public Uri A0E;
    public C52657Pr5 A0F;
    public C52759Psu A0G;
    public String A0H;
    public String A0I;
    public String A0J;
    public String A0K;
    public String A0L;
    public String A0M;
    public String A0N;
    public String A0O;
    public List A0P;
    public boolean A0Q;
    public boolean A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;

    public static QOF A00(C6NL c6nl, int i) {
        return (QOF) c6nl.A0P.get(i);
    }

    public static List A01(C6NL c6nl, int i) {
        return ((QOF) c6nl.A0P.get(i)).A03;
    }

    public final long A02(int i) {
        long j;
        long j2;
        List list = this.A0P;
        if (i == AnonymousClass001.A05(list)) {
            j = this.A04;
            j2 = -9223372036854775807L;
            if (j != -9223372036854775807L) {
            }
            return Util.A0B(j2);
        }
        j = ((QOF) list.get(i + 1)).A00;
        j2 = j - ((QOF) list.get(i)).A00;
        return Util.A0B(j2);
    }

    public Pair A03() {
        QOF qof;
        int iA00;
        List list = this.A0P;
        if (list == null || list.size() == 0 || (iA00 = (qof = (QOF) C18N.A0p(list)).A00(1)) == -1) {
            return null;
        }
        QXX qxxA0Q = AbstractC93744aC.A0Q(qof, iA00);
        return C18O.A09(Integer.valueOf(qxxA0Q.A03), qxxA0Q.A02);
    }

    public Pair A04() {
        QOF qof;
        int iA00;
        List list = this.A0P;
        if (list == null || list.size() == 0 || (iA00 = (qof = (QOF) C18N.A0p(list)).A00(1)) == -1) {
            return null;
        }
        QXX qxxA0Q = AbstractC93744aC.A0Q(qof, iA00);
        return new Pair(Float.valueOf(qxxA0Q.A01), Float.valueOf(qxxA0Q.A00));
    }

    public Pair A05() {
        QOF qof;
        int iA00;
        List list = this.A0P;
        if (list == null || list.size() == 0 || (iA00 = (qof = (QOF) C18N.A0p(list)).A00(2)) == -1) {
            return null;
        }
        QXX qxxA0Q = AbstractC93744aC.A0Q(qof, iA00);
        return C18O.A09(Integer.valueOf(qxxA0Q.A03), qxxA0Q.A02);
    }

    public Pair A06() {
        QOF qof;
        int iA00;
        List list = this.A0P;
        if (list == null || list.isEmpty() || (iA00 = (qof = (QOF) C18N.A0p(list)).A00(2)) == -1) {
            return null;
        }
        QXX qxxA0Q = AbstractC93744aC.A0Q(qof, iA00);
        return new Pair(qxxA0Q.A07, qxxA0Q.A06);
    }

    public Pair A07() {
        QOF qof;
        int iA00;
        List list = this.A0P;
        if (list == null || list.size() == 0 || (iA00 = (qof = (QOF) C18N.A0p(list)).A00(2)) == -1) {
            return null;
        }
        QXX qxxA0Q = AbstractC93744aC.A0Q(qof, iA00);
        return new Pair(Float.valueOf(qxxA0Q.A01), Float.valueOf(qxxA0Q.A00));
    }

    public Pair A08() {
        QOF qof;
        int iA00;
        List list = this.A0P;
        if (list == null || list.size() == 0 || (iA00 = (qof = (QOF) C18N.A0p(list)).A00(2)) == -1) {
            return null;
        }
        QXX qxxA0Q = AbstractC93744aC.A0Q(qof, iA00);
        return new Pair(qxxA0Q.A09, qxxA0Q.A0A);
    }

    public String A09() {
        QOF qof;
        int iA00;
        String str;
        List list = this.A0P;
        if (list == null || list.size() == 0 || (iA00 = (qof = (QOF) C18N.A0p(list)).A00(2)) == -1 || (str = AbstractC93744aC.A0Q(qof, iA00).A08) == null || str.isEmpty()) {
            return null;
        }
        return str;
    }

    public boolean A0A() {
        QOF qof;
        int iA00;
        List list = this.A0P;
        if (list != null && list.size() != 0 && (iA00 = (qof = (QOF) list.get(0)).A00(1)) != -1) {
            QXX qxxA0Q = AbstractC93744aC.A0Q(qof, iA00);
            if (qxxA0Q.A0F && qxxA0Q.A0G) {
                Iterator it = qxxA0Q.A0D.iterator();
                while (it.hasNext()) {
                    if (!"mp4a.40.42".equals(((AbstractC54000QlN) it.next()).A03.A0W)) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
