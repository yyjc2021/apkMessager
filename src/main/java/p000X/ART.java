package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes5.dex */
public final class ART implements Runnable {
    public static final String __redex_internal_original_name = "EffectsDebugHelper$refreshEffectsList$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;

    public ART(FbUserSession fbUserSession, C273418w c273418w) {
        this.A00 = fbUserSession;
        this.A01 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C208879wF) C273418w.A0D(this.A01)).A00(this.A00);
    }
}
