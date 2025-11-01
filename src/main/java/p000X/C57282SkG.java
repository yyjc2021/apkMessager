package p000X;

import java.io.IOException;
import java.util.List;

/* renamed from: X.SkG, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57282SkG {
    public int A00;
    public C56474S9m A01;
    public C56474S9m A02;
    public C56474S9m A03;
    public C56474S9m A04;
    public C56474S9m A05;
    public C56474S9m A06;
    public C56473S9l A07;
    public C56475S9n A08;
    public C56475S9n A09;
    public S9X A0A;
    public C56478S9q A0B;
    public C56478S9q A0C;
    public C56478S9q A0D;
    public C56478S9q A0E;
    public C56478S9q A0F;
    public C56478S9q A0G;
    public C56478S9q A0H;
    public C56478S9q A0I;
    public C56478S9q A0J;
    public C56478S9q A0K;
    public C56478S9q A0L;
    public C56478S9q A0M;
    public C56479S9r A0N;
    public C58574TVu A0O;
    public Object A0P;
    public List A0Q;
    public List[] A0R;

    public void A00() {
        C58574TVu c58574TVu;
        StringBuilder sbA0k;
        String str;
        synchronized (this.A0P) {
            List list = this.A0R[this.A00];
            try {
                int size = list.size();
                C58574TVu c58574TVu2 = this.A0O;
                C57247SjZ c57247SjZA09 = c58574TVu2.A09();
                C56479S9r c56479S9r = this.A0N;
                c57247SjZA09.A00(c56479S9r, size);
                this.A0A.D00(size);
                this.A0A.A8D();
                this.A0A.D64(size);
                for (int i = 0; i < size; i++) {
                    TG5 tg5 = (TG5) list.get(i);
                    this.A0A.A02(i);
                    Integer num = tg5.A02;
                    C56475S9n c56475S9n = this.A09;
                    if (num != null) {
                        C56475S9n.A00(c56475S9n, num, i);
                    } else {
                        c56475S9n.A04(i);
                    }
                    String str2 = tg5.A09;
                    C56478S9q c56478S9q = this.A0J;
                    if (str2 != null) {
                        c56478S9q.A04(i);
                        C58354TBg.A00(this.A0J, str2, i);
                    } else {
                        c56478S9q.A05(i);
                    }
                    Long l = tg5.A08;
                    C56474S9m c56474S9m = this.A06;
                    if (l != null) {
                        C56474S9m.A00(c56474S9m, l, i);
                    } else {
                        c56474S9m.A04(i);
                    }
                    Long l2 = tg5.A04;
                    C56474S9m c56474S9m2 = this.A02;
                    if (l2 != null) {
                        C56474S9m.A00(c56474S9m2, l2, i);
                    } else {
                        c56474S9m2.A04(i);
                    }
                    Long l3 = tg5.A06;
                    C56474S9m c56474S9m3 = this.A04;
                    if (l3 != null) {
                        C56474S9m.A00(c56474S9m3, l3, i);
                    } else {
                        c56474S9m3.A04(i);
                    }
                    Long l4 = tg5.A07;
                    C56474S9m c56474S9m4 = this.A05;
                    if (l4 != null) {
                        C56474S9m.A00(c56474S9m4, l4, i);
                    } else {
                        c56474S9m4.A04(i);
                    }
                    Long l5 = tg5.A05;
                    C56474S9m c56474S9m5 = this.A03;
                    if (l5 != null) {
                        C56474S9m.A00(c56474S9m5, l5, i);
                    } else {
                        c56474S9m5.A04(i);
                    }
                    Integer num2 = tg5.A01;
                    C56475S9n c56475S9n2 = this.A08;
                    if (num2 != null) {
                        C56475S9n.A00(c56475S9n2, num2, i);
                    } else {
                        c56475S9n2.A04(i);
                    }
                    Long l6 = tg5.A03;
                    C56474S9m c56474S9m6 = this.A01;
                    if (l6 != null) {
                        C56474S9m.A00(c56474S9m6, l6, i);
                    } else {
                        c56474S9m6.A04(i);
                    }
                    this.A0F.A05(i);
                    this.A0C.A05(i);
                    this.A0B.A05(i);
                    this.A0M.A05(i);
                    this.A0I.A05(i);
                    this.A0E.A05(i);
                    this.A0D.A05(i);
                    this.A0L.A05(i);
                    this.A0H.A05(i);
                    this.A0G.A05(i);
                    Boolean bool = tg5.A00;
                    C56473S9l c56473S9l = this.A07;
                    if (bool != null) {
                        c56473S9l.A05(i, bool.booleanValue());
                    } else {
                        c56473S9l.A04(i);
                    }
                    String str3 = tg5.A0A;
                    if (str3 != null) {
                        this.A0K.A04(i);
                        C58354TBg.A00(this.A0K, str3, i);
                    } else {
                        this.A0K.A05(i);
                    }
                }
                c58574TVu2.A0B(c56479S9r);
            } catch (C56839SYc e) {
                e = e;
                c58574TVu = this.A0O;
                sbA0k = AnonymousClass001.A0k();
                str = "MetaData: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            } catch (IOException e2) {
                e = e2;
                c58574TVu = this.A0O;
                sbA0k = AnonymousClass001.A0k();
                str = "MetaData:IOException: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            }
            list.clear();
        }
    }
}
