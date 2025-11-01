package com.facebook.messaging.communitymessaging.threadedreplies.p038qp;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.io.Serializable;
import p000X.A0O;
import p000X.A8B;
import p000X.AbstractC22351AkC;
import p000X.AbstractC26051CPu;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C205589p9;
import p000X.C22951AuO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C41681s6;
import p000X.C9MP;
import p000X.CL9;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class SidechatsQpBottomSheetFragment extends MigBottomSheetDialogFragment {
    public CL9 A01;
    public A0O A02;
    public long A00 = -1;
    public final C205589p9 A03 = new C205589p9(this);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        return new C22951AuO(90);
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        C272118f.A01(67757);
        FbUserSession fbUserSession = this.fbUserSession;
        MigColorScheme migColorSchemeA1U = A1U();
        String strA0k = C18O.A0k(C1CO.A0B(this.fbUserSession, 0), 36884607907595798L);
        String strA0k2 = C18O.A0k(C1CO.A0B(this.fbUserSession, 0), 36884607907399189L);
        int iA08 = C18N.A08(C1CO.A0B(this.fbUserSession, 0), 36603132930824842L);
        int iA082 = C18N.A08(C1CO.A0B(this.fbUserSession, 0), 36603132930759305L);
        String string = getString(2132033160);
        C24750yX.A0C(string);
        String string2 = getString(2132033162);
        C24750yX.A0C(string2);
        String string3 = getString(2132033156);
        C24750yX.A0C(string3);
        A8B a8bA00 = A8B.A00(this, 8);
        C205589p9 c205589p9 = this.A03;
        C18P.A1I(fbUserSession, migColorSchemeA1U);
        C24750yX.A0G(c205589p9, 11);
        C9MP c9mp = new C9MP();
        c9mp.A03 = fbUserSession;
        c9mp.A05 = migColorSchemeA1U;
        c9mp.A09 = strA0k;
        c9mp.A0A = strA0k2;
        c9mp.A00 = iA08;
        c9mp.A01 = iA082;
        c9mp.A08 = string;
        c9mp.A07 = string2;
        c9mp.A06 = string3;
        c9mp.A02 = a8bA00;
        c9mp.A04 = c205589p9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9mp;
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment, com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        this.A00 = requireArguments().getLong("argument_thread_key");
        Serializable serializable = requireArguments().getSerializable("argument_entry_point");
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.threadedreplies.qp.SidechatsEntryPoint");
        this.A01 = (CL9) serializable;
        A0O a0o = (A0O) C272118f.A01(69537);
        this.A02 = a0o;
        if (a0o == null) {
            str = "falcoLogger";
        } else {
            FbUserSession fbUserSession = this.fbUserSession;
            long j = this.A00;
            CL9 cl9 = this.A01;
            if (cl9 != null) {
                String str2 = cl9.parentSurface;
                C24750yX.A0H(fbUserSession, 0, str2);
                A0O.A00(a0o).A02(new CommunityMessagingLoggerModel(null, null, null, null, String.valueOf(j), null, null, "sidechat_video_nux", AbstractC22351AkC.A00(140), str2, null, null));
                super.onViewCreated(view, bundle);
                return;
            }
            str = "entryPoint";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
