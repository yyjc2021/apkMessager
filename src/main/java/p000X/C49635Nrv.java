package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presence.plugins.msyswritepath.msyspresenceupdate.MsysPresenceUpdateImplementation;
import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.Nrv */
/* loaded from: classes9.dex */
public final class C49635Nrv implements MailboxCallback {

    /* renamed from: $t */
    public final int f2908$t;
    public final Object A00;
    public final boolean A01;

    public C49635Nrv(int i, Object obj, boolean z) {
        this.f2908$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C58162j1 c58162j1;
        FbUserSession fbUserSession;
        switch (this.f2908$t) {
            case 0:
                if (AnonymousClass001.A1U(obj)) {
                    D29.A00(((C38822Iac) this.A00).A07, "msgr_device_backup", "user_event", this.A01 ? ECE.A00(91) : "toggle_off");
                    return;
                }
                return;
            case 1:
                C46749MOd c46749MOd = (C46749MOd) obj;
                C24750yX.A0G(c46749MOd, 0);
                boolean z = c46749MOd.A00;
                C27453CvM c27453CvM = (C27453CvM) this.A00;
                boolean z2 = this.A01;
                if (z) {
                    c27453CvM.A00(z2);
                    return;
                }
                return;
            case 2:
                MsysPresenceUpdateImplementation msysPresenceUpdateImplementation = (MsysPresenceUpdateImplementation) this.A00;
                c58162j1 = (C58162j1) C273418w.A0D(msysPresenceUpdateImplementation.A02);
                fbUserSession = msysPresenceUpdateImplementation.A01;
                break;
            case 3:
                MYL myl = (MYL) this.A00;
                c58162j1 = (C58162j1) C273418w.A0D(myl.A05);
                fbUserSession = myl.A02;
                break;
            default:
                if (this.A01) {
                    C45040LLi.A01((C45040LLi) this.A00);
                    return;
                }
                return;
        }
        c58162j1.A06(fbUserSession, this.A01);
    }
}
