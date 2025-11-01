package p000X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.7zP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C171467zP {
    public volatile Set A00;

    public final boolean A00(String str) {
        if (str == null || AbstractC18130li.A0Q(str)) {
            return false;
        }
        if (this.A00 == null) {
            HashSet hashSet = new HashSet();
            Iterator it = AbstractC171487zR.A00(AbstractC171477zQ.A00).iterator();
            while (it.hasNext()) {
                Integer numA0f = AbstractC18180ln.A0f((String) it.next(), 16);
                if (numA0f != null) {
                    int iIntValue = numA0f.intValue();
                    if (Character.isValidCodePoint(iIntValue)) {
                        char[] chars = Character.toChars(iIntValue);
                        C24750yX.A0C(chars);
                        hashSet.add(new String(chars));
                    }
                }
            }
            this.A00 = hashSet;
        }
        Set set = this.A00;
        if (set != null) {
            return set.contains(str);
        }
        throw AnonymousClass001.A0O();
    }
}
