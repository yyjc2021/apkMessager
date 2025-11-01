package p000X;

import java.util.Iterator;

/* renamed from: X.Q8l, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53238Q8l {
    public static final Pfe A00(int i) {
        Object next;
        Pfe pfe = Pfe.A08;
        if (i > pfe.code) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Stream error returned an unknown code: ");
            sbA0k.append(i);
            sbA0k.append(". It may be dataX error: ");
            C18960nH.A0F("StreamError", AnonymousClass001.A0b(new C53919Qis(i), sbA0k));
        }
        Iterator<E> it = Pfe.A00.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Pfe) next).code == i) {
                break;
            }
        }
        Pfe pfe2 = (Pfe) next;
        return pfe2 == null ? pfe : pfe2;
    }
}
