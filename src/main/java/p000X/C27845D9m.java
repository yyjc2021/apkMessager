package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.nux.viewdata.NuxLoadingViewData;
import kotlin.jvm.functions.Function1;

/* renamed from: X.D9m */
/* loaded from: classes6.dex */
public final class C27845D9m {
    public int A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public Long A05;

    public static C27845D9m A00(C27845D9m c27845D9m, NuxLoadingViewData nuxLoadingViewData, String str) {
        A01(c27845D9m, str);
        return NuxLoadingViewData.A01(nuxLoadingViewData);
    }

    public static final void A01(C27845D9m c27845D9m, String str) {
        A02(c27845D9m, str, 13);
    }

    public static void A02(C27845D9m c27845D9m, String str, int i) {
        A03(c27845D9m, new C22481AmL(str, c27845D9m, i));
    }

    public static final void A03(C27845D9m c27845D9m, Function1 function1) {
        Long l = c27845D9m.A05;
        if (l != null) {
            function1.invoke(l);
        } else {
            C273418w.A0G(c27845D9m.A04);
        }
    }

    public final void A04(String str) {
        A02(this, str, 15);
    }
}
