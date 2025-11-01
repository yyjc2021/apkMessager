package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;

/* loaded from: classes7.dex */
public final class GwA implements S2B {

    /* renamed from: $t */
    public final int f1942$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public GwA(C34296GHa c34296GHa, C33774FvV c33774FvV, String str, String str2, int i) {
        this.f1942$t = i;
        this.A00 = c34296GHa;
        this.A01 = c33774FvV;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // p000X.S2B
    public void onClick(View view) {
        UserKey userKeyA0a;
        boolean z;
        C34678GdW c34678GdW;
        FbUserSession fbUserSession;
        ThreadKey threadKey;
        HP0 c35147GlM;
        ListenableFuture listenableFutureA00;
        int iA04;
        int i = this.f1942$t;
        C33774FvV c33774FvV = (C33774FvV) this.A01;
        String str = this.A02;
        String str2 = this.A03;
        EWI ewi = c33774FvV.A00;
        ThreadSummary threadSummary = ewi.A0C;
        if (i != 0) {
            if (threadSummary == null) {
                return;
            }
            userKeyA0a = C18N.A0a(str);
            C113355Tl c113355Tl = ewi.A07;
            if (c113355Tl != null && c113355Tl.A07(threadSummary)) {
                Preconditions.checkNotNull(ewi.A0A);
                FbUserSession fbUserSession2 = ewi.A01;
                AnonymousClass066.A00(fbUserSession2);
                long j = ewi.A0B.A04;
                iA04 = AbstractC93754aD.A04(fbUserSession2, str, 0);
                listenableFutureA00 = G0J.A00(fbUserSession2, C0RG.A00, str, "THREAD_DETAILS", j);
                C1E6.A0C(ewi.A0U, new C37818Hy0(userKeyA0a, ewi, str2, str, iA04), listenableFutureA00);
            } else if (ThreadKey.A0a(ewi.A0B)) {
                EWI.A09(ewi, str2, Arrays.asList(Long.decode(str)), true);
            } else {
                c34678GdW = (C34678GdW) ewi.A0R.get();
                fbUserSession = ewi.A01;
                AnonymousClass066.A00(fbUserSession);
                threadKey = ewi.A0B;
                c35147GlM = new C35148GlN(ewi, userKeyA0a, str2);
                z = true;
                c34678GdW.A06(fbUserSession, c35147GlM, threadKey, userKeyA0a, z);
            }
        } else {
            if (threadSummary == null) {
                return;
            }
            userKeyA0a = C18N.A0a(str);
            C113355Tl c113355Tl2 = ewi.A07;
            z = false;
            if (c113355Tl2 != null && c113355Tl2.A07(threadSummary) && ewi.A0A != null) {
                FbUserSession fbUserSession3 = ewi.A01;
                AnonymousClass066.A00(fbUserSession3);
                long j2 = ewi.A0B.A04;
                C24750yX.A0H(fbUserSession3, 0, str);
                listenableFutureA00 = G0J.A00(fbUserSession3, C0RG.A01, str, "THREAD_DETAILS", j2);
                iA04 = 1;
                C1E6.A0C(ewi.A0U, new C37818Hy0(userKeyA0a, ewi, str2, str, iA04), listenableFutureA00);
            } else if (ThreadKey.A0a(ewi.A0B)) {
                EWI.A09(ewi, str2, Arrays.asList(Long.decode(str)), false);
            } else {
                c34678GdW = (C34678GdW) ewi.A0R.get();
                fbUserSession = ewi.A01;
                AnonymousClass066.A00(fbUserSession);
                threadKey = ewi.A0B;
                c35147GlM = new C35147GlM(ewi, userKeyA0a, str2);
                c34678GdW.A06(fbUserSession, c35147GlM, threadKey, userKeyA0a, z);
            }
        }
        ewi.A0X.add(userKeyA0a);
        EWI.A07(ewi);
    }
}
