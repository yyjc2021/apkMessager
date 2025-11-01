package p000X;

import java.io.IOException;
import java.util.List;

/* renamed from: X.Sk7, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57274Sk7 {
    public int A00;
    public C56474S9m A01;
    public S9X A02;
    public C56478S9q A03;
    public C56478S9q A04;
    public C56479S9r A05;
    public C58574TVu A06;
    public Object A07;
    public List A08;
    public List[] A09;

    public void A00() {
        C58574TVu c58574TVu;
        StringBuilder sbA0k;
        String str;
        synchronized (this.A07) {
            List list = this.A09[this.A00];
            try {
                int size = list.size();
                C58574TVu c58574TVu2 = this.A06;
                C57247SjZ c57247SjZA09 = c58574TVu2.A09();
                C56479S9r c56479S9r = this.A05;
                c57247SjZA09.A00(c56479S9r, size);
                this.A02.D00(size);
                this.A02.A8D();
                this.A02.D64(size);
                for (int i = 0; i < size; i++) {
                    C58439TFm c58439TFm = (C58439TFm) list.get(i);
                    this.A02.A02(i);
                    Long l = c58439TFm.A00;
                    C56474S9m c56474S9m = this.A01;
                    if (l != null) {
                        C56474S9m.A00(c56474S9m, l, i);
                    } else {
                        c56474S9m.A04(i);
                    }
                    String str2 = c58439TFm.A02;
                    C56478S9q c56478S9q = this.A04;
                    if (str2 != null) {
                        c56478S9q.A04(i);
                        C58354TBg.A00(this.A04, str2, i);
                    } else {
                        c56478S9q.A05(i);
                    }
                    String str3 = c58439TFm.A01;
                    if (str3 != null) {
                        this.A03.A04(i);
                        C58354TBg.A00(this.A03, str3, i);
                    } else {
                        this.A03.A05(i);
                    }
                }
                c58574TVu2.A0B(c56479S9r);
            } catch (C56839SYc e) {
                e = e;
                c58574TVu = this.A06;
                sbA0k = AnonymousClass001.A0k();
                str = "ConnectivityChange: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            } catch (IOException e2) {
                e = e2;
                c58574TVu = this.A06;
                sbA0k = AnonymousClass001.A0k();
                str = "ConnectivityChange:IOException: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            }
            list.clear();
        }
    }
}
