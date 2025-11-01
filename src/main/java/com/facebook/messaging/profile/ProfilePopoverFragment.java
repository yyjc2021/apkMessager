package com.facebook.messaging.profile;

import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.widget.popover.SimplePopoverFragment;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC165617oR;
import p000X.AbstractC40276J7v;
import p000X.AbstractC43351vP;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C19p;
import p000X.C205879pg;
import p000X.C206959rl;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27801Bb;
import p000X.C33867FxG;
import p000X.C34225GDi;
import p000X.ECE;
import p000X.EVt;
import p000X.FG0;
import p000X.InterfaceC83863v3;
import p000X.InterfaceC83873v4;
import p000X.RunnableC21505APh;

/* loaded from: classes5.dex */
public class ProfilePopoverFragment extends SimplePopoverFragment implements InterfaceC83863v3, InterfaceC83873v4 {
    public EVt A00;
    public C206959rl A01;
    public ContextualProfileLoggingData A02;
    public FbUserSession A05;
    public AbstractC40276J7v A06;
    public final C0M4 A08 = C271818c.A00(68608);
    public final C0M4 A07 = new C27801Bb(this, 100129);
    public boolean A04 = true;
    public String A03 = "";

    @Override // com.facebook.widget.popover.SimplePopoverFragment, p000X.C09Z
    public int A0w() {
        return C01942._name_removed__res_0x7f1f0307;
    }

    @Override // p000X.C09Z
    public void A0z() {
        A1S();
    }

    @Override // com.facebook.widget.popover.SimplePopoverFragment
    public AbstractC40276J7v A1R() {
        AbstractC40276J7v abstractC40276J7v = this.A06;
        if (abstractC40276J7v != null) {
            return abstractC40276J7v;
        }
        FG0 fg0 = new FG0(this);
        this.A06 = fg0;
        return fg0;
    }

    public void A1S() {
        super.A10();
        if (this.A04 && this.A02 != null) {
            C34225GDi c34225GDi = (C34225GDi) this.A07.get();
            c34225GDi.A03(this.A03, "profile_in_messenger_dismiss");
            c34225GDi.A02 = "pull_to_dismiss";
            c34225GDi.A02("entry_point", this.A02.A02);
            c34225GDi.A02("entry_point_type", this.A02.A03);
            c34225GDi.A02("is_using_litho", String.valueOf(this.A02.A04));
            AnonymousClass066.A00(this.A05);
            c34225GDi.A01();
        }
        super.A00 = 2;
        C206959rl c206959rl = this.A01;
        if (c206959rl != null) {
            C273418w.A07(c206959rl.A01.A00).A06(new RunnableC21505APh(c206959rl.A00));
        }
        ((C205879pg) this.A08.get()).A00 = false;
    }

    public void A1T() {
        EVt eVt = this.A00;
        if (eVt != null) {
            eVt.A07 = new C33867FxG(this);
            C0A7 c0a7 = new C0A7(getChildFragmentManager());
            c0a7.A0T(this.A00, AbstractC50862Ofx.A00(24), R.id._name_removed__res_0x7f0b058b);
            c0a7.A06();
            return;
        }
        EVt eVt2 = (EVt) getChildFragmentManager().A0a(AbstractC50862Ofx.A00(24));
        this.A00 = eVt2;
        if (eVt2 != null) {
            eVt2.A07 = new C33867FxG(this);
        }
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        HashMap mapA0w = AnonymousClass001.A0w();
        EVt eVt = this.A00;
        if (eVt != null) {
            mapA0w.putAll(eVt.AYu());
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return this.A00 != null ? ECE.A00(590) : XplatRemoteAsset.UNKNOWN;
    }

    @Override // com.facebook.widget.popover.SimplePopoverFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1494776080);
        super.onCreate(bundle);
        this.A05 = ((C19p) C272118f.A01(66011)).A05(this);
        setRetainInstance(true);
        if (bundle != null) {
            this.A03 = bundle.getString("PROFILE_ID", "");
            this.A04 = bundle.getBoolean("SHOULD_LOG", true);
            this.A02 = (ContextualProfileLoggingData) bundle.getParcelable("LOGGING_DATA");
        }
        C0DX.A08(-1315921194, iA02);
    }

    @Override // com.facebook.widget.popover.SimplePopoverFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(2135072514);
        super.onDestroy();
        ((C205879pg) this.A08.get()).A00 = false;
        C0DX.A08(-37020669, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(793452998);
        super.onDestroyView();
        ((C205879pg) this.A08.get()).A00 = false;
        C0DX.A08(427741679, iA02);
    }

    @Override // com.facebook.widget.popover.SimplePopoverFragment, androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-238055477);
        super.onResume();
        ((C205879pg) this.A08.get()).A00 = true;
        C0DX.A08(-2054379569, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("PROFILE_ID", this.A03);
        bundle.putBoolean("SHOULD_LOG", this.A04);
        bundle.putParcelable("LOGGING_DATA", this.A02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.mDialog == null) {
            AbstractC165617oR.A11(view, AbstractC43351vP.A06(requireContext().getColor(android.R.color.black), (int) (255.0f * 0.7f)));
        }
    }
}
