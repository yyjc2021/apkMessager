package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presence.plugins.msyswritepath.msyspresenceupdate.MsysPresenceUpdateImplementation;
import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.3Si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71973Si implements MailboxCallback {

    /* renamed from: $t */
    public final int f317$t;
    public final Object A00;
    public final boolean A01;

    public C71973Si(int i, Object obj, boolean z) {
        this.f317$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        C58162j1 c58162j1;
        FbUserSession fbUserSession;
        int i = this.f317$t;
        Object obj2 = this.A00;
        if (i != 0) {
            MYL myl = (MYL) obj2;
            c58162j1 = (C58162j1) C273418w.A0D(myl.A05);
            fbUserSession = myl.A02;
        } else {
            MsysPresenceUpdateImplementation msysPresenceUpdateImplementation = (MsysPresenceUpdateImplementation) obj2;
            c58162j1 = (C58162j1) C273418w.A0D(msysPresenceUpdateImplementation.A02);
            fbUserSession = msysPresenceUpdateImplementation.A01;
        }
        c58162j1.A04(fbUserSession, this.A01);
    }
}
