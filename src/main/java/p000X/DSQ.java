package p000X;

import androidx.fragment.app.Fragment;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.settings.mesettings.surface.MessengerMePreferenceActivity;
import com.facebook.messaging.storagemanagement.threadmanager.fragment.ThreadManagerSeeAllFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;

/* loaded from: classes6.dex */
public final class DSQ implements C4KZ {

    /* renamed from: $t */
    public final int f1315$t;
    public final Object A00;

    public DSQ(Object obj, int i) {
        this.f1315$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4KZ
    public final void CRb() {
        switch (this.f1315$t) {
            case 0:
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A00;
                MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(deletionFlowFragment);
                MigColorScheme migColorScheme = deletionFlowFragment.A07;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorSchemeA0V)) {
                        return;
                    }
                    deletionFlowFragment.A07 = migColorSchemeA0V;
                    DeletionFlowFragment.A01(deletionFlowFragment);
                    return;
                }
                break;
            case 1:
                MessengerMePreferenceActivity messengerMePreferenceActivity = (MessengerMePreferenceActivity) this.A00;
                MigColorScheme migColorScheme2 = (MigColorScheme) AbstractC272018e.A07(messengerMePreferenceActivity, 66203);
                C0M4 c0m4 = messengerMePreferenceActivity.A03;
                C06D.A02(c0m4);
                c0m4.get();
                Preconditions.checkNotNull(messengerMePreferenceActivity.A01);
                C30605EVv.A03(messengerMePreferenceActivity.A04);
                MessengerMePreferenceActivity.A1A(messengerMePreferenceActivity, migColorScheme2);
                C18P.A11(messengerMePreferenceActivity.A05, migColorScheme2);
                return;
            case 2:
                Fragment fragment = (Fragment) this.A00;
                C0A7 c0a7A0H = AbstractC22353AkE.A0H(fragment);
                c0a7A0H.A0J(fragment);
                c0a7A0H.A09();
                C0A7 c0a7A0H2 = AbstractC22353AkE.A0H(fragment);
                c0a7A0H2.A0I(fragment);
                c0a7A0H2.A09();
                return;
            default:
                ThreadManagerSeeAllFragment threadManagerSeeAllFragment = (ThreadManagerSeeAllFragment) this.A00;
                MigColorScheme migColorSchemeA0V2 = AbstractC22361AkM.A0V(threadManagerSeeAllFragment);
                MigColorScheme migColorScheme3 = threadManagerSeeAllFragment.A04;
                if (migColorScheme3 != null) {
                    if (migColorScheme3.equals(migColorSchemeA0V2)) {
                        return;
                    }
                    threadManagerSeeAllFragment.A04 = migColorSchemeA0V2;
                    ThreadManagerSeeAllFragment.A01(threadManagerSeeAllFragment);
                    return;
                }
                break;
        }
        AbstractC22352AkD.A15();
        throw C0RU.createAndThrow();
    }
}
