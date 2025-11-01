package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;
import java.util.Set;
import java.util.Stack;

/* loaded from: classes6.dex */
public final class CX6 {
    public FbUserSession A00;
    public C273418w A01;
    public Set A02;
    public Stack A03;

    public final void A00(CLN cln) {
        this.A03.push(cln);
        Iterator it = this.A02.iterator();
        while (it.hasNext()) {
            ((C33874FxO) it.next()).A00.A0d(null, false);
        }
    }
}
