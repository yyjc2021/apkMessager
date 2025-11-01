package com.facebook.dialtone.switcher;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import java.util.BitSet;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36438HSt;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.AnonymousClass498;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18P;
import p000X.C41681s6;
import p000X.IGA;
import p000X.IU3;
import p000X.InterfaceC44082Kqn;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class DialtoneManualSwitcherNuxRedesignActivity extends FbFragmentActivity implements InterfaceC44082Kqn {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        this.A02 = AbstractC93744aC.A0F();
        this.A01 = AbstractC36436HSr.A0d();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        IU3 iu3 = new IU3();
        IGA iga = new IGA(iu3, c41681s6A0L, 0, 0);
        iga.A03 = new String[]{"fbUserSession", "flexPlusEnabled", "listener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        iga.A02 = bitSetA1D;
        iga.A00 = iu3;
        iga.A01 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iu3.A00 = this.A00;
        bitSetA1D.set(0);
        C0M4 c0m4 = this.A01;
        AnonymousClass066.A00(c0m4);
        boolean zA0S = AbstractC93734aB.A0S(c0m4).A0S();
        IU3 iu32 = iga.A00;
        iu32.A02 = zA0S;
        BitSet bitSet = iga.A02;
        bitSet.set(1);
        iu32.A01 = this;
        bitSet.set(2);
        AbstractC88894Cm.A05(bitSet, iga.A03, 3);
        iga.A0D();
        setContentView(LithoView.A03(iga.A00, c41681s6A0L));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(2095388072);
        super.onResume();
        C0M4 c0m4 = this.A02;
        AnonymousClass066.A00(c0m4);
        AbstractC22359AkK.A1Q(C18P.A0V(c0m4), C18N.A0T(((AnonymousClass498) AbstractC272018e.A05(69207)).A09));
        C0DX.A07(1425777825, iA00);
    }
}
