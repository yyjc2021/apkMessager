package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.TmB, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59319TmB implements U8a {
    public TCC A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SOO) {
            SOO soo = (SOO) abstractC57240SjS;
            TCC tcc = this.A00;
            String str = soo.A00;
            String str2 = soo.A01;
            C58382TCi c58382TCi = new C58382TCi(u8u, soo, this);
            FbUserSession fbUserSessionA01 = C1BN.A01();
            SettableFuture settableFutureA01 = AbstractC93754aD.A0P(tcc.A00, fbUserSessionA01).A01(str, str2);
            C1E6.A0C(tcc.A01, new C59393Tna(3, tcc, fbUserSessionA01, c58382TCi), settableFutureA01);
        }
    }
}
