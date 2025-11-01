package com.facebook.messaging.neue.nux.profilepic;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import p000X.AbstractC165617oR;
import p000X.AbstractC22360AkL;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93734aB;
import p000X.C06D;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18O;
import p000X.C24006BXf;
import p000X.C25462Bx0;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.CIY;
import p000X.DFH;
import p000X.InterfaceC83863v3;
import p000X.N3U;
import p000X.NMC;

/* loaded from: classes6.dex */
public final class PartialNuxConfirmPictureFragment extends NuxFragment implements InterfaceC83863v3, CallerContextable {
    public Uri A00;
    public FbUserSession A01;
    public C0M4 A02;
    public N3U A03;
    public CIY A04;
    public LithoView A05;
    public final NMC A07 = (NMC) C272118f.A01(132367);
    public final C0M4 A06 = C271818c.A00(3);
    public final C0M4 A0A = new C271918d(this, 66203);
    public final View.OnClickListener A09 = DFH.A01(this, 58);
    public final View.OnClickListener A08 = DFH.A01(this, 59);

    private void A01() {
        LithoView lithoView = this.A05;
        C24006BXf c24006BXfA05 = C25462Bx0.A05(lithoView.A0A);
        FbUserSession fbUserSession = this.A01;
        C06D.A02(fbUserSession);
        c24006BXfA05.A01.A03 = fbUserSession;
        c24006BXfA05.A02.set(1);
        MigColorScheme migColorScheme = (MigColorScheme) this.A0A.get();
        C25462Bx0 c25462Bx0 = c24006BXfA05.A01;
        c25462Bx0.A04 = migColorScheme;
        BitSet bitSet = c24006BXfA05.A02;
        bitSet.set(0);
        Uri uri = this.A00;
        if (uri == null) {
            uri = Uri.EMPTY;
        }
        c25462Bx0.A00 = uri;
        c25462Bx0.A02 = this.A09;
        bitSet.set(3);
        c25462Bx0.A01 = this.A08;
        bitSet.set(2);
        AbstractC88894Cm.A02(bitSet, c24006BXfA05.A03);
        c24006BXfA05.A0D();
        lithoView.A10(c24006BXfA05.A01);
    }

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public String A1b() {
        return "confirm_profile_picture";
    }

    @Override // com.facebook.messaging.neue.nux.NuxFragment
    public void A1c(Bundle bundle) {
        this.A01 = C18O.A0C().A05(this);
        this.A03 = (N3U) AbstractC165617oR.A0l(this, 132369);
        this.A02 = AbstractC93734aB.A0L(this.A01, 132673);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || bundle2.getBundle("com.facebook.fragment.BUNDLE_EXTRAS") == null) {
            return;
        }
        Bundle bundle3 = this.mArguments.getBundle("com.facebook.fragment.BUNDLE_EXTRAS");
        bundle3.getClass();
        this.A04 = (CIY) bundle3.getSerializable("back_action");
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "orca_nux_confirm_profile_picture";
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i != 1 || i2 != -1 || intent == null || intent.getData() == null) {
            return;
        }
        this.A00 = intent.getData();
        A01();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1047755179);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A05 = lithoViewA0Q;
        C0DX.A08(-2000767228, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("picture_uri", this.A00);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (bundle != null) {
            this.A00 = (Uri) bundle.getParcelable("picture_uri");
        } else {
            Bundle bundle2 = this.mArguments;
            if (bundle2 != null && bundle2.getBundle("com.facebook.fragment.BUNDLE_EXTRAS") != null) {
                bundle = this.mArguments.getBundle("com.facebook.fragment.BUNDLE_EXTRAS");
                this.A00 = (Uri) bundle.getParcelable("picture_uri");
            }
        }
        A01();
    }
}
