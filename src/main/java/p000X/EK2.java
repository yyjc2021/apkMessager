package p000X;

import android.content.DialogInterface;
import android.media.AudioManager;
import android.view.KeyEvent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.create.CreateGroupFragmentDialog;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class EK2 implements DialogInterface.OnKeyListener {

    /* renamed from: $t */
    public final int f1675$t;
    public final Object A00;

    @NeverInline
    public EK2(Object obj, int i) {
        this.f1675$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        switch (this.f1675$t) {
            case 0:
                if (i != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                CreateGroupFragmentDialog createGroupFragmentDialog = (CreateGroupFragmentDialog) this.A00;
                EVq eVq = createGroupFragmentDialog.A01;
                if (eVq != null && (EVq.A0B(eVq) || EVq.A0C(eVq))) {
                    return true;
                }
                AnonymousClass066.A00(createGroupFragmentDialog.A00);
                return false;
            case 1:
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) this.A00;
                boolean zA00 = ((EGk) montageViewerFragment.A1T.get()).A00(i, keyEvent);
                FbUserSession fbUserSession = montageViewerFragment.A06;
                if (fbUserSession == null) {
                    Preconditions.checkNotNull(fbUserSession);
                    throw C0RU.createAndThrow();
                }
                if (C2Pl.A00(fbUserSession)) {
                    Fragment fragmentA09 = MontageViewerFragment.A09(montageViewerFragment);
                    if (fragmentA09 instanceof EGJ) {
                        EGJ egj = (EGJ) fragmentA09;
                        C30281EGj c30281EGjA1Y = egj.A1Y();
                        if (c30281EGjA1Y != null && ((EGk) c30281EGjA1Y.A01(EGk.class)).A00(i, keyEvent)) {
                            Object systemService = egj.A0X.A00.getSystemService("audio");
                            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
                            boolean z = ((AudioManager) systemService).getStreamVolume(3) == 0;
                            EGJ.A0o(egj, z);
                            egj.A0X.A00(z);
                        }
                    }
                }
                if (zA00) {
                    return true;
                }
                return i == 4 && keyEvent.getAction() == 1 && montageViewerFragment.Bqr();
            default:
                return i == 4;
        }
    }
}
