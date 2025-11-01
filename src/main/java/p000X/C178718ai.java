package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.8ai */
/* loaded from: classes5.dex */
public final class C178718ai {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;

    public C178718ai(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = context;
        this.A00 = C273518x.A00(65894);
        this.A01 = C273518x.A00(67757);
    }

    public final ThreadSummary A00(ThreadKey threadKey) {
        ThreadSummary threadSummary = null;
        if (threadKey != null) {
            try {
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) ((E9N) this.A00.A00.get()).AU7(threadKey).getValue();
                if (threadSummaryDataModel != null) {
                    threadSummary = threadSummaryDataModel.A00;
                    return threadSummary;
                }
            } catch (IllegalStateException e) {
                C18960nH.A0Q("ThreadedRepliesUtils", e, "error thrown during maybeGetThreadSummaryFromRepository");
                return threadSummary;
            }
        }
        return null;
    }

    public final boolean A01(FbUserSession fbUserSession, Message message, Capabilities capabilities) {
        C118265hN c118265hNBG0;
        ImmutableList immutableListBGY;
        ThreadKey threadKey = message.A0V;
        ThreadSummary threadSummaryA00 = A00(threadKey);
        String str = message.A1f;
        if (str == null || str.equals(message.A1q)) {
            return false;
        }
        if ((threadKey != null ? threadKey.A06 : null) != C2M9.A09 || message.A0U != null) {
            return false;
        }
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        if ((interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (immutableListBGY = c118265hNBG0.BGY()) != null && immutableListBGY.contains(C6GL.A1J)) || C2A7.A0u(message) || !capabilities.A00(167)) {
            return false;
        }
        this.A01.A00.get();
        if (C113005Rn.A00(fbUserSession) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320794665567049L)) {
            return threadSummaryA00 == null || !threadSummaryA00.A0i.A17() || threadSummaryA00.A2W;
        }
        return false;
    }
}
