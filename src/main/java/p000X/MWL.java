package p000X;

import java.io.IOException;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class MWL {
    public final String A00(Iterable iterable) {
        Iterator it = iterable.iterator();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        try {
            if (it.hasNext()) {
                Object next = it.next();
                sbA0k.append(AbstractC44815L6u.A0c(next, next));
                while (it.hasNext()) {
                    sbA0k.append((CharSequence) "\n");
                    Object next2 = it.next();
                    sbA0k.append(AbstractC44815L6u.A0c(next2, next2));
                }
            }
            return sbA0k.toString();
        } catch (IOException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}
