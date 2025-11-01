package com.facebook.messaging.chatheads.plugins.core.threadmenuitem;

import android.content.Context;
import android.os.Build;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC31971Xk;
import p000X.AbstractC40721qH;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.C113635Ur;
import p000X.C113985Wj;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C272118f;
import p000X.C2P5;
import p000X.C2TH;
import p000X.C34442GSc;
import p000X.C48202Ak;
import p000X.EnumC28011By;

/* loaded from: classes7.dex */
public final class OpenChatHeadsMenuItemImplementation {
    public static final OpenChatHeadsMenuItemImplementation A00 = new OpenChatHeadsMenuItemImplementation();

    private final boolean A00(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        EnumC28011By enumC28011By = threadSummary.A0c;
        if (enumC28011By == null) {
            throw AnonymousClass001.A0O();
        }
        Capabilities capabilities = threadSummary.A13;
        Boolean boolValueOf = capabilities != null ? Boolean.valueOf(capabilities.A00(105)) : null;
        boolean zA00 = ((C113985Wj) C272118f.A01(100090)).A00(fbUserSession, threadSummary);
        if (ThreadKey.A0s(threadKeyA0b) || enumC28011By == EnumC28011By.A09 || ThreadKey.A0j(threadKeyA0b) || C18O.A1Y(boolValueOf, true)) {
            return false;
        }
        if (C2TH.A04(threadSummary)) {
            if (!C2TH.A07(threadSummary)) {
                return false;
            }
            if (!((C113635Ur) AbstractC272018e.A07(context, 98777)).A02(threadSummary) && !C18N.A1X(C1CO.A08(), 36323414595817676L)) {
                return false;
            }
        }
        return !zA00;
    }

    public static final boolean A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        ThreadKey threadKeyA00;
        boolean zA1a = AbstractC22361AkM.A1a(context, threadSummary, fbUserSession);
        AbstractC272018e.A05(98311);
        ThreadKey threadKey = threadSummary.A0i;
        if (!threadKey.A1K()) {
            if (((C48202Ak) AbstractC272018e.A07(context, 67037)).A01() && Build.VERSION.SDK_INT >= 30) {
                C34442GSc c34442GSc = (C34442GSc) AbstractC272018e.A07(context, 100091);
                if (!AbstractC40721qH.A00(context) && A00.A00(context, fbUserSession, threadSummary)) {
                    if (c34442GSc.A09(threadKey)) {
                        return zA1a;
                    }
                    if (threadSummary.A2L && threadSummary.A1Z != null && (threadKeyA00 = C2P5.A00(threadSummary, AbstractC76803hP.A01(fbUserSession))) != null) {
                        return c34442GSc.A09(threadKeyA00);
                    }
                }
            } else if (AnonymousClass001.A1U(AbstractC272018e.A07(context, 98399)) && !AbstractC31971Xk.A00(context) && A00.A00(context, fbUserSession, threadSummary)) {
                return zA1a;
            }
        }
        return false;
    }
}
