package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharedalbum.nux.SharedAlbumNuxFragment;

/* loaded from: classes5.dex */
public final class A28 {
    public static final C28051Cd A07 = C1DM.A4b;
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public static final void A00(A28 a28, C28051Cd c28051Cd) {
        int iAtr = C273418w.A0B(a28.A03).Atr(c28051Cd, 0) + 1;
        C48c c48cA0A = C273418w.A0A(a28.A03);
        c48cA0A.Ck8(c28051Cd, iAtr);
        c48cA0A.commit();
    }

    public final void A01(C0X0 c0x0, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 2);
        if (c0x0 != null) {
            if (C273418w.A0B(this.A03).Atr(A07, 0) < 2) {
                SharedAlbumNuxFragment.A03.A00(c0x0, threadKey, true);
            }
        }
    }

    public final void A02(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 0);
        C28051Cd c28051CdA00 = ((C29071Hm) C273418w.A0D(this.A06)).A00("shared_album_deletion_disclosure_nux_impression_count");
        if (C273418w.A0B(this.A03).Atr(c28051CdA00, 0) < 1) {
            C273418w.A07(this.A01).A06(new AST(context, this));
            A00(this, c28051CdA00);
        }
    }
}
