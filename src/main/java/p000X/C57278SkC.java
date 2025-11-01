package p000X;

import java.io.IOException;
import java.util.List;

/* renamed from: X.SkC, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57278SkC {
    public int A00;
    public C56474S9m A01;
    public C56475S9n A02;
    public C56475S9n A03;
    public S9X A04;
    public C56478S9q A05;
    public C56478S9q A06;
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
                try {
                    int size = list.size();
                    C58574TVu c58574TVu2 = this.A08;
                    C57247SjZ c57247SjZA09 = c58574TVu2.A09();
                    C56479S9r c56479S9r = this.A07;
                    c57247SjZA09.A00(c56479S9r, size);
                    this.A04.D00(size);
                    this.A04.A8D();
                    this.A04.D64(size);
                    for (int i = 0; i < size; i++) {
                        TFx tFx = (TFx) list.get(i);
                        this.A04.A02(i);
                        Long l = tFx.A02;
                        C56474S9m c56474S9m = this.A01;
                        if (l != null) {
                            C56474S9m.A00(c56474S9m, l, i);
                        } else {
                            c56474S9m.A04(i);
                        }
                        String str2 = tFx.A04;
                        C56478S9q c56478S9q = this.A06;
                        if (str2 != null) {
                            c56478S9q.A04(i);
                            C58354TBg.A00(this.A06, str2, i);
                        } else {
                            c56478S9q.A05(i);
                        }
                        String str3 = tFx.A03;
                        C56478S9q c56478S9q2 = this.A05;
                        if (str3 != null) {
                            c56478S9q2.A04(i);
                            C58354TBg.A00(this.A05, str3, i);
                        } else {
                            c56478S9q2.A05(i);
                        }
                        Integer num = tFx.A00;
                        C56475S9n c56475S9n = this.A02;
                        if (num != null) {
                            C56475S9n.A00(c56475S9n, num, i);
                        } else {
                            c56475S9n.A04(i);
                        }
                        Integer num2 = tFx.A01;
                        if (num2 != null) {
                            C56475S9n.A00(this.A03, num2, i);
                        } else {
                            this.A03.A04(i);
                        }
                    }
                    c58574TVu2.A0B(c56479S9r);
                } catch (C56839SYc e) {
                    e = e;
                    c58574TVu = this.A08;
                    sbA0k = AnonymousClass001.A0k();
                    str = "CellIdentity: ";
                    C58574TVu.A06(c58574TVu, str, sbA0k, e);
                    list.clear();
                }
            } catch (IOException e2) {
                e = e2;
                c58574TVu = this.A08;
                sbA0k = AnonymousClass001.A0k();
                str = "CellIdentity:IOException: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            }
            list.clear();
        }
    }
}
