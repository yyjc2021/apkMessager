package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.LBx */
/* loaded from: classes9.dex */
public final class C44914LBx {
    public final Context A00;

    public C44914LBx(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    public static final void A00(FbUserSession fbUserSession, ThreadKey threadKey, C44914LBx c44914LBx, InterfaceC165037nE interfaceC165037nE, LC1 lc1, int i) {
        ((LBl) AbstractC165627oS.A12(c44914LBx.A00, 131556)).A02(fbUserSession, threadKey, interfaceC165037nE, new C22549AnT(33, (Object) null, (Object) null, lc1), i);
    }

    public final void A01(int i) {
        LBl lBl = (LBl) AbstractC165627oS.A12(this.A00, 131556);
        ConcurrentHashMap concurrentHashMap = lBl.A0C;
        Integer numValueOf = Integer.valueOf(i);
        concurrentHashMap.remove(numValueOf);
        lBl.A0D.remove(numValueOf);
    }
}
