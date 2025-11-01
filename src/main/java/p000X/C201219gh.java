package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.9gh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201219gh {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public User A07;

    public final void A00(C0X0 c0x0, ThreadKey threadKey, Integer num) {
        if (num == C0RG.A00) {
            ((C22583Ao2) C273418w.A0D(this.A03)).A04(null, C2KN.A0W, C2KO.A1D, false);
            C273418w.A0G(this.A02);
            FbUserSession fbUserSession = this.A01;
            if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36324011596207208L)) {
                ((C27401CuO) C273418w.A0D(this.A04)).A00(c0x0, EnumC131656Hr.A0q, fbUserSession, threadKey, this.A07);
                return;
            }
        }
        ((C8VI) C273418w.A0D(this.A06)).A04(this.A00, this.A01, threadKey, this.A07, new ContextualProfileLoggingData(threadKey, RegularImmutableMap.A03, AbstractC93724aA.A00(103), "button", false));
    }
}
