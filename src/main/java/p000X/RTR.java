package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes10.dex */
public final class RTR implements Runnable {
    public static final String __redex_internal_original_name = "PostCaptureEffectsController$setFaceDetectEffect$1$onEffectLoadSuccess$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ QXU A01;
    public final /* synthetic */ C209529xi A02;

    public RTR(FbUserSession fbUserSession, QXU qxu, C209529xi c209529xi) {
        this.A01 = qxu;
        this.A02 = c209529xi;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QXU qxu = this.A01;
        qxu.A0B = this.A02;
        C273418w.A0C(QXU.A00(qxu).A00).markerPoint(5505185, "APPLY_FACE_DETECTION_EFFECT");
        C53388QEz c53388QEz = qxu.A08;
        C209529xi c209529xi = qxu.A0B;
        P1v p1v = new P1v(qxu, 2);
        C53916QiY c53916QiY = c53388QEz.A00;
        C53916QiY.A02(c53916QiY.A02, c53916QiY, c209529xi, p1v);
    }
}
