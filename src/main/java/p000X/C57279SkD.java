package p000X;

import java.io.IOException;
import java.util.List;

/* renamed from: X.SkD, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57279SkD {
    public int A00;
    public C56474S9m A01;
    public C56474S9m A02;
    public C56474S9m A03;
    public C56474S9m A04;
    public C56474S9m A05;
    public S9X A06;
    public C56479S9r A07;
    public C58574TVu A08;
    public Object A09;
    public List A0A;
    public List[] A0B;

    public void A00() {
        C58574TVu c58574TVu;
        StringBuilder sbA0k;
        String str;
        synchronized (this.A09) {
            List list = this.A0B[this.A00];
            try {
                int size = list.size();
                C58574TVu c58574TVu2 = this.A08;
                C57247SjZ c57247SjZA09 = c58574TVu2.A09();
                C56479S9r c56479S9r = this.A07;
                c57247SjZA09.A00(c56479S9r, size);
                this.A06.D00(size);
                this.A06.A8D();
                this.A06.D64(size);
                for (int i = 0; i < size; i++) {
                    C58442TFy c58442TFy = (C58442TFy) list.get(i);
                    this.A06.A02(i);
                    Long l = c58442TFy.A00;
                    C56474S9m c56474S9m = this.A01;
                    if (l != null) {
                        C56474S9m.A00(c56474S9m, l, i);
                    } else {
                        c56474S9m.A04(i);
                    }
                    Long l2 = c58442TFy.A01;
                    C56474S9m c56474S9m2 = this.A02;
                    if (l2 != null) {
                        C56474S9m.A00(c56474S9m2, l2, i);
                    } else {
                        c56474S9m2.A04(i);
                    }
                    Long l3 = c58442TFy.A02;
                    C56474S9m c56474S9m3 = this.A03;
                    if (l3 != null) {
                        C56474S9m.A00(c56474S9m3, l3, i);
                    } else {
                        c56474S9m3.A04(i);
                    }
                    Long l4 = c58442TFy.A03;
                    C56474S9m c56474S9m4 = this.A04;
                    if (l4 != null) {
                        C56474S9m.A00(c56474S9m4, l4, i);
                    } else {
                        c56474S9m4.A04(i);
                    }
                    Long l5 = c58442TFy.A04;
                    if (l5 != null) {
                        C56474S9m.A00(this.A05, l5, i);
                    } else {
                        this.A05.A04(i);
                    }
                }
                c58574TVu2.A0B(c56479S9r);
            } catch (C56839SYc e) {
                e = e;
                c58574TVu = this.A08;
                sbA0k = AnonymousClass001.A0k();
                str = "RxTxBytes: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            } catch (IOException e2) {
                e = e2;
                c58574TVu = this.A08;
                sbA0k = AnonymousClass001.A0k();
                str = "RxTxBytes:IOException: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            }
            list.clear();
        }
    }
}
