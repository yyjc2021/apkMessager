package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8wg */
/* loaded from: classes5.dex */
public final class C189728wg {
    public final C273418w A00 = C273518x.A00(82004);

    public static final ImmutableList A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        List list = ((C190238xc) C1C7.A02(null, fbUserSession, 66503)).A01;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C8MC c8mcB4a = ((C4FH) C1C7.A05(fbUserSession, 65714)).B4a(((C46114Lqg) it.next()).A01);
            if (c8mcB4a != null) {
                arrayList.add(c8mcB4a);
            }
        }
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
        C24750yX.A0C(immutableListCopyOf);
        return immutableListCopyOf;
    }

    public final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        ImmutableList immutableListA00 = A00(fbUserSession);
        if (!(immutableListA00 instanceof Collection) || !immutableListA00.isEmpty()) {
            Iterator<E> it = immutableListA00.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(((C8MC) it.next()).A03.A03, ((FbUserSessionImpl) fbUserSession).A02)) {
                    return true;
                }
            }
        }
        return false;
    }
}
