package p000X;

import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.settings.mesettings.surface.MessengerMePreferenceActivity;
import com.facebook.messaging.sharing.broadcastflow.BroadcastFlowActivity;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;
import com.google.common.base.Preconditions;

/* renamed from: X.GbJ */
/* loaded from: classes7.dex */
public final class C34546GbJ implements C0NN {

    /* renamed from: $t */
    public final int f1810$t;
    public final Object A00;

    public C34546GbJ(Object obj, int i) {
        this.f1810$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqx(Fragment fragment, boolean z) {
        if (6 - this.f1810$t == 0) {
            C24750yX.A0G(fragment, 0);
            if (fragment instanceof C56481S9t) {
                C30446ENl c30446ENl = (C30446ENl) this.A00;
                int i = c30446ENl.A00;
                int i2 = z ? i - 1 : i + 1;
                c30446ENl.A00 = i2;
                C32816Fcc c32816Fcc = c30446ENl.A04;
                if (c32816Fcc == null) {
                    C24750yX.A0O("renderer");
                    throw C0RU.createAndThrow();
                }
                c32816Fcc.A05.setVisibility(i2 == 0 ? 0 : 8);
            }
        }
    }

    @Override // p000X.C0NN
    public /* synthetic */ void Bqy(Fragment fragment, boolean z) {
    }

    @Override // p000X.C0NN
    public void onBackStackChanged() {
        boolean zA1T;
        Fragment fragmentA0D;
        switch (this.f1810$t) {
            case 0:
                F02 f02 = (F02) this.A00;
                int iA0T = f02.A0V().A0T();
                if (iA0T != 0) {
                    String str = ((C0A7) f02.A0V().A0d(iA0T - 1)).A0A;
                    if (((AbstractC56630SMn) f02).A02) {
                        ThreadViewSurfaceOptions threadViewSurfaceOptions = F02.A0G;
                        if (AbstractC29281Ij.A0B(f02.A0E, "thread_settings_fragment") && AbstractC29281Ij.A0B(str, "thread_view_fragment")) {
                            Preconditions.checkNotNull(f02.A0D);
                            new Intent();
                            F02.A03(f02);
                            f02.A0D.onActivityResult(101, -1, AbstractC76803hP.A03());
                        }
                    }
                    ThreadViewSurfaceOptions threadViewSurfaceOptions2 = F02.A0G;
                    f02.A0E = str;
                    return;
                }
                return;
            case 1:
                F02 f022 = (F02) this.A00;
                FbUserSession fbUserSession = f022.A03;
                F02.A04(f022);
                if (f022.A0A == null || !F02.A05(f022)) {
                    return;
                }
                ((C35211fZ) f022.A08.get()).A02(fbUserSession, f022.A0A, "thread", "back_stack_updated");
                return;
            case 2:
                F0B.A03((F0B) this.A00);
                return;
            case 3:
                LWD lwd = (LWD) this.A00;
                zA1T = C18O.A1T(lwd.A0V().A0T());
                fragmentA0D = ECI.A0D(lwd);
                if (fragmentA0D == null) {
                    return;
                }
                break;
            case 4:
                MessengerMePreferenceActivity messengerMePreferenceActivity = (MessengerMePreferenceActivity) this.A00;
                int iA0T2 = messengerMePreferenceActivity.BH4().A0T();
                int importantForAccessibility = messengerMePreferenceActivity.A00.getImportantForAccessibility();
                int i = iA0T2 > 1 ? 4 : 1;
                if (importantForAccessibility != i) {
                    messengerMePreferenceActivity.A00.setImportantForAccessibility(i);
                    return;
                }
                return;
            case 5:
                BroadcastFlowActivity broadcastFlowActivity = (BroadcastFlowActivity) this.A00;
                if (broadcastFlowActivity.A00 != null) {
                    int i2 = 0;
                    zA1T = false;
                    if (broadcastFlowActivity.BH4().A0T() != 0) {
                        zA1T = true;
                        i2 = 4;
                    }
                    broadcastFlowActivity.A00.setImportantForAccessibility(i2);
                    fragmentA0D = broadcastFlowActivity.A01;
                    break;
                } else {
                    return;
                }
            default:
                return;
        }
        fragmentA0D.setUserVisibleHint(!zA1T);
    }
}
