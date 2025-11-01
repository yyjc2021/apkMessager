package p000X;

import java.io.IOException;
import java.util.List;

/* renamed from: X.Ske, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57292Ske {
    public int A00;
    public C56474S9m A01;
    public C56474S9m A02;
    public C56475S9n A03;
    public C56475S9n A04;
    public C56475S9n A05;
    public C56475S9n A06;
    public C56475S9n A07;
    public S9X A08;
    public C56478S9q A09;
    public C56478S9q A0A;
    public C56478S9q A0B;
    public C56479S9r A0C;
    public C58574TVu A0D;
    public Object A0E;
    public List A0F;
    public List[] A0G;

    public void A00() {
        C58574TVu c58574TVu;
        StringBuilder sbA0k;
        String str;
        synchronized (this.A0E) {
            List list = this.A0G[this.A00];
            try {
                int size = list.size();
                C58574TVu c58574TVu2 = this.A0D;
                C57247SjZ c57247SjZA09 = c58574TVu2.A09();
                C56479S9r c56479S9r = this.A0C;
                c57247SjZA09.A00(c56479S9r, size);
                this.A08.D00(size);
                this.A08.A8D();
                this.A08.D64(size);
                for (int i = 0; i < size; i++) {
                    C58536TMg c58536TMg = (C58536TMg) list.get(i);
                    this.A08.A02(i);
                    Integer num = c58536TMg.A01;
                    C56475S9n c56475S9n = this.A04;
                    if (num != null) {
                        C56475S9n.A00(c56475S9n, num, i);
                    } else {
                        c56475S9n.A04(i);
                    }
                    Long l = c58536TMg.A06;
                    C56474S9m c56474S9m = this.A02;
                    if (l != null) {
                        C56474S9m.A00(c56474S9m, l, i);
                    } else {
                        c56474S9m.A04(i);
                    }
                    Integer num2 = c58536TMg.A03;
                    C56475S9n c56475S9n2 = this.A06;
                    if (num2 != null) {
                        C56475S9n.A00(c56475S9n2, num2, i);
                    } else {
                        c56475S9n2.A04(i);
                    }
                    Integer num3 = c58536TMg.A04;
                    C56475S9n c56475S9n3 = this.A07;
                    if (num3 != null) {
                        C56475S9n.A00(c56475S9n3, num3, i);
                    } else {
                        c56475S9n3.A04(i);
                    }
                    Integer num4 = c58536TMg.A02;
                    C56475S9n c56475S9n4 = this.A05;
                    if (num4 != null) {
                        C56475S9n.A00(c56475S9n4, num4, i);
                    } else {
                        c56475S9n4.A04(i);
                    }
                    Integer num5 = c58536TMg.A00;
                    C56475S9n c56475S9n5 = this.A03;
                    if (num5 != null) {
                        C56475S9n.A00(c56475S9n5, num5, i);
                    } else {
                        c56475S9n5.A04(i);
                    }
                    String str2 = c58536TMg.A07;
                    C56478S9q c56478S9q = this.A09;
                    if (str2 != null) {
                        c56478S9q.A04(i);
                        C58354TBg.A00(this.A09, str2, i);
                    } else {
                        c56478S9q.A05(i);
                    }
                    String str3 = c58536TMg.A08;
                    C56478S9q c56478S9q2 = this.A0A;
                    if (str3 != null) {
                        c56478S9q2.A04(i);
                        C58354TBg.A00(this.A0A, str3, i);
                    } else {
                        c56478S9q2.A05(i);
                    }
                    String str4 = c58536TMg.A09;
                    C56478S9q c56478S9q3 = this.A0B;
                    if (str4 != null) {
                        c56478S9q3.A04(i);
                        C58354TBg.A00(this.A0B, str4, i);
                    } else {
                        c56478S9q3.A05(i);
                    }
                    Long l2 = c58536TMg.A05;
                    if (l2 != null) {
                        C56474S9m.A00(this.A01, l2, i);
                    } else {
                        this.A01.A04(i);
                    }
                }
                c58574TVu2.A0B(c56479S9r);
            } catch (C56839SYc e) {
                e = e;
                c58574TVu = this.A0D;
                sbA0k = AnonymousClass001.A0k();
                str = "QPLEntry: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            } catch (IOException e2) {
                e = e2;
                c58574TVu = this.A0D;
                sbA0k = AnonymousClass001.A0k();
                str = "QPLEntry:IOException: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            }
            list.clear();
        }
    }

    public void A01(C58536TMg c58536TMg) {
        this.A0D.A0E.post(new RunnableC59642TuY(c58536TMg, this));
    }
}
