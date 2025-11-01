package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public final class KHF implements InterfaceC44469KxB {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public ThreadKey A05;

    @Override // p000X.InterfaceC44469KxB
    public List B6P() {
        ((CFW) C273418w.A0D(this.A04)).A02 = this.A05;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new C8u8(null));
        ECH.A1J(this.A02, arrayListA0t);
        ECH.A1J(this.A04, arrayListA0t);
        ECH.A1J(this.A01, arrayListA0t);
        if (C18N.A1X(C1CO.A08(), 2342163464578023817L)) {
            ECH.A1J(this.A03, arrayListA0t);
        }
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC44469KxB
    public boolean BZV() {
        return true;
    }
}
