package com.facebook.messaging.encryptedbackups.nux.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.encryptedbackups.nux.viewdata.EncryptedBackupsNuxViewData;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC26376CcS;
import p000X.AbstractC272018e;
import p000X.AbstractC43031uk;
import p000X.AbstractC63382tr;
import p000X.AnonymousClass223;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C22452Als;
import p000X.C23030Avj;
import p000X.C24750yX;
import p000X.C26401Ccs;
import p000X.C272118f;
import p000X.DMR;
import p000X.EnumC25999CMt;
import p000X.EnumC26000CMu;
import p000X.GTB;
import p000X.L9D;
import p000X.NL1;

/* loaded from: classes6.dex */
public abstract class EncryptedBackupsBaseFragment extends BaseFragment {
    public GTB A00;
    public DMR A01;
    public EncryptedBackupsNuxViewData A02;
    public NL1 A03;
    public C26401Ccs A04;
    public AbstractC63382tr A05 = AbstractC22353AkE.A14();
    public AbstractC63382tr A06 = AbstractC43031uk.A00();

    public static final C23030Avj A07(EncryptedBackupsBaseFragment encryptedBackupsBaseFragment, String str, Function0 function0) {
        FbUserSession fbUserSessionA0L = C18P.A0L(encryptedBackupsBaseFragment);
        return new C23030Avj(new L9D(fbUserSessionA0L, encryptedBackupsBaseFragment, function0, str, 2), encryptedBackupsBaseFragment.A1f().AwF(), 0);
    }

    @Override // com.facebook.messaging.encryptedbackups.basefragment.BaseFragment, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        Context contextRequireContext = requireContext();
        NL1 nl1A0b = AbstractC22359AkK.A0b();
        C24750yX.A0G(nl1A0b, 0);
        this.A03 = nl1A0b;
        C26401Ccs c26401Ccs = (C26401Ccs) AbstractC272018e.A05(82133);
        C24750yX.A0G(c26401Ccs, 0);
        this.A04 = c26401Ccs;
        this.A02 = new EncryptedBackupsNuxViewData(BaseFragment.A02(this, 82377), contextRequireContext);
        EncryptedBackupsNuxViewData encryptedBackupsNuxViewDataA1q = A1q();
        AbstractC22353AkE.A1C(AbstractC22357AkI.A0G(encryptedBackupsNuxViewDataA1q.A09), encryptedBackupsNuxViewDataA1q.A04, false);
        GTB gtbA0W = AbstractC22359AkK.A0W();
        C24750yX.A0G(gtbA0W, 0);
        this.A00 = gtbA0W;
        AnonymousClass223 anonymousClass223 = (AnonymousClass223) C272118f.A01(67219);
        C24750yX.A0G(anonymousClass223, 0);
        ((BaseFragment) this).A04 = anonymousClass223;
        DMR dmrA0a = AbstractC22359AkK.A0a();
        C24750yX.A0G(dmrA0a, 0);
        this.A01 = dmrA0a;
    }

    public final DMR A1o() {
        DMR dmr = this.A01;
        if (dmr != null) {
            return dmr;
        }
        C24750yX.A0O("restoreFlowLogger");
        throw C0RU.createAndThrow();
    }

    public final EnumC25999CMt A1p() {
        EnumC25999CMt enumC25999CMtValueOf;
        if (A1a().getBoolean("is_from_deep_link")) {
            EnumC25999CMt enumC25999CMtA00 = AbstractC26376CcS.A00(A1a().getString("entry_point_key"));
            return enumC25999CMtA00 == null ? EnumC25999CMt.A0S : enumC25999CMtA00;
        }
        if (A1n()) {
            return EnumC25999CMt.A0L;
        }
        String string = A1a().getString("entry_point_key");
        return (string == null || (enumC25999CMtValueOf = EnumC25999CMt.valueOf(string)) == null) ? EnumC25999CMt.A0Y : enumC25999CMtValueOf;
    }

    public final EncryptedBackupsNuxViewData A1q() {
        EncryptedBackupsNuxViewData encryptedBackupsNuxViewData = this.A02;
        if (encryptedBackupsNuxViewData != null) {
            return encryptedBackupsNuxViewData;
        }
        C24750yX.A0O("encryptedBackupsNuxViewData");
        throw C0RU.createAndThrow();
    }

    public final NL1 A1r() {
        NL1 nl1 = this.A03;
        if (nl1 != null) {
            return nl1;
        }
        C24750yX.A0O("intentBuilder");
        throw C0RU.createAndThrow();
    }

    public final void A1s() {
        A1l(C18N.A0t(requireContext(), 2132031769), C18N.A0t(requireContext(), 2132031768), C18N.A0t(requireContext(), 2132031767), C18N.A0t(requireContext(), 2132031766), C22452Als.A00(this, 5), C22452Als.A00(this, 6));
    }

    public final void A1t(Bundle bundle, EnumC26000CMu enumC26000CMu) {
        Bundle bundleA0C = AbstractC22356AkH.A0C(bundle, 1);
        bundleA0C.putAll(bundle);
        bundleA0C.putBoolean("is_nux_flow", A1n());
        if (A1n()) {
            A1u(enumC26000CMu.key, bundleA0C);
        } else {
            A1r();
            A1Y(NL1.A01(enumC26000CMu.key, bundleA0C));
        }
    }

    @NeverInline
    public final void A1u(String str, Bundle bundle) {
        A1r();
        Intent intentA00 = NL1.A00(bundle, A1b(), this, str);
        if (intentA00 != null) {
            A1Y(intentA00);
        }
    }
}
