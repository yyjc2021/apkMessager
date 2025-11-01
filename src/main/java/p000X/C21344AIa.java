package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.AIa, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21344AIa implements InterfaceC22036AeY {
    public FbUserSession A00;
    public ThreadKey A01;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        ThreadKey threadKey;
        C24750yX.A0I(context, interfaceC1519178w);
        if (!C9ID.A00(6, interfaceC1519178w) || (threadKey = this.A01) == null) {
            return;
        }
        C273418w c273418wA00 = C273318u.A00(69325);
        FbUserSession fbUserSession = this.A00;
        C112715Pz c112715Pz = (C112715Pz) AbstractC29061Hl.A04(context, fbUserSession, 66406);
        if (threadKey.A15()) {
            C24750yX.A0F(c112715Pz.A01(new C187678sK(c273418wA00, this, 24), threadKey.A01));
        } else {
            ((DAO) C273418w.A0D(c273418wA00)).A04(threadKey, null);
        }
        C271918d c271918dA00 = C271918d.A00(66261);
        try {
            Uri uriA04 = C0C4.A04(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36888434723915556L));
            if (uriA04 != null) {
                ((C187228rQ) c271918dA00.get()).A04(context, uriA04, fbUserSession, C6BL.A00(threadKey));
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}
