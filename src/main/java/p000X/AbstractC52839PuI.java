package p000X;

import java.io.File;
import java.util.Iterator;

/* renamed from: X.PuI, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC52839PuI {
    public void A00(C53763Qaa c53763Qaa) {
        if (this instanceof C51847P6e) {
            for (AbstractC52839PuI abstractC52839PuI : ((C51847P6e) this).A00) {
                AbstractC54086QoK.A09(AnonymousClass001.A1S(abstractC52839PuI), "null mutation not permitted");
                abstractC52839PuI.A00(c53763Qaa);
            }
        }
    }

    public void A01(C53936QjG c53936QjG) {
        if (this instanceof C51847P6e) {
            Iterator it = ((C51847P6e) this).A00.iterator();
            while (it.hasNext()) {
                ((AbstractC52839PuI) it.next()).A01(c53936QjG);
            }
        }
    }

    public void A02(C53897QiD c53897QiD) {
        if (!(this instanceof C51848P6f)) {
            if (this instanceof C51847P6e) {
                Iterator it = ((C51847P6e) this).A00.iterator();
                while (it.hasNext()) {
                    ((AbstractC52839PuI) it.next()).A02(c53897QiD);
                }
                return;
            }
            return;
        }
        C51848P6f c51848P6f = (C51848P6f) this;
        C52857Pud c52857Pud = c53897QiD.A04;
        File file = c52857Pud.A01;
        if (file != null) {
            File fileA00 = c51848P6f.A00.A00(file.getAbsolutePath());
            if (!AbstractC54086QoK.A0B(file)) {
                file = fileA00;
                if (fileA00 == null) {
                    return;
                }
            }
            c52857Pud.A01 = file;
        }
    }
}
