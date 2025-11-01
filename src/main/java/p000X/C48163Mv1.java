package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.Mv1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48163Mv1 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public InterfaceC93464Zg A04;
    public Set A05;

    public static final void A00(C48163Mv1 c48163Mv1, Set set) {
        Set set2 = c48163Mv1.A05;
        C24750yX.A0B(set2);
        synchronized (set2) {
            Iterator it = set2.iterator();
            while (it.hasNext()) {
                if (set.contains((ThreadKey) it.next())) {
                    it.remove();
                }
            }
        }
    }
}
