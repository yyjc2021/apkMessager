package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TlZ implements U8W {
    @Override // p000X.U8W
    public /* bridge */ /* synthetic */ Object Clm(Object obj, Object obj2) {
        String str;
        C1O1 c1o1;
        C1O1 c1o12;
        boolean z;
        boolean z2;
        boolean z3;
        long j;
        boolean z4;
        TL3 tl3 = (TL3) obj;
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj2;
        if (abstractC57240SjS instanceof SO3) {
            SO3 so3 = (SO3) abstractC57240SjS;
            C30441Nv c30441Nv = so3.A00;
            C1O1 c1o13 = tl3.A00;
            C1O1 c1o14 = tl3.A01;
            C1O1 c1o15 = c1o14;
            boolean z5 = so3.A02;
            if (c30441Nv != null) {
                c1o13 = new C1O1();
                Iterator it = c30441Nv.iterator();
                while (it.hasNext()) {
                    TG0 tg0 = (TG0) it.next();
                    String str2 = tg0.A02;
                    String str3 = tg0.A05;
                    String str4 = tg0.A04;
                    String str5 = tg0.A01;
                    long j2 = tg0.A00;
                    String str6 = so3.A01;
                    TG0 tg02 = new TG0();
                    tg02.A05 = str3;
                    tg02.A04 = str4;
                    tg02.A01 = str5;
                    tg02.A02 = str2;
                    tg02.A00 = j2;
                    tg02.A03 = str6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC56224RyX.A1F(c1o13, str2, tg02);
                    if (c1o14.A00.get(str2) == null) {
                        TF0 tf0 = new TF0(0L, false, false, false);
                        if (c1o15 == c1o14) {
                            c1o15 = new C1O1(c1o14);
                        }
                        AbstractC56224RyX.A1F(c1o15, str2, tf0);
                    }
                }
            }
            return new TL3(c1o13, c1o15, z5);
        }
        if (abstractC57240SjS instanceof SNH) {
            String str7 = ((SNH) abstractC57240SjS).A00;
            C1O1 c1o16 = tl3.A00;
            if (c1o16.A00.get(str7) == null && tl3.A01.A00.get(str7) == null) {
                return tl3;
            }
            C1O1 c1o17 = tl3.A01;
            boolean z6 = tl3.A02;
            C1O1 c1o18 = new C1O1(c1o16);
            c1o18.A00.remove(str7);
            C1O1 c1o19 = new C1O1(c1o17);
            c1o19.A00.remove(str7);
            return new TL3(c1o18, c1o19, z6);
        }
        if (abstractC57240SjS instanceof SNJ) {
            str = ((SNJ) abstractC57240SjS).A00;
            c1o1 = tl3.A01;
            TF0 tf02 = (TF0) c1o1.A00.get(str);
            if (tf02 == null) {
                tf02 = new TF0(0L, false, false, false);
            }
            c1o12 = tl3.A00;
            z = tl3.A02;
            z2 = tf02.A02;
            j = tf02.A00;
            z4 = tf02.A01;
            z3 = true;
        } else {
            if (!(abstractC57240SjS instanceof SNQ)) {
                return tl3;
            }
            SNQ snq = (SNQ) abstractC57240SjS;
            str = snq.A00;
            c1o1 = tl3.A01;
            TF0 tf03 = (TF0) c1o1.A00.get(str);
            if (tf03 == null) {
                tf03 = new TF0(0L, false, false, false);
            }
            c1o12 = tl3.A00;
            z = tl3.A02;
            z2 = tf03.A02;
            z3 = tf03.A03;
            j = tf03.A00;
            z4 = snq.A01;
        }
        TF0 tf04 = new TF0(j, z2, z3, z4);
        C1O1 c1o110 = new C1O1(c1o1);
        AbstractC56224RyX.A1F(c1o110, str, tf04);
        return new TL3(c1o12, c1o110, z);
    }
}
