package p000X;

import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class CZ3 {
    public LruCache A00;
    public FbUserSession A01;
    public C273418w A02;

    public final C23924BRb A00(String str) {
        C24750yX.A0G(str, 0);
        BSM bsm = (BSM) this.A00.get(str);
        if (bsm != null) {
            long jA06 = AnonymousClass001.A06();
            C273418w.A0G(this.A02);
            if (jA06 - bsm.A00 < C18N.A0B(AbstractC93734aB.A0o(this.A01, 0), 72621686461694781L)) {
                return (C23924BRb) bsm.A01;
            }
            this.A00.remove(str);
        }
        return null;
    }

    public final void A01(C23924BRb c23924BRb) {
        C24750yX.A0G(c23924BRb, 0);
        ThreadKey threadKey = c23924BRb.A0B;
        String strA15 = threadKey.A14() ? c23924BRb.A0D : AbstractC93734aB.A15(threadKey);
        if (strA15 == null) {
            throw AnonymousClass001.A0P("cache item id should not be null");
        }
        this.A00.put(strA15, new BSM(c23924BRb, 2, AnonymousClass001.A06()));
    }

    @NeverInline
    public final void A02(List list) {
        C24750yX.A0G(list, 0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            A01((C23924BRb) it.next());
        }
    }
}
