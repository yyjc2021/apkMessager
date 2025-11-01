package p000X;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class CWR {
    public String A00;
    public String A01;

    public final boolean A00(char c, char c2) {
        String str = this.A01;
        Iterable iterableA09 = AbstractC066207a.A09(0, str.length());
        if (!(iterableA09 instanceof Collection) || !((Collection) iterableA09).isEmpty()) {
            Iterator it = iterableA09.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                if (str.charAt(iA03) == c && this.A00.charAt(iA03) == c2) {
                    return true;
                }
            }
        }
        return false;
    }
}
