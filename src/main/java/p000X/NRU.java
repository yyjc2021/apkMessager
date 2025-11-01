package p000X;

import android.os.IBinder;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final /* synthetic */ class NRU implements IBinder.DeathRecipient {
    public /* synthetic */ NFU A00;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        NFU nfu = this.A00;
        C46918MWg c46918MWg = nfu.A06;
        c46918MWg.A00("reportBinderDeath", C18N.A1Z());
        nfu.A08.get();
        c46918MWg.A00("%s : Binder has died.", "IntegrityService");
        List list = nfu.A09;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((OG9) it.next()).A00(AbstractC44813L6s.A08("IntegrityService"));
        }
        list.clear();
        NFU.A00(nfu);
    }
}
