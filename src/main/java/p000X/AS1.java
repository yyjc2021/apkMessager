package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class AS1 implements Runnable {
    public static final String __redex_internal_original_name = "ThreadIdUpdatesModelHandler$checkForThreadIdChange$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ String A01;

    @NeverInline
    public AS1(FbUserSession fbUserSession, String str) {
        this.A00 = fbUserSession;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C40531pn c40531pn = (C40531pn) AbstractC29061Hl.A06(this.A00, 65715);
        ThreadKey threadKey = c40531pn.A05;
        String strValueOf = String.valueOf(threadKey != null ? AbstractC165617oR.A0j(threadKey) : null);
        String str = this.A01;
        if (str == null || str.equals(strValueOf)) {
            return;
        }
        C78343kV.A03.A05("ThreadIdUpdatesModelHandler", "Updated group thread id for call to %s", str);
        c40531pn.A04(ThreadKey.A0A(Long.parseLong(str)));
    }
}
