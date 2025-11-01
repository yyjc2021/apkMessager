package p000X;

import android.content.Context;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.DirectAddDisclosureBottomSheetFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes6.dex */
public final class DL2 implements OWU {
    public final /* synthetic */ DirectAddDisclosureBottomSheetFragment A00;

    public DL2(DirectAddDisclosureBottomSheetFragment directAddDisclosureBottomSheetFragment) {
        this.A00 = directAddDisclosureBottomSheetFragment;
    }

    @Override // p000X.OWU
    public void Bde() {
        AbstractC272018e.A05(82422);
        DirectAddDisclosureBottomSheetFragment directAddDisclosureBottomSheetFragment = this.A00;
        C27392CuF c27392CuF = DirectAddDisclosureBottomSheetFragment.A0C;
        Context contextRequireContext = directAddDisclosureBottomSheetFragment.requireContext();
        MigColorScheme migColorSchemeA1U = directAddDisclosureBottomSheetFragment.A1U();
        String strA0t = C18N.A0t(directAddDisclosureBottomSheetFragment.requireContext(), 2132019777);
        String strA0t2 = C18N.A0t(directAddDisclosureBottomSheetFragment.requireContext(), 2132019776);
        C24750yX.A0G(migColorSchemeA1U, 2);
        C23061AwO c23061AwOA00 = C23061AwO.A00(contextRequireContext, migColorSchemeA1U);
        c23061AwOA00.A0P(strA0t);
        c23061AwOA00.A0J(strA0t2);
        c23061AwOA00.A0D(DCB.A00, 2132029486);
        AbstractC22355AkG.A17(c23061AwOA00);
    }

    @Override // p000X.OWU
    public void Bdf() {
        DirectAddDisclosureBottomSheetFragment directAddDisclosureBottomSheetFragment = this.A00;
        C27392CuF c27392CuF = DirectAddDisclosureBottomSheetFragment.A0C;
        directAddDisclosureBottomSheetFragment.A06 = true;
        directAddDisclosureBottomSheetFragment.A0z();
        E7O e7o = directAddDisclosureBottomSheetFragment.A02;
        if (e7o != null) {
            e7o.BwK();
        }
    }
}
