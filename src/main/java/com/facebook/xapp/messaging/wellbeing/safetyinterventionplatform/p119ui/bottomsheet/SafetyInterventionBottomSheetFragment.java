package com.facebook.xapp.messaging.wellbeing.safetyinterventionplatform.p119ui.bottomsheet;

import android.os.Bundle;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC272018e;
import p000X.AbstractC47202MeB;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C168547uP;
import p000X.C18P;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C24924Bnd;
import p000X.C27965DGn;
import p000X.C41681s6;
import p000X.C8r4;
import p000X.C9AG;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class SafetyInterventionBottomSheetFragment extends MigBottomSheetDialogFragment {
    public C9AG A00;
    public C9AG A01;
    public String A02;
    public C1GB A03;
    public boolean A04;

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z
    public void A0z() {
        super.A0z();
        C9AG c9ag = this.A00;
        if (c9ag == null) {
            C24750yX.A0O("bottomSheetViewModel");
            throw C0RU.createAndThrow();
        }
        c9ag.A00.onClick(this.mView);
        this.A04 = true;
    }

    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        String str;
        C1GB c1gb = this.A03;
        if (c1gb != null) {
            return c1gb;
        }
        if (this.A00 != null) {
            FbUserSession fbUserSession = this.fbUserSession;
            MigColorScheme migColorSchemeA1U = A1U();
            C9AG c9ag = this.A00;
            if (c9ag != null) {
                C18P.A1I(fbUserSession, migColorSchemeA1U);
                C24924Bnd c24924Bnd = new C24924Bnd();
                c24924Bnd.A00 = fbUserSession;
                c24924Bnd.A01 = migColorSchemeA1U;
                c24924Bnd.A02 = c9ag;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A03 = c24924Bnd;
                return c24924Bnd;
            }
            str = "bottomSheetViewModel";
        } else {
            str = "component";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        C9AG c9ag;
        int iA02 = C0DX.A02(352864664);
        super.onCreate(bundle);
        C9AG c9ag2 = (C9AG) new ViewModelProvider(this, new C27965DGn()).get(C9AG.class);
        this.A00 = c9ag2;
        if (bundle != null || (c9ag = this.A01) == null) {
            A0z();
        } else {
            if (c9ag2 == null) {
                C24750yX.A0O("bottomSheetViewModel");
                throw C0RU.createAndThrow();
            }
            c9ag2.A0F = c9ag.A0F;
            c9ag2.A0D = c9ag.A0D;
            c9ag2.A0B = c9ag.A0B;
            c9ag2.A01 = C8r4.A00(this, 42);
            c9ag2.A0C = c9ag.A0C;
            c9ag2.A02 = C8r4.A00(this, 43);
            c9ag2.A00 = c9ag.A00;
            c9ag2.A03 = c9ag.A03;
            c9ag2.A04 = c9ag.A04;
            c9ag2.A05 = c9ag.A05;
            c9ag2.A09 = c9ag.A09;
            c9ag2.A06 = c9ag.A06;
            c9ag2.A0A = c9ag.A0A;
            c9ag2.A08 = c9ag.A08;
            c9ag2.A07 = c9ag.A07;
            c9ag2.A0E = c9ag.A0E;
        }
        C0DX.A08(-1440935807, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1709632155);
        super.onDestroy();
        if (!this.A04) {
            A0z();
        }
        C0DX.A08(10219698, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1907141284);
        super.onResume();
        if (C24750yX.areEqual(this.A02, AbstractC47202MeB.A00(C0RG.A0u)) && !((C168547uP) AbstractC272018e.A05(132719)).A04(this.fbUserSession, false)) {
            A0z();
        }
        C0DX.A08(768494281, iA02);
    }
}
