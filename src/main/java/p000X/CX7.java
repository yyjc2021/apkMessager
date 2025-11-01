package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class CX7 {
    public FbUserSession A00;
    public C273418w A01;
    public C0WF A02;
    public C0WF A03;

    public final BQK A00(String str) {
        Object next;
        Iterator it = ((Iterable) this.A02.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((BQK) next).A04, str)) {
                break;
            }
        }
        return (BQK) next;
    }
}
