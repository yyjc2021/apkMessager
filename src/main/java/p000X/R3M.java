package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public final class R3M implements InterfaceC55903Rs5 {
    public FbUserSession A00;
    public C53396QFl A01;
    public Set A02;

    @Override // p000X.InterfaceC55903Rs5
    public void BSS() {
        Iterator it = this.A02.iterator();
        if (it.hasNext()) {
            it.next();
            throw AnonymousClass001.A0R("updateInstruction");
        }
    }

    @Override // p000X.InterfaceC55903Rs5
    public void D6j(PfZ pfZ, List list) {
    }

    @Override // p000X.InterfaceC55903Rs5
    public void DAF(String str) {
        C24750yX.A0G(str, 0);
    }

    @Override // p000X.InterfaceC55903Rs5
    public void DAG(String str) {
    }
}
