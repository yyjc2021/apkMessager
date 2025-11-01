package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* loaded from: classes7.dex */
public final class HAA implements Runnable {
    public static final String __redex_internal_original_name = "HiddenUsersFragmentController$fetchBlockedUsers$1";
    public final /* synthetic */ C32818Fcf A00;

    public HAA(C32818Fcf c32818Fcf) {
        this.A00 = c32818Fcf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImmutableList immutableListCopyOf;
        ImmutableList immutableListA00;
        C32818Fcf c32818Fcf = this.A00;
        FbUserSession fbUserSession = c32818Fcf.A01;
        C57792iM c57792iM = ((C57772iK) AbstractC29061Hl.A04(c32818Fcf.A00, fbUserSession, 99682)).A05;
        synchronized (c57792iM) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C57792iM.A01(c57792iM);
            Set set = c57792iM.A00;
            if (set == null) {
                immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
            } else {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    C18N.A1L((CharSequence) it.next(), arrayListA0t);
                }
                immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
            }
            C24750yX.A0C(immutableListCopyOf);
        }
        try {
            immutableListA00 = ((C22491AmV) C273418w.A0D(c32818Fcf.A06)).A00(fbUserSession, immutableListCopyOf);
        } catch (InterruptedException | ExecutionException e) {
            C18960nH.A0H("HiddenUsersFragmentController", "Query to get a list hidden users failed: %s", e);
            immutableListA00 = null;
        }
        c32818Fcf.A03.A04(new HC5(c32818Fcf, immutableListA00));
    }
}
