package p000X;

import java.io.IOException;
import java.util.List;

/* renamed from: X.SkF, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57281SkF {
    public int A00;
    public C56474S9m A01;
    public C56475S9n A02;
    public C56475S9n A03;
    public C56475S9n A04;
    public C56475S9n A05;
    public C56475S9n A06;
    public C56475S9n A07;
    public C56475S9n A08;
    public C56475S9n A09;
    public C56475S9n A0A;
    public C56475S9n A0B;
    public C56475S9n A0C;
    public C56475S9n A0D;
    public C56475S9n A0E;
    public S9X A0F;
    public C56478S9q A0G;
    public C56479S9r A0H;
    public C58574TVu A0I;
    public Object A0J;
    public List A0K;
    public List[] A0L;

    public void A00() {
        C58574TVu c58574TVu;
        StringBuilder sbA0k;
        String str;
        synchronized (this.A0J) {
            List list = this.A0L[this.A00];
            try {
                int size = list.size();
                C58574TVu c58574TVu2 = this.A0I;
                C57247SjZ c57247SjZA09 = c58574TVu2.A09();
                C56479S9r c56479S9r = this.A0H;
                c57247SjZA09.A00(c56479S9r, size);
                this.A0F.D00(size);
                this.A0F.A8D();
                this.A0F.D64(size);
                for (int i = 0; i < size; i++) {
                    TG7 tg7 = (TG7) list.get(i);
                    this.A0F.A02(i);
                    Long l = tg7.A0D;
                    C56474S9m c56474S9m = this.A01;
                    if (l != null) {
                        C56474S9m.A00(c56474S9m, l, i);
                    } else {
                        c56474S9m.A04(i);
                    }
                    String str2 = tg7.A0E;
                    C56478S9q c56478S9q = this.A0G;
                    if (str2 != null) {
                        c56478S9q.A04(i);
                        C58354TBg.A00(this.A0G, str2, i);
                    } else {
                        c56478S9q.A05(i);
                    }
                    Integer num = tg7.A04;
                    C56475S9n c56475S9n = this.A06;
                    if (num != null) {
                        C56475S9n.A00(c56475S9n, num, i);
                    } else {
                        c56475S9n.A04(i);
                    }
                    Integer num2 = tg7.A05;
                    C56475S9n c56475S9n2 = this.A07;
                    if (num2 != null) {
                        C56475S9n.A00(c56475S9n2, num2, i);
                    } else {
                        c56475S9n2.A04(i);
                    }
                    Integer num3 = tg7.A01;
                    C56475S9n c56475S9n3 = this.A03;
                    if (num3 != null) {
                        C56475S9n.A00(c56475S9n3, num3, i);
                    } else {
                        c56475S9n3.A04(i);
                    }
                    Integer num4 = tg7.A02;
                    C56475S9n c56475S9n4 = this.A04;
                    if (num4 != null) {
                        C56475S9n.A00(c56475S9n4, num4, i);
                    } else {
                        c56475S9n4.A04(i);
                    }
                    Integer num5 = tg7.A03;
                    C56475S9n c56475S9n5 = this.A05;
                    if (num5 != null) {
                        C56475S9n.A00(c56475S9n5, num5, i);
                    } else {
                        c56475S9n5.A04(i);
                    }
                    Integer num6 = tg7.A0A;
                    C56475S9n c56475S9n6 = this.A0C;
                    if (num6 != null) {
                        C56475S9n.A00(c56475S9n6, num6, i);
                    } else {
                        c56475S9n6.A04(i);
                    }
                    Integer num7 = tg7.A0B;
                    C56475S9n c56475S9n7 = this.A0D;
                    if (num7 != null) {
                        C56475S9n.A00(c56475S9n7, num7, i);
                    } else {
                        c56475S9n7.A04(i);
                    }
                    Integer num8 = tg7.A0C;
                    C56475S9n c56475S9n8 = this.A0E;
                    if (num8 != null) {
                        C56475S9n.A00(c56475S9n8, num8, i);
                    } else {
                        c56475S9n8.A04(i);
                    }
                    Integer num9 = tg7.A06;
                    C56475S9n c56475S9n9 = this.A08;
                    if (num9 != null) {
                        C56475S9n.A00(c56475S9n9, num9, i);
                    } else {
                        c56475S9n9.A04(i);
                    }
                    Integer num10 = tg7.A07;
                    C56475S9n c56475S9n10 = this.A09;
                    if (num10 != null) {
                        C56475S9n.A00(c56475S9n10, num10, i);
                    } else {
                        c56475S9n10.A04(i);
                    }
                    Integer num11 = tg7.A09;
                    C56475S9n c56475S9n11 = this.A0B;
                    if (num11 != null) {
                        C56475S9n.A00(c56475S9n11, num11, i);
                    } else {
                        c56475S9n11.A04(i);
                    }
                    Integer num12 = tg7.A08;
                    C56475S9n c56475S9n12 = this.A0A;
                    if (num12 != null) {
                        C56475S9n.A00(c56475S9n12, num12, i);
                    } else {
                        c56475S9n12.A04(i);
                    }
                    Integer num13 = tg7.A00;
                    if (num13 != null) {
                        C56475S9n.A00(this.A02, num13, i);
                    } else {
                        this.A02.A04(i);
                    }
                }
                c58574TVu2.A0B(c56479S9r);
            } catch (C56839SYc e) {
                e = e;
                c58574TVu = this.A0I;
                sbA0k = AnonymousClass001.A0k();
                str = "CellSignalStrength: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            } catch (IOException e2) {
                e = e2;
                c58574TVu = this.A0I;
                sbA0k = AnonymousClass001.A0k();
                str = "CellSignalStrength:IOException: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            }
            list.clear();
        }
    }
}
