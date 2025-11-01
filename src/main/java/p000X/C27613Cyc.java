package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cyc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27613Cyc {
    public final FbUserSession A00;
    public final Bundle A07;
    public final boolean A08;
    public final boolean A09;
    public final Object A06 = new Object();
    public final C273418w A04 = AbstractC93754aD.A0Q(101283);
    public final C273418w A05 = AbstractC93754aD.A0Q(67082);
    public final C273418w A02 = C273318u.A00(69401);
    public final C273418w A03 = C273318u.A00(82131);
    public final C273418w A01 = AbstractC93754aD.A0Q(66203);

    public C27613Cyc(Bundle bundle, FbUserSession fbUserSession, boolean z, boolean z2) {
        this.A00 = fbUserSession;
        this.A08 = z;
        this.A09 = z2;
        this.A07 = bundle;
    }

    public final void A00(BaseFragment baseFragment, EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel, Function0 function0, C4D0 c4d0) {
        C24750yX.A0G(c4d0, 3);
        AbstractC22356AkH.A1X(new C22448Alo(function0, null, 18), c4d0, ebOneTimeCodeRestoreViewModel.A0H);
        AbstractC22356AkH.A1X(new C22448Alo(function0, null, 19), c4d0, ebOneTimeCodeRestoreViewModel.A0S);
        AbstractC22356AkH.A1X(C22561Ang.A00(baseFragment, this, function0, null, 37), c4d0, ebOneTimeCodeRestoreViewModel.A0L);
    }

    public final void A01(BaseFragment baseFragment, String str) {
        Intent intentA01;
        C24750yX.A0I(baseFragment, str);
        if (this.A08) {
            C273418w.A0G(this.A02);
            D0U.A00(baseFragment.requireContext(), "fb-messenger-secure://encrypted_backup");
        }
        boolean z = this.A09;
        C273418w.A0G(this.A03);
        if (z) {
            intentA01 = NL1.A00(this.A07, this.A00, baseFragment, str);
            if (intentA01 == null) {
                return;
            }
        } else {
            intentA01 = NL1.A01(str, this.A07);
        }
        baseFragment.A1Y(intentA01);
    }
}
