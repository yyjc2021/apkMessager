package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.3L6 */
/* loaded from: classes2.dex */
public final class C3L6 {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public D3C A03;
    public C120245ld A04;

    public static final C3L6 A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C3L6 c3l6 = new C3L6();
        c3l6.A02 = C271818c.A00(16422);
        Context contextA00 = FbInjector.A00();
        c3l6.A00 = contextA00;
        c3l6.A01 = fbUserSession;
        c3l6.A03 = (D3C) C1C7.A04(fbUserSession, 82772);
        AbstractC272018e.A05(49306);
        c3l6.A04 = new C120245ld(fbUserSession, contextA00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3l6;
    }

    public static List A01(C3L6 c3l6) {
        C121685oA c121685oA = (C121685oA) AbstractC272018e.A08(FbInjector.A00(), null, 49447);
        C120245ld c120245ld = c3l6.A04;
        SettableFuture settableFutureA0f = C18N.A0f();
        C36051h5 c36051h5 = c120245ld.A03;
        c36051h5.A01 = new C120255le(c120245ld, settableFutureA0f);
        c36051h5.A0A();
        C120275lg c120275lg = new C120275lg(settableFutureA0f);
        try {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = ((List) c120275lg.get()).iterator();
            while (it.hasNext()) {
                User userA0Z = C18N.A0Z(it);
                arrayListA0t.add(C2AA.A02(new O46(c121685oA, userA0Z, 1), C121685oA.A00(c121685oA, userA0Z), C18N.A14(c121685oA.A02)));
            }
            return (List) C1E6.A01(arrayListA0t).get();
        } catch (InterruptedException | ExecutionException e) {
            C18960nH.A0H("DirectShareChooserTargetServiceDelegate", "prefetch chooser targets failed", e);
            return AnonymousClass001.A0t();
        }
    }
}
