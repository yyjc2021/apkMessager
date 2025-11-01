package p000X;

import java.io.IOException;
import java.util.List;

/* renamed from: X.Sk9, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57276Sk9 {
    public int A00;
    public C56474S9m A01;
    public C56475S9n A02;
    public C56475S9n A03;
    public S9X A04;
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
                try {
                    int size = list.size();
                    C58574TVu c58574TVu2 = this.A06;
                    C57247SjZ c57247SjZA09 = c58574TVu2.A09();
                    C56479S9r c56479S9r = this.A05;
                    c57247SjZA09.A00(c56479S9r, size);
                    this.A04.D00(size);
                    this.A04.A8D();
                    this.A04.D64(size);
                    for (int i = 0; i < size; i++) {
                        TFo tFo = (TFo) list.get(i);
                        this.A04.A02(i);
                        Long l = tFo.A02;
                        C56474S9m c56474S9m = this.A01;
                        if (l != null) {
                            C56474S9m.A00(c56474S9m, l, i);
                        } else {
                            c56474S9m.A04(i);
                        }
                        Integer num = tFo.A01;
                        C56475S9n c56475S9n = this.A03;
                        if (num != null) {
                            C56475S9n.A00(c56475S9n, num, i);
                        } else {
                            c56475S9n.A04(i);
                        }
                        Integer num2 = tFo.A00;
                        if (num2 != null) {
                            C56475S9n.A00(this.A02, num2, i);
                        } else {
                            this.A02.A04(i);
                        }
                    }
                    c58574TVu2.A0B(c56479S9r);
                } catch (IOException e) {
                    e = e;
                    c58574TVu = this.A06;
                    sbA0k = AnonymousClass001.A0k();
                    str = "SocketWrite:IOException: ";
                    C58574TVu.A06(c58574TVu, str, sbA0k, e);
                    list.clear();
                }
            } catch (C56839SYc e2) {
                e = e2;
                c58574TVu = this.A06;
                sbA0k = AnonymousClass001.A0k();
                str = "SocketWrite: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            }
            list.clear();
        }
    }
}
