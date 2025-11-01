package p000X;

import android.app.Activity;
import android.app.Dialog;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;

/* renamed from: X.GpJ */
/* loaded from: classes7.dex */
public final class C35276GpJ implements C4JB {

    /* renamed from: $t */
    public final int f1901$t;
    public final Object A00;

    public C35276GpJ(Object obj, int i) {
        this.f1901$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4JB
    public void CK3() {
        Dialog dialog;
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog;
        switch (this.f1901$t) {
            case 0:
                FbUserSession fbUserSession = C19p.A07;
                C32828Fcv c32828Fcv = (C32828Fcv) this.A00;
                if (((C40601pw) AbstractC29061Hl.A06(C1BN.A06(c32828Fcv.A02), 68132)).A05()) {
                    if (ECH.A0J(c32828Fcv.A08).BXM()) {
                        C6W0 c6w0 = ((C135276Vx) ECH.A0J(c32828Fcv.A08)).A06;
                        FeedbackReportFragment feedbackReportFragment = c6w0.A00;
                        if (feedbackReportFragment != null) {
                            feedbackReportFragment.A1S();
                        }
                        c6w0.A00 = null;
                    }
                    DialogInterfaceC37358Hog dialogInterfaceC37358Hog2 = c32828Fcv.A01;
                    if (dialogInterfaceC37358Hog2 != null && dialogInterfaceC37358Hog2.isShowing()) {
                        DialogInterfaceC37358Hog dialogInterfaceC37358Hog3 = c32828Fcv.A01;
                        Activity activityA00 = AbstractC460220k.A00(dialogInterfaceC37358Hog3 != null ? dialogInterfaceC37358Hog3.getContext() : null);
                        if (activityA00 != null && !activityA00.isFinishing() && !activityA00.isDestroyed()) {
                            dialog = c32828Fcv.A01;
                            break;
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
                break;
            case 1:
                F32 f32 = (F32) this.A00;
                if (AbstractC165637oT.A1X(f32.A0E) && ECH.A0J(f32.A0B).BXM()) {
                    C6W0 c6w02 = ((C135276Vx) ECH.A0J(f32.A0B)).A06;
                    FeedbackReportFragment feedbackReportFragment2 = c6w02.A00;
                    if (feedbackReportFragment2 != null) {
                        feedbackReportFragment2.A1S();
                    }
                    c6w02.A00 = null;
                    return;
                }
                return;
            case 2:
                F3A f3a = (F3A) this.A00;
                f3a.A02.postValue(Boolean.valueOf(F3A.A02(f3a)));
                return;
            case 3:
                LobbyRootView lobbyRootView = (LobbyRootView) this.A00;
                if (AbstractC165637oT.A1X(lobbyRootView.A0L)) {
                    dialog = ((C32784Fbi) C273418w.A0D(lobbyRootView.A0M)).A00;
                    break;
                } else {
                    return;
                }
            default:
                GPr gPr = (GPr) this.A00;
                if (!((C40601pw) AbstractC29061Hl.A06(gPr.A02, 68132)).A05() || (dialogInterfaceC37358Hog = gPr.A01) == null) {
                    return;
                }
                dialogInterfaceC37358Hog.dismiss();
                gPr.A01 = null;
                return;
        }
        if (dialog != null) {
            dialog.dismiss();
        }
    }
}
