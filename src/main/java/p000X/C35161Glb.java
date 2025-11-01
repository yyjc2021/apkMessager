package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.groups.threadactions.AdminActionDialogFragment;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;

/* renamed from: X.Glb */
/* loaded from: classes7.dex */
public final class C35161Glb implements InterfaceC36291HMr {

    /* renamed from: $t */
    public final int f1865$t;
    public final Object A00;

    public C35161Glb(Object obj, int i) {
        this.f1865$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36291HMr
    public void C4C(Integer num) {
        switch (this.f1865$t) {
            case 0:
                if (num == C0RG.A0j) {
                    ((C35028GjL) this.A00).A08.get();
                }
                MontageViewerFragment montageViewerFragment = ((C35028GjL) this.A00).A0A.A00.A0K;
                if (montageViewerFragment != null && (MontageViewerFragment.A09(montageViewerFragment) instanceof EWA)) {
                    MontageViewerFragment.A0V(montageViewerFragment);
                    break;
                }
                break;
            case 1:
            case 2:
            case 3:
                AdminActionDialogFragment adminActionDialogFragment = ((C33776FvX) this.A00).A00;
                adminActionDialogFragment.A0z();
                AdminActionDialogFragment.A06(adminActionDialogFragment);
                break;
            case 4:
                EGJ egj = (EGJ) this.A00;
                if (num != C0RG.A00) {
                    if (num == C0RG.A0j) {
                        EGJ.A0a(egj);
                        EGJ.A0n(egj);
                        break;
                    }
                } else {
                    EGJ.A0d(egj);
                    break;
                }
                break;
            case 5:
            case 6:
            case 7:
            default:
                DeleteThreadDialogFragment.A06(((C33836Fwe) this.A00).A00);
                break;
            case 8:
                C24750yX.A0G(num, 0);
                K4W k4w = (K4W) this.A00;
                CallerContext callerContext = K4W.A0B;
                C273418w.A0G(k4w.A06);
                break;
        }
    }
}
