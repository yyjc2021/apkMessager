package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presence.plugins.msysreadpath.msyspresenceread.MsysPresenceReadImplementation;

/* renamed from: X.2Om */
/* loaded from: classes2.dex */
public final class C2Om {
    public MsysPresenceReadImplementation A00;
    public Object A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C4H2 A04 = C1Y9.A02;
    public final C1YE A05 = C1YE.A01;

    public C2Om(FbUserSession fbUserSession, Context context) {
        this.A02 = context;
        this.A03 = fbUserSession;
    }
}
