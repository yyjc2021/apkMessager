package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.messaging.analytics.navigation.NavigationLogs;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NL1 {
    public static final Intent A00(Bundle bundle, FbUserSession fbUserSession, AbstractNavigableFragment abstractNavigableFragment, String str) {
        Context context;
        C24750yX.A0G(fbUserSession, 0);
        FragmentActivity activity = abstractNavigableFragment.getActivity();
        if (activity == null || activity.isFinishing() || (context = abstractNavigableFragment.getContext()) == null) {
            return null;
        }
        NQE nqe = (NQE) C28231Dh.A01(context, 132370);
        ImmutableMap immutableMapA16 = ECF.A16(C18O.A0O(), "source_module", "ENCRYPTED_BACKUP_INTRODUCTION");
        NavigationLogs navigationLogs = new NavigationLogs();
        navigationLogs.A00 = immutableMapA16;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nqe.A0E(fbUserSession, new C48098Mtf(bundle, abstractNavigableFragment, navigationLogs, str));
    }

    public static final Intent A01(String str, Bundle bundle) {
        C24750yX.A0G(str, 0);
        Intent intentPutExtra = AnonymousClass001.A08(str).putExtra(AbstractC22351AkC.A00(456), bundle);
        C24750yX.A0C(intentPutExtra);
        return intentPutExtra;
    }

    public final Intent A02(Bundle bundle, FbUserSession fbUserSession, AbstractNavigableFragment abstractNavigableFragment, String str, boolean z) {
        AbstractC93754aD.A1K(fbUserSession, str);
        return z ? A00(bundle, fbUserSession, abstractNavigableFragment, str) : A01(str, bundle);
    }
}
