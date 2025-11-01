package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.jewel.data.datasource.JewelServerNotificationDataSource;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.DNp */
/* loaded from: classes6.dex */
public final class C28140DNp implements EAC {
    public final C273418w A00 = C273318u.A00(82697);

    @Override // p000X.EAC
    public void BiI(Context context, FbUserSession fbUserSession, C5qI c5qI) {
        Iterator it = C17700kr.A00.iterator();
        while (it.hasNext()) {
            ((JewelServerNotificationDataSource) C273418w.A0D(this.A00)).BiI(context, fbUserSession, (C5qI) it.next());
        }
    }

    @Override // p000X.EAC
    public void BiJ(Context context, FbUserSession fbUserSession, C5qI c5qI) {
        C17700kr c17700kr = C17700kr.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = c17700kr.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C5qI) next).A02()) {
                arrayListA0t.add(next);
            }
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            ((JewelServerNotificationDataSource) C273418w.A0D(this.A00)).BiJ(context, fbUserSession, (C5qI) it2.next());
        }
    }

    @Override // p000X.EAC
    public void BiK(Context context, FbUserSession fbUserSession, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            it.next();
            ((JewelServerNotificationDataSource) C273418w.A0D(this.A00)).BiK(context, fbUserSession, C17700kr.A00);
        }
    }
}
