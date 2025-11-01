package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.FfI */
/* loaded from: classes7.dex */
public final class C32927FfI {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;

    public final void A00(FbUserSession fbUserSession, HP7 hp7, ImmutableList immutableList, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C273418w.A0C(this.A03).markerStart(i);
        SettableFuture settableFutureA0f = C18N.A0f();
        C273418w.A0E(this.A02).execute(new HF7(fbUserSession, AbstractC29061Hl.A01(this.A00.A00.A00, fbUserSession, 65744), this, immutableList, settableFutureA0f, i));
        C273418w.A0J(this.A05, new H8L(i, 1, this, hp7), settableFutureA0f);
    }
}
