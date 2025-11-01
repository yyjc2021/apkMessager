package com.facebook.oxygen.preloads.integration.appupdates.orca;

import android.os.Bundle;
import android.preference.PreferenceScreen;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC28041Cc;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass469;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18N;
import p000X.C1E6;
import p000X.C272118f;
import p000X.C28051Cd;
import p000X.C46839MSe;
import p000X.C47787MoF;
import p000X.ECF;
import p000X.ECJ;
import p000X.LAp;
import p000X.LFk;
import p000X.LT4;
import p000X.NOl;
import p000X.ViewOnClickListenerC48815NbS;

/* loaded from: classes9.dex */
public class AppUpdatePreferenceFragment extends LT4 {
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public static final C28051Cd A0A;
    public static final C28051Cd A0B;
    public PreferenceScreen A00;
    public FbUserSession A01;
    public NOl A02;
    public C47787MoF A03;
    public C46839MSe A04;
    public ExecutorService A05;
    public final C0M4 A07 = AbstractC44811L6q.A0C();
    public final C0M4 A06 = AbstractC93744aC.A0G();

    static {
        C28051Cd c28051CdA0S = C18N.A0S(AbstractC28041Cc.A05, "messenger_auto_updates_settings/");
        A0B = c28051CdA0S;
        A0A = C18N.A0S(c28051CdA0S, "messenger_auto_updates_enabled");
        A09 = C18N.A0S(c28051CdA0S, "messenger_auto_update_notification_enabled");
        A08 = C18N.A0S(c28051CdA0S, "messenger_auto_update_complete_notification_enabled");
    }

    @Override // p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A05 = (ExecutorService) C272118f.A01(16421);
        this.A02 = (NOl) AbstractC165617oR.A0l(this, 132315);
        this.A04 = (C46839MSe) AbstractC165617oR.A0l(this, 131971);
        this.A01 = ECJ.A09(this);
        PreferenceScreen preferenceScreenCreatePreferenceScreen = super.A01.createPreferenceScreen(getContext());
        this.A00 = preferenceScreenCreatePreferenceScreen;
        A1X(preferenceScreenCreatePreferenceScreen);
        C0M4 c0m4 = this.A07;
        C1E6.A0E(LFk.A00(this, 27), C1E6.A03(LAp.A00((AnonymousClass469) c0m4.get(), this, 16), LAp.A00((AnonymousClass469) c0m4.get(), this, 17)), this.A05);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(173408199);
        super.onActivityCreated(bundle);
        Toolbar toolbar = (Toolbar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0d68);
        toolbar.A0L(R.string._name_removed__res_0x7f14000f);
        toolbar.A0P(ViewOnClickListenerC48815NbS.A00(this, 4));
        C0DX.A08(-1840980157, iA02);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1461275744);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e058e);
        C0DX.A08(-209952591, iA02);
        return viewA0C;
    }
}
