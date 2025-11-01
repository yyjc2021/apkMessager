package com.facebook.zero.optin.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import p000X.AbstractC272018e;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C18N;
import p000X.C18O;
import p000X.C1E6;
import p000X.C2AA;
import p000X.C2AH;
import p000X.C38085I7a;
import p000X.C5H9;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C85303yD;
import p000X.K07;
import p000X.KJ7;
import p000X.KJX;

/* loaded from: classes8.dex */
public class NativeTermsAndConditionsActivity extends FbFragmentActivity {
    public View A00;
    public ProgressBar A01;
    public FbUserSession A02;
    public FbTextView A03;
    public FbTextView A04;
    public FbTextView A05;
    public FbTextView A06;
    public LegacyNavigationBar A07;
    public C5H9 A08;
    public ListenableFuture A09;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A02 = AbstractC36438HSt.A0Z(this);
        this.A08 = (C5H9) AbstractC272018e.A07(this, 49262);
        setContentView(C01932._name_removed__res_0x7f1e0527);
        this.A06 = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b166b);
        this.A01 = (ProgressBar) A2e(R.id._name_removed__res_0x7f0b166c);
        this.A00 = A2e(R.id._name_removed__res_0x7f0b13b8);
        this.A05 = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b0642);
        this.A03 = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b040f);
        this.A04 = AbstractC36439HSu.A0Z(this, R.id._name_removed__res_0x7f0b0410);
        this.A09 = null;
        LegacyNavigationBar legacyNavigationBar = (LegacyNavigationBar) A2e(R.id._name_removed__res_0x7f0b171c);
        this.A07 = legacyNavigationBar;
        legacyNavigationBar.CwY(new K07(this, 92));
        this.A00.setVisibility(8);
        this.A01.setVisibility(0);
        KJX kjxA01 = KJX.A01(this, 39);
        C5H9 c5h9 = this.A08;
        AnonymousClass066.A00(c5h9);
        FbUserSession fbUserSession = this.A02;
        AnonymousClass066.A00(fbUserSession);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C38085I7a.class, null, "FetchZeroTermsConditionsQuery", null, "fbandroid", null, 1541956219, 0, 473812781L, 473812781L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        c5h9.A04.get();
        C85303yD c85303yDA03 = AbstractC36439HSu.A0O(fbUserSession, c84793wtA0F).A03(c84793wtA0F);
        Executor executorA14 = C18N.A14(c5h9.A05);
        C2AH c2ahA02 = C2AA.A02(new KJ7(c5h9, 16), c85303yDA03, executorA14);
        C1E6.A0E(kjxA01, c2ahA02, executorA14);
        this.A09 = c2ahA02;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-1689602039);
        super.onStop();
        ListenableFuture listenableFuture = this.A09;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
        }
        C0DX.A07(1984258751, iA00);
    }
}
