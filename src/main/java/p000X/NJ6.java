package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class NJ6 {
    public static final C0K4 A00 = AnonymousClass016.A00(C0RG.A00, C55270ReV.A00);

    public static final ArrayList A00(List list) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C48085MtN c48085MtN = (C48085MtN) it.next();
            LOF lof = new LOF();
            AbstractC38141kx abstractC38141kxA0G = c48085MtN.A03.A0G(AbstractC76793hO.A00(3));
            boolean z = true;
            if (abstractC38141kxA0G == null ? c48085MtN.A00 == null : abstractC38141kxA0G.A06() <= 0) {
                z = false;
            }
            lof.A03("is_ad", Boolean.valueOf(z));
            String str = c48085MtN.A01;
            if (str != null) {
                lof.A07("tracking", str);
            }
            String str2 = c48085MtN.A00;
            if (str2 != null) {
                lof.A07("ad_id", str2);
            }
            String str3 = c48085MtN.A02;
            if (str3 != null) {
                lof.A07("tracking_token", str3);
            }
            arrayListA19.add(lof);
        }
        return arrayListA19;
    }

    public static final ArrayList A01(List list) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C47892Mq2 c47892Mq2 = (C47892Mq2) it.next();
            LOG log = new LOG();
            log.A01(c47892Mq2.A00, "type");
            Integer num = c47892Mq2.A01;
            if (num != null) {
                log.A06("index", C18N.A0l(num.intValue()));
            }
            arrayListA19.add(log);
        }
        return arrayListA19;
    }
}
