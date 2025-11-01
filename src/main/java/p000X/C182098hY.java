package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.8hY */
/* loaded from: classes5.dex */
public final class C182098hY {
    public final C273418w A00 = C273518x.A00(68362);
    public final C273418w A01 = C273318u.A00(68234);

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0081, code lost:
    
        if (r0 == false) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A00(FbUserSession fbUserSession, C181488gO c181488gO, Integer num) {
        C183818kt c183818kt;
        boolean zA00;
        C24750yX.A0G(fbUserSession, 0);
        ThreadSummary threadSummary = c181488gO.A05;
        if (threadSummary != null && ThreadKey.A0a(threadSummary.A0i)) {
            Message message = c181488gO.A03;
            C24750yX.A0B(message);
            if (EnumC113175So.A04 == message.A0C() && !C4IA.A03(message) && !C2A7.A0V(message) && !C2A7.A0o(message) && !message.A2F && !C24750yX.areEqual(C2A7.A0A(message), "ADMIN") && ((C6TM) C273418w.A0D(this.A01)).A00(c181488gO) != EnumC182458iJ.A03 && ((c183818kt = (C183818kt) c181488gO.A04.A00(C183818kt.class)) == null || !c183818kt.A02)) {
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
                }
                return C18N.A1X(C273418w.A09(this.A00), 36322443933010819L);
            }
        }
        return false;
    }
}
