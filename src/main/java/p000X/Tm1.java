package p000X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class Tm1 implements U8Z {
    public final /* synthetic */ long A00;
    public final /* synthetic */ SOZ A01;

    public Tm1(SOZ soz, long j) {
        this.A01 = soz;
        this.A00 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.U8Z
    public /* bridge */ /* synthetic */ TC9 AIH(Object obj) {
        SNI sni;
        TL3 tl3 = (TL3) obj;
        if (!tl3.A02) {
            return this.A01.A00();
        }
        long j = this.A00;
        C30441Nv c30441Nv = new C30441Nv();
        Iterator it = tl3.A00.A00().iterator();
        while (it.hasNext()) {
            TG0 tg0 = (TG0) it.next();
            String str = tg0.A02;
            HashMap map = tl3.A01.A00;
            TF0 tf0 = (TF0) map.get(str);
            if (tf0.A02) {
                if (tf0.A03) {
                    SNH snh = new SNH();
                    snh.A00 = str;
                    sni = snh;
                } else {
                    SNI sni2 = new SNI();
                    sni2.A00 = tg0;
                    sni = sni2;
                }
                c30441Nv.A00(C59331TmP.A00(sni));
            }
            boolean zA1S = AbstractC93754aD.A1S(((j - tf0.A00) > (tg0.A00 * 1000) ? 1 : ((j - tf0.A00) == (tg0.A00 * 1000) ? 0 : -1)));
            if (zA1S != ((TF0) map.get(str)).A01) {
                SNQ snq = new SNQ();
                snq.A00 = str;
                snq.A01 = zA1S;
                c30441Nv.A00(C59331TmP.A00(snq));
            }
        }
        C59327TmK c59327TmK = new C59327TmK();
        c59327TmK.A01 = c30441Nv;
        ArrayList arrayList = c30441Nv.A00;
        c59327TmK.A03 = new C30441Nv(new Object[arrayList.size()]);
        c59327TmK.A02 = new C30441Nv(new Boolean[arrayList.size()]);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new TC9(new C56273RzP(this, 8), c59327TmK);
    }
}
