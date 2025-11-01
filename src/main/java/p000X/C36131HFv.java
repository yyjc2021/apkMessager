package p000X;

import com.facebook.user.model.User;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.HFv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36131HFv implements Comparator {
    public final Map A00 = AnonymousClass001.A0w();

    public C36131HFv(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            String strA0z = AbstractC22353AkE.A0z(userA0Z);
            C34005Fzt c34005Fzt = (C34005Fzt) this.A00.get(strA0z);
            if (c34005Fzt == null) {
                c34005Fzt = new C34005Fzt();
                this.A00.put(strA0z, c34005Fzt);
            }
            Float f = c34005Fzt.A00;
            if (f == null || f.floatValue() < userA0Z.A0A) {
                c34005Fzt.A00 = Float.valueOf(userA0Z.A0A);
            }
            if (userA0Z.A1j) {
                c34005Fzt.A01 = true;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        if (r0 != false) goto L9;
     */
    @Override // java.util.Comparator
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int compare(User user, User user2) {
        String strA0z = AbstractC22353AkE.A0z(user);
        String strA0z2 = AbstractC22353AkE.A0z(user2);
        Map map = this.A00;
        C34005Fzt c34005Fzt = (C34005Fzt) map.get(strA0z);
        C34005Fzt c34005Fzt2 = (C34005Fzt) map.get(strA0z2);
        int iCompare = Float.compare(c34005Fzt2.A00.floatValue(), c34005Fzt.A00.floatValue());
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompareTo = strA0z.compareTo(strA0z2);
        if (iCompareTo != 0) {
            boolean z = c34005Fzt.A01;
            boolean z2 = c34005Fzt2.A01;
            if (z) {
                if (z != z2) {
                    return -1;
                }
            } else if (z2) {
            }
            return iCompareTo;
        }
        boolean z3 = user.A1j;
        boolean z4 = user2.A1j;
        if (z3) {
            if (z3 != z4) {
                return -1;
            }
        }
        int iCompare2 = Float.compare(user2.A0A, user.A0A);
        if (iCompare2 == 0) {
            return 0;
        }
        return iCompare2;
        return 1;
    }
}
