package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.91K */
/* loaded from: classes5.dex */
public final class C91K {
    public EffectItem A00;
    public boolean A01;
    public boolean A02;
    public final C273418w A03;
    public final Set A04;

    @NeverInline
    public C91K(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66075);
        this.A04 = new CopyOnWriteArraySet();
    }

    public void A00() {
        Iterator it = this.A04.iterator();
        while (it.hasNext()) {
            ((InterfaceC22165Agt) it.next()).Bvs();
        }
    }
}
