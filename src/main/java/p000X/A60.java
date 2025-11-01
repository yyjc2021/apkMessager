package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class A60 {
    public final C273418w A02 = C273318u.A00(147645);
    public final C273418w A01 = C273518x.A00(66542);
    public final C273418w A00 = C273518x.A00(67365);
    public final C273418w A04 = C273318u.A00(98641);
    public final C273418w A03 = C273318u.A00(100163);
    public final C273418w A05 = C273318u.A00(67367);

    public static final boolean A00(FbUserSession fbUserSession, A60 a60, Message message, ThreadSummary threadSummary) {
        String str;
        if (C18O.A1W(threadSummary.A0c, EnumC28011By.A0Z) || C4IA.A03(message)) {
            return false;
        }
        String str2 = message.A21;
        if ((str2 != null && !"can_unsend".equals(str2)) || !A02(fbUserSession, threadSummary)) {
            return false;
        }
        ParticipantInfo participantInfo = message.A0K;
        if (participantInfo == null) {
            participantInfo = message.A0L;
        }
        if (C24750yX.areEqual(((FbUserSessionImpl) fbUserSession).A00, participantInfo != null ? participantInfo.A0G.f3830id : null) && (str = message.A1f) != null && C24750yX.A0W("mid.", 1, str)) {
            return a60.A03(message, threadSummary);
        }
        return false;
    }

    private final boolean A01(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        return !((AnonymousClass402) C273418w.A0D(this.A04)).A01(threadSummary).contains(EnumC84593wU.A0S) && ((C34331dm) C273418w.A0D(this.A00)).A03(fbUserSession, 56);
    }

    public static final boolean A02(FbUserSession fbUserSession, ThreadSummary threadSummary) {
        User userA00;
        String str = threadSummary.A25;
        return ("can_unsend".equals(str) || "deny_if_thread_contains_pau".equals(str)) && ((userA00 = ((C48332Ba) C1C7.A05(fbUserSession, 65744)).A00(C18N.A0a(AbstractC93734aB.A15(threadSummary.A0i)))) == null || !(userA00.A1i || userA00.A2B)) && threadSummary.A2W;
    }

    private final boolean A03(Message message, ThreadSummary threadSummary) {
        long jNow = ((C182788iw) C273418w.A0D(this.A01)).now() - message.A05;
        C273418w.A0G(this.A02);
        int i = threadSummary.A03;
        if (i == -1) {
            i = Integer.MAX_VALUE;
        }
        return jNow < ((long) i) * 1000;
    }

    public final boolean A04(Context context, FbUserSession fbUserSession, Message message, ThreadSummary threadSummary) {
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA0y;
        C118265hN c118265hNBG02;
        C118275hO c118275hOA0y2;
        C118285hP c118285hPA11;
        if (ThreadKey.A0i(threadSummary.A0i) && message.A08().A02 != C5QL.NONE) {
            return true;
        }
        InterfaceC22304AjR interfaceC22304AjR = message.A09;
        String strA16 = null;
        if (C24750yX.areEqual((interfaceC22304AjR == null || (c118265hNBG02 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y2 = c118265hNBG02.A0y()) == null || (c118285hPA11 = c118275hOA0y2.A11()) == null) ? null : AbstractC165607oQ.A16(c118285hPA11), "xma_live_location_sharing")) {
            if (interfaceC22304AjR != null && (c118265hNBG0 = interfaceC22304AjR.BG0()) != null && (c118275hOA0y = c118265hNBG0.A0y()) != null && (c118285hPA0y = c118275hOA0y.A0y()) != null) {
                strA16 = AbstractC165607oQ.A16(c118285hPA0y);
            }
            if (C24750yX.areEqual(strA16, "xma_live_location_sharing") && C18N.A1X(C1CO.A08(), 2342153745068918092L)) {
                return false;
            }
        }
        return ((C5TE) C273418w.A0D(this.A05)).A02(context, fbUserSession, threadSummary, null, null).A00(102);
    }

    public final boolean A05(FbUserSession fbUserSession, Message message, ThreadSummary threadSummary) {
        if (!A01(fbUserSession, threadSummary) || !A00(fbUserSession, this, message, threadSummary) || "deny_if_thread_contains_pau".equals(threadSummary.A25)) {
            return false;
        }
        AbstractC272018e.A05(67550);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 68377);
        if (C52982Xy.A00(threadSummary)) {
            c29931LmA0L.get();
        }
        return true;
    }

    public final boolean A06(FbUserSession fbUserSession, Message message, ThreadSummary threadSummary, boolean z) {
        boolean zA0i;
        String str;
        String str2;
        if (!A01(fbUserSession, threadSummary) || (!((zA0i = ThreadKey.A0i(threadSummary.A0i)) || C2TH.A04(threadSummary)) || (zA0i && !z))) {
            return false;
        }
        boolean zA03 = C4IA.A03(message);
        if (zA03 || !(((str = message.A21) == null || "deny_for_non_sender".equals(str)) && A02(fbUserSession, threadSummary) && (str2 = message.A1f) != null && C24750yX.A0W("mid.", 1, str2) && A03(message, threadSummary))) {
            return !zA03 && C2TH.A04(threadSummary) && ((C113355Tl) C273418w.A0D(this.A03)).A09(threadSummary);
        }
        return true;
    }
}
