package com.facebook.messaging.omnipicker;

import android.R;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22357AkI;
import p000X.AbstractC34501e4;
import p000X.C06D;
import p000X.C0A7;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C36453HTn;
import p000X.C41161r5;
import p000X.EN4;
import p000X.EVP;
import p000X.F2m;
import p000X.FLD;
import p000X.GoS;
import p000X.InterfaceC877446q;

/* loaded from: classes7.dex */
public class OmnipickerMultiSelectActivity extends FbFragmentActivity {
    public C41161r5 A00;
    public EVP A01;
    public final InterfaceC877446q A02 = new EN4(this, 5);

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    public void A2d(Fragment fragment) {
        super.A2d(fragment);
        if (fragment instanceof EVP) {
            EVP evp = (EVP) fragment;
            this.A01 = evp;
            evp.A00 = new GoS(this);
        }
        AbstractC34501e4.A00(fragment, this.A02);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 != null) {
            c41161r5.A06();
            this.A00 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA03 = C18O.A0C().A03(this);
        this.A00 = C41161r5.A03((ViewGroup) this.A02.AVz(), BH4(), null, true);
        if (bundle == null) {
            Parcelable parcelableExtra = getIntent().getParcelableExtra("omnipicker_param");
            C06D.A02(parcelableExtra);
            M4OmnipickerParam m4OmnipickerParam = (M4OmnipickerParam) parcelableExtra;
            ArrayList arrayList = (ArrayList) getIntent().getSerializableExtra("prepicked_users");
            EVP evpA01 = EVP.A01(m4OmnipickerParam, arrayList == null ? ImmutableList.m410of() : ImmutableList.copyOf((Collection) arrayList), null);
            C41161r5 c41161r5 = this.A00;
            if (c41161r5 != null) {
                try {
                } catch (IllegalStateException e) {
                    C18960nH.A0H("OmnipickerMultiSelectActivity", "failed to check isSafeToShowOrRemoveFragment: ", e);
                }
                if (c41161r5.Baj() && (evpA01 instanceof F2m) && m4OmnipickerParam.A01 == FLD.A0B && C18N.A1X(C1CO.A08(), 36326678770769093L)) {
                    this.A00.CqG(evpA01, "OmnipickerMultiSelectActivity_fragment");
                } else {
                    C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                    c0a7A0F.A0P(evpA01, R.id.content);
                    c0a7A0F.A06();
                }
            }
        }
        ((C36453HTn) C1C7.A04(fbUserSessionA03, 115244)).A01(this);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null || !c41161r5.A07()) {
            EVP evp = this.A01;
            if (evp == null || !evp.isAdded()) {
                super.onBackPressed();
            } else {
                evp.Bqr();
            }
        }
    }
}
