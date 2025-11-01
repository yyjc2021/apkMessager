package p000X;

import com.facebook.messaging.rtc.incall.impl.widgets.useractions.creating.UserActionsDialogFragment;
import com.facebook.video.subtitles.request.SubtitleDialog;

/* renamed from: X.KDo */
/* loaded from: classes8.dex */
public final class C42594KDo implements C4JB {

    /* renamed from: $t */
    public final int f2398$t;
    public final Object A00;

    public C42594KDo(Object obj, int i) {
        this.f2398$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4JB
    public final void CK3() {
        switch (this.f2398$t) {
            case 0:
                C38816IaV.A00((C38816IaV) this.A00);
                return;
            case 1:
                C41637Jkt.A00((C41637Jkt) this.A00);
                return;
            case 2:
                C38818IaX c38818IaX = (C38818IaX) this.A00;
                ((C118295hQ) C273418w.A0D(c38818IaX.A0E)).A02(c38818IaX.A06);
                K4W k4w = (K4W) C273418w.A0D(c38818IaX.A0H);
                JB9 jb9 = k4w.A01;
                if (jb9 != null) {
                    jb9.A01();
                    k4w.A01 = null;
                }
                SubtitleDialog subtitleDialog = k4w.A0A;
                if (subtitleDialog != null) {
                    subtitleDialog.A10();
                    k4w.A0A = null;
                }
                C38818IaX.A04(c38818IaX);
                return;
            case 3:
                UserActionsDialogFragment userActionsDialogFragment = (UserActionsDialogFragment) this.A00;
                C0M4 c0m4 = userActionsDialogFragment.A06;
                if (c0m4 == null) {
                    C24750yX.A0O("pictureInPictureSharedState");
                    throw C0RU.createAndThrow();
                }
                if (((C40601pw) c0m4.get()).A05()) {
                    UserActionsDialogFragment.A08(userActionsDialogFragment);
                    return;
                }
                return;
            default:
                return;
        }
    }
}
