package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47695Mmf {
    public final NPQ A00;

    public C47695Mmf(Context context, C0X0 c0x0, FbUserSession fbUserSession, C62082rd c62082rd, ThreadKey threadKey, EBH ebh, InterfaceC164637mW interfaceC164637mW, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        NPQ npq = new NPQ();
        npq.A04 = C1Y9.A02;
        npq.A0K = C1YE.A01;
        npq.A00 = context;
        npq.A0D = threadKey;
        npq.A03 = c62082rd;
        npq.A0R = interfaceC164637mW;
        npq.A02 = fbUserSession;
        npq.A0Q = ebh;
        npq.A01 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = npq;
    }
}
