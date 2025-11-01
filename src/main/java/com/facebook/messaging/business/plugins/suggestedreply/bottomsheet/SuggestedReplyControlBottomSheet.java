package com.facebook.messaging.business.plugins.suggestedreply.bottomsheet;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36439HSu;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0OO;
import p000X.C0X0;
import p000X.C18O;
import p000X.C1GB;
import p000X.C37688Hv1;
import p000X.C41681s6;
import p000X.C62112rg;
import p000X.ECJ;
import p000X.IHH;
import p000X.IU7;
import p000X.InterfaceC44436Kwe;
import p000X.JVE;
import p000X.JXV;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class SuggestedReplyControlBottomSheet extends MigBottomSheetDialogFragment {
    public C0X0 A00;
    public JXV A01;
    public InterfaceC44436Kwe A02;
    public ReplyEntry A03;
    public FbUserSession A04;

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C0OO.A01(this.A01, "mSuggestionLogger must be not null");
        C0OO.A01(this.A03, "mReplyEntry must be not null");
        JXV jxv = this.A01;
        FbUserSession fbUserSession = this.A04;
        AnonymousClass066.A00(fbUserSession);
        C62112rg c62112rgA0A = C18O.A0A(jxv.A01(), "biim_smart_suggestions_business_control_mini_menu_impression");
        if (c62112rgA0A.isSampled()) {
            AbstractC36436HSr.A1I(c62112rgA0A);
            AbstractC36439HSu.A1H(new C37688Hv1(), c62112rgA0A, fbUserSession);
            JXV.A00(c62112rgA0A, jxv);
        }
        IU7 iu7 = new IU7();
        IHH ihh = new IHH(iu7, c41681s6, 0, 0);
        ihh.A03 = new String[]{"fbUserSession", "itemClickListener", "migColorScheme", "replyEntry", "suggestionLogger"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        ihh.A02 = bitSetA1D;
        ihh.A01 = iu7;
        ihh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession2 = this.A04;
        AnonymousClass066.A00(fbUserSession2);
        ihh.A01.A00 = fbUserSession2;
        ihh.A02.set(0);
        MigColorScheme migColorSchemeA1U = A1U();
        IU7 iu72 = ihh.A01;
        iu72.A04 = migColorSchemeA1U;
        BitSet bitSet = ihh.A02;
        bitSet.set(2);
        iu72.A03 = this.A03;
        bitSet.set(3);
        iu72.A01 = this.A01;
        bitSet.set(4);
        iu72.A02 = new JVE(this);
        bitSet.set(1);
        AbstractC88894Cm.A04(bitSet, ihh.A03);
        ihh.A0D();
        return ihh.A01;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1712120050);
        super.onCreate(bundle);
        this.A04 = ECJ.A09(this);
        C0DX.A08(50532298, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1300764926);
        super.onPause();
        A0z();
        C0DX.A08(2055049234, iA02);
    }
}
