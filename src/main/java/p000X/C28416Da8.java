package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.Da8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28416Da8 implements InterfaceC30531Og {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public ThreadKey A05;
    public C2X3 A06;

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        int i;
        if (!AbstractC22360AkL.A1b(str)) {
            throw C18P.A0c(str);
        }
        C02M.A05("SelectiveSyncCommunityChannelListHandler.onCommunityChannelListVisible", 1403843581);
        try {
            long jA0w = this.A05.A0w();
            if (this.A06.A01(C18N.A0B(C22937Au9.A00(this.A02.A00), 36596260995271803L))) {
                ((C52742Wq) C273418w.A0D(this.A03)).A0G(C22388Ako.A00(this, 46), AbstractC22357AkI.A0f(this.A04).A00("951388345621219"), jA0w);
                i = -525102876;
            } else {
                i = -869458450;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-146193202);
            throw th;
        }
    }
}
