package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.socialstickers.model.DisclaimerTriggerSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6jD */
/* loaded from: classes4.dex */
public final class C141246jD {
    public Function1 A00;
    public boolean A01;
    public final C273418w A02;
    public final C0K4 A03;

    public C141246jD(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = AnonymousClass016.A01(new C186568qF(fbUserSession, 30));
        this.A02 = C273318u.A00(115555);
    }

    public final void A00(DisclaimerTriggerSource disclaimerTriggerSource, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 1);
        if (this.A01 || !((C141816kF) C273418w.A0D(this.A02)).A03()) {
            return;
        }
        ((C141316jM) this.A03.getValue()).A00(new C22732Aqe(5, disclaimerTriggerSource, this, threadKey));
    }
}
