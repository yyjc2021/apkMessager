package com.facebook.messaging.threadlist.plugins.core.threadsnippet.unreadcount;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import p000X.AbstractC51402Pg;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2P5;
import p000X.C2UI;
import p000X.C30321Nd;
import p000X.C30341Nf;
import p000X.C80203nv;

/* loaded from: classes2.dex */
public final class UnreadCountSnippetImpl {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public final FbUserSession A03;

    public UnreadCountSnippetImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A01 = C273318u.A00(68822);
        this.A00 = C273318u.A00(68259);
    }

    public final C2UI A00(ThreadSummary threadSummary) throws Resources.NotFoundException {
        int i;
        Object[] objArr;
        Long lValueOf;
        C24750yX.A0G(threadSummary, 0);
        if (!C2P5.A0H(threadSummary)) {
            return null;
        }
        long j = threadSummary.A0O;
        if (j <= 1) {
            return null;
        }
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        if (!ThreadKey.A0q(threadKey) && !ThreadKey.A0o(threadKey) && !ThreadKey.A0m(threadKey) && !ThreadKey.A0b(threadKey) && !ThreadKey.A0Y(threadKey)) {
            return null;
        }
        C0M4 c0m4 = this.A00.A00;
        c0m4.get();
        if (((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621806711735128L)) != AbstractC51402Pg.A00(C0RG.A0N) && (((C30321Nd) ((C30341Nf) ((C80203nv) this.A01.A00.get()).A00.A00.get()).A01.A00.get()).A00() || !C18N.A1X(C1CO.A08(), 36313334307429409L))) {
            return null;
        }
        c0m4.get();
        long jAxI = ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72621806711800665L);
        Resources resources = this.A02.getResources();
        if (j > jAxI) {
            i = 2132034194;
            objArr = new Object[1];
            lValueOf = Long.valueOf(jAxI);
        } else {
            i = 2132034193;
            objArr = new Object[1];
            lValueOf = Long.valueOf(j);
        }
        objArr[0] = lValueOf;
        String string = resources.getString(i, objArr);
        C24750yX.A0F(string);
        C24750yX.A0G(string, 0);
        return new C2UI(string);
    }
}
