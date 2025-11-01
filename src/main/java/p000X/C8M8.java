package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;

/* renamed from: X.8M8 */
/* loaded from: classes5.dex */
public final class C8M8 {
    public final C273418w A00;
    public final C273418w A01;
    public final C0K4 A02;
    public final FbUserSession A03;

    public C8M8(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 68177);
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 67837);
        this.A02 = AnonymousClass016.A01(new C186548qD(this, 46));
    }

    public final String A00() {
        CallParticipant callParticipant;
        String str;
        if (((Boolean) this.A02.getValue()).booleanValue()) {
            C78343kV.A03.A08("LocalCallingUser", "localCallId not provided. Falling back to RsysAppModelState.", new Object[0]);
            CallModel callModelA01 = C8QN.A01(AbstractC165637oT.A0k(this.A01));
            if (callModelA01 != null && (callParticipant = callModelA01.selfParticipant) != null && (str = callParticipant.userId) != null) {
                return str;
            }
        }
        return ((FbUserSessionImpl) this.A03).A00;
    }
}
