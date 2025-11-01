package com.facebook.messaging.neue.nux;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22355AkG;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C18O;
import p000X.C24005BXe;
import p000X.C25315Bud;
import p000X.C26D;
import p000X.C26u;
import p000X.C272118f;
import p000X.C28260DSg;
import p000X.C41681s6;
import p000X.C93934aX;
import p000X.DFH;
import p000X.MXD;
import p000X.N3U;
import p000X.NMC;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class NeueNuxLearnMoreFragment extends NuxFragment {
    public FbUserSession A00;
    public LithoView A01;
    public MXD A02;
    public N3U A03;
    public NeueNuxLearnMoreViewModel A04;
    public NMC A05;

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public String A1b() {
        return "learn_more";
    }

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public void A1c(Bundle bundle) {
        this.A00 = C18O.A0C().A05(this);
        this.A02 = (MXD) AbstractC165617oR.A0l(this, 82430);
        this.A03 = (N3U) AbstractC165617oR.A0l(this, 132369);
        this.A05 = (NMC) C272118f.A01(132367);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2023057532);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && bundle2.getBundle("com.facebook.fragment.BUNDLE_EXTRAS") != null && this.mArguments.getBundle("com.facebook.fragment.BUNDLE_EXTRAS").containsKey("LEARN_MORE_VIEW_MODEL_ARG")) {
            Parcelable parcelable = this.mArguments.getBundle("com.facebook.fragment.BUNDLE_EXTRAS").getParcelable("LEARN_MORE_VIEW_MODEL_ARG");
            AnonymousClass066.A00(parcelable);
            this.A04 = (NeueNuxLearnMoreViewModel) parcelable;
        }
        AnonymousClass066.A00(this.A04);
        AnonymousClass066.A04(AnonymousClass001.A1S(getContext()));
        this.A01 = new LithoView(getContext(), (AttributeSet) null);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC165617oR.A0l(this, 66203);
        LithoView lithoView = this.A01;
        C41681s6 c41681s6 = lithoView.A0A;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
        c93934aXA0X.A2T(migColorScheme);
        c93934aXA0X.A2S(2132029450);
        c93934aXA0X.A2P();
        C28260DSg.A01(c93934aXA0X, this, 10);
        AbstractC22355AkG.A1E(c26uA01, c93934aXA0X);
        C25315Bud c25315Bud = new C25315Bud();
        C24005BXe c24005BXe = new C24005BXe(c25315Bud, c41681s6, 0, 0);
        c24005BXe.A03 = new String[]{"colorScheme", "fbUserSession", "viewModel"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c24005BXe.A02 = bitSetA1D;
        c24005BXe.A01 = c25315Bud;
        c24005BXe.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        C25315Bud c25315Bud2 = c24005BXe.A01;
        c25315Bud2.A01 = fbUserSession;
        BitSet bitSet = c24005BXe.A02;
        bitSet.set(1);
        c25315Bud2.A03 = migColorScheme;
        bitSet.set(0);
        c25315Bud2.A02 = this.A04;
        bitSet.set(2);
        c25315Bud2.A00 = DFH.A01(this, 55);
        AbstractC88894Cm.A05(bitSet, c24005BXe.A03, 3);
        c24005BXe.A0D();
        lithoView.A10(AbstractC165607oQ.A0X(c26uA01, c24005BXe.A01));
        LithoView lithoView2 = this.A01;
        C0DX.A08(186394345, iA02);
        return lithoView2;
    }
}
