package com.facebook.rtc.activities;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.rtc.interfaces.RtcCallStartParams;
import p000X.AB8;
import p000X.AbstractC165627oS;
import p000X.AbstractC29061Hl;
import p000X.AbstractC76793hO;
import p000X.AnonymousClass001;
import p000X.C06D;
import p000X.C0M4;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C24K;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C79Y;

/* loaded from: classes5.dex */
public final class ZeroRatingActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C273418w A01;
    public final C273418w A05 = C273318u.A00(65780);
    public final C273418w A02 = C273518x.A00(65681);
    public final C273418w A04 = C273518x.A00(65718);
    public final C273418w A03 = C273518x.A00(16691);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA03 = AbstractC165627oS.A0L().A03(this);
        this.A00 = fbUserSessionA03;
        if (fbUserSessionA03 == null) {
            throw AnonymousClass001.A0O();
        }
        this.A01 = AbstractC29061Hl.A02(fbUserSessionA03, 66124);
        C24K c24k = (C24K) C273418w.A0D(this.A02);
        C24750yX.A0G(A2g(), 0);
        C24K.A00(AnonymousClass001.A08("com.facebook.orca.chatheads.ACTION_COLLAPSE_CHATHEADS"), c24k);
        Parcelable parcelableExtra = getIntent().getParcelableExtra(AbstractC76793hO.A00(285));
        C06D.A02(parcelableExtra);
        C24750yX.A0K(parcelableExtra, "null cannot be cast to non-null type com.facebook.rtc.interfaces.RtcCallStartParams");
        AB8 ab8 = new AB8(this, (RtcCallStartParams) parcelableExtra);
        C0M4 c0m4 = this.A05.A00;
        ((C79Y) c0m4.get()).A07(ab8, "free_messenger_rtc_interstitial", C18N.A0t(this, 2132032125), C18N.A0t(this, 2132032124));
        ((C79Y) c0m4.get()).A09(this, BH4(), null, "free_messenger_rtc_interstitial");
    }
}
