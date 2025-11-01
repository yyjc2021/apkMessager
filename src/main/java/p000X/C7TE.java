package p000X;

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7TE, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7TE {
    public void A00() {
        if (this instanceof ShortcutInfoCompatSaverImpl) {
            ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this;
            shortcutInfoCompatSaverImpl.A05.submit(new RunnableC50033O9p(new C0I5(), shortcutInfoCompatSaverImpl));
        }
    }

    public void A01(List list) {
        if (this instanceof ShortcutInfoCompatSaverImpl) {
            ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl = (ShortcutInfoCompatSaverImpl) this;
            ArrayList arrayListA0u = AnonymousClass001.A0u(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA0u.add(new C122095oz((C122045os) it.next()).A00());
            }
            shortcutInfoCompatSaverImpl.A05.submit(new RunnableC122115p1(new C0I5(), shortcutInfoCompatSaverImpl, arrayListA0u));
        }
    }
}
