package com.facebook.messaging.neue.nux.profilepic;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.messaging.neue.nux.annotations.INeueNuxMilestoneFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.BitSet;
import p000X.AbstractC165617oR;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC44809L6o;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C24007BXg;
import p000X.C25412BwC;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C41681s6;
import p000X.C51p;
import p000X.CIY;
import p000X.DFH;
import p000X.InterfaceC83863v3;
import p000X.N3U;
import p000X.NMC;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class PartialNuxProfilePicFragment extends NuxFragment implements InterfaceC83863v3, INeueNuxMilestoneFragment {
    public View A00;
    public FbUserSession A01;
    public N3U A02;
    public C51p A03;
    public final NMC A07 = (NMC) C272118f.A01(132367);
    public final C0M4 A06 = new C271918d(this, 66203);
    public final View.OnClickListener A05 = DFH.A01(this, 60);
    public final View.OnClickListener A04 = DFH.A01(this, 61);

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public String A1b() {
        return "profile_pic_choice";
    }

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public void A1c(Bundle bundle) {
        this.A01 = C18O.A0C().A05(this);
        this.A02 = (N3U) AbstractC165617oR.A0l(this, 132369);
        this.A03 = (C51p) AbstractC272018e.A05(49243);
        if (((User) AbstractC272018e.A05(66265)).A0W.asBoolean(false)) {
            return;
        }
        N3U n3u = this.A02;
        AnonymousClass066.A00(this.A01);
        N3U.A00(n3u, "profile_pic_skipped_existing", null);
        this.A07.A04("profile_pic_choice", "partial_profile_pic_already_exists_skip");
        A1e(null, "nux_profile_pic_auto_skip");
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "orca_nux_profile_pic";
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1 || i != 1 || intent == null || intent.getData() == null) {
            return;
        }
        N3U n3u = this.A02;
        AnonymousClass066.A00(n3u);
        AnonymousClass066.A00(this.A01);
        N3U.A00(n3u, "profile_pic_gallery_success", null);
        this.A07.A04("profile_pic_choice", "partial_profile_pic_choose_from_gallery_success");
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("picture_uri", intent.getData());
        bundleA0G.putSerializable("back_action", CIY.CHOOSE_PROFILE_PIC);
        A1d(bundleA0G, AbstractC44809L6o.A00(95), "nux_profile_pic_choose_from_gallery");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1848948864);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A00 = lithoViewA0Q;
        C0DX.A08(434540441, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        LithoView lithoView = (LithoView) this.A00;
        C41681s6 c41681s6 = lithoView.A0A;
        C25412BwC c25412BwC = new C25412BwC();
        C24007BXg c24007BXg = new C24007BXg(c25412BwC, c41681s6, 0, 0);
        c24007BXg.A03 = new String[]{"addPhotoListener", "colorScheme", "fbUserSession", "notNowListener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c24007BXg.A02 = bitSetA1D;
        c24007BXg.A01 = c25412BwC;
        c24007BXg.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A01;
        AnonymousClass066.A00(fbUserSession);
        c24007BXg.A01.A02 = fbUserSession;
        c24007BXg.A02.set(2);
        MigColorScheme migColorScheme = (MigColorScheme) this.A06.get();
        C25412BwC c25412BwC2 = c24007BXg.A01;
        c25412BwC2.A03 = migColorScheme;
        BitSet bitSet = c24007BXg.A02;
        bitSet.set(1);
        c25412BwC2.A00 = this.A05;
        bitSet.set(0);
        c25412BwC2.A01 = this.A04;
        bitSet.set(3);
        AbstractC88894Cm.A05(bitSet, c24007BXg.A03, 4);
        c24007BXg.A0D();
        lithoView.A10(c24007BXg.A01);
    }
}
