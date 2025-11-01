package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* renamed from: X.G4a */
/* loaded from: classes7.dex */
public final class C34086G4a {
    public FbUserSession A00;
    public InterfaceC17960lN A01;
    public C273418w A02;
    public Set A03;
    public C0K4 A04;
    public C0K4 A05;

    /* JADX WARN: Removed duplicated region for block: B:34:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List A00(String str) {
        List listA0t;
        if (str != null) {
            List listA0w = C18O.A0w(str, "\n", 0);
            if (listA0w.isEmpty()) {
                listA0t = C17700kr.A00;
                if (listA0t.size() % 2 == 0) {
                }
            } else {
                ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0w);
                while (listIteratorA0z.hasPrevious()) {
                    if (C18P.A09(listIteratorA0z) != 0) {
                        listA0t = C18P.A0t(listA0w, listIteratorA0z);
                        break;
                    }
                }
                listA0t = C17700kr.A00;
                if (listA0t.size() % 2 == 0) {
                    return AbstractC12100Xa.A0c(listA0t, 2);
                }
            }
        }
        return C18N.A0c();
    }
}
