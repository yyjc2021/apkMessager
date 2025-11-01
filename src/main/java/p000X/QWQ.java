package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes10.dex */
public final class QWQ {
    public final FbUserSession A00;
    public final /* synthetic */ QXU A01;

    public QWQ(FbUserSession fbUserSession, QXU qxu) {
        this.A01 = qxu;
        this.A00 = fbUserSession;
    }

    public static final void A00(FbUserSession fbUserSession, QWQ qwq, EffectItem effectItem, boolean z) {
        QXU qxu = qwq.A01;
        if (z) {
            QXU.A01(fbUserSession, qxu, effectItem);
            return;
        }
        qxu.A09.A00(-1);
        ((IYt) AbstractC29061Hl.A04(qxu.A00, fbUserSession, 114903)).A07(null, new ACO(fbUserSession, qxu, 2), effectItem, false);
        C273418w.A0C(QXU.A00(qxu).A00).markerPoint(5505185, "START_DOWNLOAD_FACE_DETECTION_EFFECT");
    }
}
