package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KCl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42565KCl implements InterfaceC44285Ku6 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ JTQ A01;
    public final /* synthetic */ C40855JVh A02;

    public C42565KCl(FbUserSession fbUserSession, JTQ jtq, C40855JVh c40855JVh) {
        this.A01 = jtq;
        this.A00 = fbUserSession;
        this.A02 = c40855JVh;
    }

    @Override // p000X.InterfaceC44285Ku6
    public void C6e(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((C122315pN) C273418w.A0D(this.A01.A02)).A00(this.A00, ((J60) it.next()).A04));
        }
        C2XC c2xcA00 = C1E6.A00(arrayListA0t);
        JTQ jtq = this.A01;
        C273418w.A0J(jtq.A04, new C28520DcA(7, this.A02, jtq, list), c2xcA00);
    }
}
