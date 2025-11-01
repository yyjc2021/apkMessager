package p000X;

import java.io.IOException;
import java.util.List;

/* renamed from: X.SkA, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57277SkA {
    public int A00;
    public C56474S9m A01;
    public C56474S9m A02;
    public C56475S9n A03;
    public C56475S9n A04;
    public S9X A05;
    public C56479S9r A06;
    public C58574TVu A07;
    public Object A08;
    public List A09;
    public List[] A0A;

    public void A00() {
        C58574TVu c58574TVu;
        StringBuilder sbA0k;
        String str;
        synchronized (this.A08) {
            List list = this.A0A[this.A00];
            try {
                int size = list.size();
                C58574TVu c58574TVu2 = this.A07;
                C57247SjZ c57247SjZA09 = c58574TVu2.A09();
                C56479S9r c56479S9r = this.A06;
                c57247SjZA09.A00(c56479S9r, size);
                this.A05.D00(size);
                this.A05.A8D();
                this.A05.D64(size);
                for (int i = 0; i < size; i++) {
                    TFs tFs = (TFs) list.get(i);
                    this.A05.A02(i);
                    Long l = tFs.A03;
                    C56474S9m c56474S9m = this.A02;
                    if (l != null) {
                        C56474S9m.A00(c56474S9m, l, i);
                    } else {
                        c56474S9m.A04(i);
                    }
                    Integer num = tFs.A01;
                    C56475S9n c56475S9n = this.A04;
                    if (num != null) {
                        C56475S9n.A00(c56475S9n, num, i);
                    } else {
                        c56475S9n.A04(i);
                    }
                    Integer num2 = tFs.A00;
                    C56475S9n c56475S9n2 = this.A03;
                    if (num2 != null) {
                        C56475S9n.A00(c56475S9n2, num2, i);
                    } else {
                        c56475S9n2.A04(i);
                    }
                    Long l2 = tFs.A02;
                    if (l2 != null) {
                        C56474S9m.A00(this.A01, l2, i);
                    } else {
                        this.A01.A04(i);
                    }
                }
                c58574TVu2.A0B(c56479S9r);
            } catch (C56839SYc e) {
                e = e;
                c58574TVu = this.A07;
                sbA0k = AnonymousClass001.A0k();
                str = "SocketRead: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            } catch (IOException e2) {
                e = e2;
                c58574TVu = this.A07;
                sbA0k = AnonymousClass001.A0k();
                str = "SocketRead:IOException: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            }
            list.clear();
        }
    }
}
