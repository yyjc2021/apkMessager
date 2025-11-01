package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.6V1 */
/* loaded from: classes4.dex */
public final class C6V1 extends EDI {
    public ThreadSummary A00;
    public MigColorScheme A01;
    public Boolean A02;
    public WeakReference A03;

    public static void A00(FbUserSession fbUserSession, C6V1 c6v1) throws Resources.NotFoundException {
        MigColorScheme migColorScheme;
        if (((EDI) c6v1).A00 == null || (migColorScheme = c6v1.A01) == null) {
            return;
        }
        C43961wV c43961wV = ((C135706Xv) c6v1.A04()).A00;
        LithoView lithoView = (LithoView) AbstractC93744aC.A09(c43961wV);
        Context contextA0B = AbstractC93734aB.A0B(lithoView);
        String strA0k = AbstractC93744aC.A0k(contextA0B.getResources(), 2132028983);
        String strA0k2 = AbstractC93744aC.A0k(contextA0B.getResources(), 2132028981);
        String strA0k3 = AbstractC93744aC.A0k(contextA0B.getResources(), 2132028982);
        C154707Kh c154707Kh = new C154707Kh();
        c154707Kh.A00 = fbUserSession;
        c154707Kh.A01 = migColorScheme;
        c154707Kh.A04 = strA0k;
        c154707Kh.A02 = strA0k2;
        c154707Kh.A03 = strA0k3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c154707Kh);
        c43961wV.A04();
    }

    public static final void A01(FbUserSession fbUserSession, C6V1 c6v1) {
        ThreadKey threadKey;
        ThreadSummary threadSummary = c6v1.A00;
        if (ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null)) {
            if (threadSummary != null && (threadKey = threadSummary.A0g) != null) {
                ((C30392ELa) ((C177708Wo) C1C7.A02(null, fbUserSession, 67866)).A03.A00.get()).A02(null, threadKey.A0w()).A01(new InterfaceC36285HMl() { // from class: X.8Wq
                    public final /* synthetic */ FbUserSession A00;
                    public final /* synthetic */ C6V1 A01;

                    public C177728Wq(FbUserSession fbUserSession2, C6V1 c6v12) {
                        c6v1 = c6v12;
                        fbUserSession = fbUserSession2;
                    }

                    @Override // p000X.InterfaceC36285HMl
                    public final void CQG(Community community) throws Resources.NotFoundException {
                        Long l;
                        if (community == null || (l = community.A0Q) == null) {
                            return;
                        }
                        long jLongValue = l.longValue();
                        C6V1 c6v12 = c6v1;
                        FbUserSession fbUserSession2 = fbUserSession;
                        if (jLongValue <= AbstractC93734aB.A07(C18P.A0P().now()) && jLongValue != -1) {
                            c6v12.A02 = C18N.A0g();
                            return;
                        }
                        Boolean bool = c6v12.A02;
                        Boolean boolA0K = AnonymousClass001.A0K();
                        if (C24750yX.areEqual(bool, boolA0K)) {
                            return;
                        }
                        c6v12.A02 = boolA0K;
                        C6V1.A00(fbUserSession2, c6v12);
                        WeakReference weakReference = c6v12.A03;
                        if (weakReference == null) {
                            C24750yX.A0O("asyncHintCardListener");
                            throw C0RU.createAndThrow();
                        }
                        C6SV c6sv = (C6SV) weakReference.get();
                        if (c6sv != null) {
                            c6sv.A00();
                        }
                    }
                });
            }
            Boolean bool = c6v12.A02;
            if (bool != null && bool.equals(true)) {
                A00(fbUserSession2, c6v12);
                return;
            }
        } else {
            c6v12.A02 = false;
        }
        Object obj = ((EDI) c6v12).A00;
        if (obj != null) {
            ((C135706Xv) obj).A00.A03();
        }
    }
}
