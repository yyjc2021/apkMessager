package com.facebook.payments.p2m.nux;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.C0RU;
import p000X.C18N;
import p000X.C24149Bb8;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.KF2;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class P2mBuyerValuePropBottomSheetActivity extends FbFragmentActivity {
    public FbUserSession A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC22361AkM.A0B(this);
        C273418w c273418wA0U = AbstractC22354AkF.A0U(this);
        P2mBottomSheetFragment p2mBottomSheetFragment = new P2mBottomSheetFragment();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        Object objA0D = C273418w.A0D(c273418wA0U);
        C24750yX.A0C(objA0D);
        MigColorScheme migColorScheme = (MigColorScheme) objA0D;
        C24750yX.A0G(migColorScheme, 2);
        C24149Bb8 c24149Bb8 = new C24149Bb8();
        c24149Bb8.A00 = fbUserSession;
        c24149Bb8.A01 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        p2mBottomSheetFragment.A00 = c24149Bb8;
        p2mBottomSheetFragment.A01 = new KF2(this);
        p2mBottomSheetFragment.A0x(BH4(), "P2mBottomSheetFragment");
    }
}
