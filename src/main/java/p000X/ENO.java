package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import com.facebook.pushlite.model.PushInfraMetaData;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class ENO implements InterfaceC164297lu {
    public final C273418w A00;
    public final FbUserSession A01;
    public final Set A02;

    public ENO(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A01 = fbUserSession;
        this.A02 = AbstractC29061Hl.A07(fbUserSession, 228);
        this.A00 = C273318u.A00(67575);
    }

    @Override // p000X.InterfaceC164297lu
    public boolean BR9(C186418px c186418px, String str) {
        return NotificationType.A6O.A00(str);
    }

    @Override // p000X.InterfaceC164297lu
    public void CHr(Context context, C186418px c186418px, PushProperty pushProperty, PushInfraMetaData pushInfraMetaData) {
        if (C18N.A1X(C1CO.A08(), 2342157516047131148L)) {
            Iterator it = this.A02.iterator();
            while (it.hasNext()) {
                ((HON) it.next()).CHs(c186418px, pushProperty);
            }
        }
    }

    @Override // p000X.InterfaceC164297lu
    public /* synthetic */ boolean CjR() {
        return false;
    }
}
