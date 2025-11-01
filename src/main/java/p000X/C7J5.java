package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7J5 */
/* loaded from: classes4.dex */
public abstract class C7J5 extends AbstractC878046y {
    public static final C124105sr A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C124105sr c124105sr = new C124105sr();
        c124105sr.A01 = fbUserSessionA0A;
        c124105sr.A05 = C273518x.A00(16422);
        Context contextA0D = C18N.A0D();
        c124105sr.A00 = contextA0D;
        C273418w c273418wA00 = C27791Ba.A00(contextA0D, 65619);
        c124105sr.A06 = c273418wA00;
        c124105sr.A08 = C273318u.A00(98490);
        c124105sr.A09 = C273518x.A00(16645);
        c124105sr.A07 = C273518x.A00(65648);
        C28301Dr c28301DrA0N = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(c273418wA00)), new EGR(c124105sr, 20), "com.messaging.sync.delta.handler.DeltaFolderCountHandler.pending_folder_count_change");
        c124105sr.A02 = c28301DrA0N;
        ((C29561Jx) C272118f.A01(67657)).A00(c124105sr);
        c124105sr.A04 = AbstractC29061Hl.A02(fbUserSessionA0A, 68027);
        c28301DrA0N.Cm1();
        c124105sr.A0A = ((C1ZH) C273418w.A0D(c124105sr.A09)).A00("notification_instance");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c124105sr;
    }
}
