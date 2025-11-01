package p000X;

import java.io.IOException;
import java.util.List;

/* renamed from: X.Sk8, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57275Sk8 {
    public int A00;
    public C56474S9m A01;
    public C56471S9j A02;
    public S9X A03;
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
                this.A03.D00(size);
                this.A03.A8D();
                this.A03.D64(size);
                for (int i = 0; i < size; i++) {
                    C58440TFn c58440TFn = (C58440TFn) list.get(i);
                    this.A03.A02(i);
                    Long l = c58440TFn.A01;
                    C56474S9m c56474S9m = this.A01;
                    if (l != null) {
                        C56474S9m.A00(c56474S9m, l, i);
                    } else {
                        c56474S9m.A04(i);
                    }
                    String str2 = c58440TFn.A02;
                    C56478S9q c56478S9q = this.A04;
                    if (str2 != null) {
                        c56478S9q.A04(i);
                        C58354TBg.A00(this.A04, str2, i);
                    } else {
                        c56478S9q.A05(i);
                    }
                    Float f = c58440TFn.A00;
                    if (f != null) {
                        C56471S9j c56471S9j = this.A02;
                        float fFloatValue = f.floatValue();
                        AbstractC58549TNi.A02(i, c56471S9j.A02);
                        c56471S9j.A03.position(i * 4);
                        c56471S9j.A03.putFloat(fFloatValue);
                    } else {
                        this.A02.A04(i);
                    }
                }
                c58574TVu2.A0B(c56479S9r);
            } catch (C56839SYc e) {
                e = e;
                c58574TVu = this.A06;
                sbA0k = AnonymousClass001.A0k();
                str = "SignalStrength: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            } catch (IOException e2) {
                e = e2;
                c58574TVu = this.A06;
                sbA0k = AnonymousClass001.A0k();
                str = "SignalStrength:IOException: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            }
            list.clear();
        }
    }
}
