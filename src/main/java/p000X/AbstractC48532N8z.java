package p000X;

import java.util.Map;

/* renamed from: X.N8z, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48532N8z {
    public static final C273418w A00 = AbstractC165607oQ.A0K();

    public static final void A00(C4GJ c4gj, LBO lbo) {
        Map map = lbo.A00;
        AbstractC63362tn abstractC63362tn = (AbstractC63362tn) map.get("AcceptRequestArmadilloImplementation");
        if (abstractC63362tn != null) {
            AbstractC45281yp.A01(abstractC63362tn, c4gj);
            map.remove("AcceptRequestArmadilloImplementation");
        }
    }
}
