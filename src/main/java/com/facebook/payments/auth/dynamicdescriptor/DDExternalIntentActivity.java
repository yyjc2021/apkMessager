package com.facebook.payments.auth.dynamicdescriptor;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.dextricks.Constants;
import com.facebook.orca.R$color.C01872;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.google.common.util.concurrent.SettableFuture;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36438HSt;
import p000X.AbstractC44810L6p;
import p000X.AbstractC47302Mfp;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C0M4;
import p000X.C1E6;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C271918d;
import p000X.C34820Gfu;
import p000X.C48145Mue;
import p000X.C49676Ntl;
import p000X.C49927O4m;
import p000X.C64352vo;
import p000X.C84793wt;
import p000X.ECF;
import p000X.HTL;

/* loaded from: classes9.dex */
public class DDExternalIntentActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public String A04;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = AbstractC36438HSt.A0Z(this);
        FbLinearLayout fbLinearLayout = new FbLinearLayout(this);
        fbLinearLayout.setGravity(17);
        fbLinearLayout.setOrientation(1);
        fbLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        setContentView(fbLinearLayout);
        Window window = getWindow();
        AnonymousClass066.A00(window);
        View decorView = window.getDecorView();
        window.setStatusBarColor(getColor(C01872._name_removed__res_0x7f1800e9));
        decorView.setSystemUiVisibility(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        String stringExtra = getIntent().getStringExtra(AbstractC76793hO.A00(363));
        if (TextUtils.isEmpty(stringExtra)) {
            finish();
        }
        this.A04 = getIntent().getStringExtra(AbstractC76793hO.A00(451));
        C34820Gfu c34820GfuA0A = ((HTL) AbstractC44810L6p.A0d(this.A01)).A0A(this, getString(2132031094));
        c34820GfuA0A.ABM();
        C48145Mue c48145Mue = (C48145Mue) AbstractC44810L6p.A0d(this.A03);
        FbUserSession fbUserSession = this.A00;
        AnonymousClass066.A00(fbUserSession);
        String str = this.A04;
        C49676Ntl c49676Ntl = new C49676Ntl(c34820GfuA0A, this);
        C64352vo c64352voA00 = C64352vo.A00(93);
        c64352voA00.A0A(stringExtra, "legacy_account_id");
        c64352voA00.A08("entrypoint", AbstractC47302Mfp.A00(str));
        C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
        c84793wtA0e.A0F(false);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA0e, 412873616736935L);
        SettableFuture settableFutureA06 = c1obA02.A06(c84793wtA0e);
        C1E6.A0C(c48145Mue.A01, new C49927O4m(c49676Ntl, c48145Mue, stringExtra, str, 2), settableFutureA06);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        this.A01 = C271918d.A00(417);
        this.A02 = AbstractC22352AkD.A0J(this, 132306);
        this.A03 = ECF.A0U(this, 132305);
    }
}
