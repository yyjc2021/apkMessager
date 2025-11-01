package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import java.util.Iterator;

/* renamed from: X.CZs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26235CZs {
    public static final void A00(FbUserSession fbUserSession, C41681s6 c41681s6, EffectItem effectItem) {
        AbstractC93764aE.A13(fbUserSession, c41681s6, effectItem);
        C91K c91k = (C91K) C1C7.A05(fbUserSession, 66492);
        Context contextA00 = C41681s6.A00(c41681s6);
        Iterator it = c91k.A04.iterator();
        while (it.hasNext()) {
            ((InterfaceC22165Agt) it.next()).CU9(contextA00, effectItem);
        }
    }
}
