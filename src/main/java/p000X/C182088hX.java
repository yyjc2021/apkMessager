package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8hX */
/* loaded from: classes5.dex */
public final class C182088hX {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;

    public C182088hX(Context context) {
        C24750yX.A0G(context, 1);
        this.A02 = context;
        this.A00 = C273518x.A00(101072);
        this.A01 = C273318u.A00(68234);
    }

    public static final boolean A00(ThreadSummary threadSummary) {
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        return (ThreadKey.A0a(threadKey) || ThreadKey.A0m(threadKey) || ThreadKey.A0V(threadKey) || ThreadKey.A0o(threadKey) || ThreadKey.A0b(threadKey)) && !AbstractC118605iD.A01(threadSummary);
    }

    public final boolean A01(FbUserSession fbUserSession, C181488gO c181488gO, Integer num) {
        C183788kq c183788kq;
        boolean zA00;
        C24750yX.A0G(fbUserSession, 1);
        ThreadSummary threadSummary = c181488gO.A05;
        if (threadSummary != null && A00(threadSummary)) {
            Message message = c181488gO.A03;
            C24750yX.A0B(message);
            if (message.A1G.booleanValue() && !C4IA.A03(message) && !C2A7.A0V(message) && !C2A7.A0o(message) && !C24750yX.areEqual(C2A7.A0A(message), "ADMIN") && (!((C181278g2) C1C7.A05(fbUserSession, 66539)).A00(message)) && ((C6TM) C273418w.A0D(this.A01)).A00(c181488gO) != EnumC182458iJ.A03 && ((c183788kq = (C183788kq) c181488gO.A04.A00(C183788kq.class)) == null || !c183788kq.A02)) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    if (iIntValue == 4 || iIntValue == 5) {
                        zA00 = C8ZE.A00(c181488gO.A0F);
                    } else {
                        if (iIntValue != 2 && iIntValue != 3) {
                            return false;
                        }
                        zA00 = C8ZE.A01(c181488gO.A0F);
                    }
                    if (!zA00) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean A02(ThreadSummary threadSummary) {
        if (threadSummary == null || !A00(threadSummary)) {
            return false;
        }
        GLG glg = (GLG) C273418w.A0D(this.A00);
        return GLG.A00(glg, false) && C18N.A1X(AbstractC93744aC.A0L(glg.A00), 36319179758517334L);
    }
}
