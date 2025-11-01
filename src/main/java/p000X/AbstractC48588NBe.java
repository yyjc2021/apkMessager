package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* renamed from: X.NBe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48588NBe {
    public static final Map A00;
    public static final Map A01;

    static {
        Integer numA0m = AbstractC36436HSr.A0m();
        Integer numA11 = AbstractC165607oQ.A11();
        C03R c03rA17 = C18N.A17(numA0m, "android.permission.GET_ACCOUNTS");
        Integer numA0s = AbstractC22354AkF.A0s();
        A01 = AbstractC165637oT.A0z(numA11, "android.permission.READ_PHONE_STATE", c03rA17, C18N.A17(numA0s, "android.permission.READ_CONTACTS"));
        A00 = AbstractC165637oT.A10(4, "android.permission.READ_PHONE_NUMBERS", C18N.A17(numA0m, "android.permission.GET_ACCOUNTS"), C18N.A17(numA0s, "android.permission.READ_CONTACTS"), C18N.A17(numA11, "android.permission.READ_PHONE_STATE"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        r8.add(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList A00(ArrayList arrayList) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        String strA00 = AbstractC22351AkC.A00(5);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            Map map = A00;
            Iterator itA0v = C18O.A0v(map);
            while (itA0v.hasNext()) {
                Object next = itA0v.next();
                if (AbstractC18140lj.A0c((String) AbstractC93744aC.A0h(map, AnonymousClass001.A01(next)), strA0h, false)) {
                    break;
                }
            }
            throw new NoSuchElementException(strA00);
        }
        return arrayListA0t;
    }
}
