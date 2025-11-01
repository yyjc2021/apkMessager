package com.facebook.messaging.msys.thread.xma.youtube.activity;

import android.app.PictureInPictureParams;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Rational;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36456HTr;
import p000X.AbstractC41561rs;
import p000X.AbstractC43401vU;
import p000X.AbstractC53258Q9j;
import p000X.B4Z;
import p000X.C0A7;
import p000X.C0RU;
import p000X.C187108rC;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C43411vV;
import p000X.C51413Osp;
import p000X.C51713Oyh;
import p000X.C54194Qy3;
import p000X.CKN;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class E2EEXmaYoutubePlayerScreenActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C51413Osp A01;
    public boolean A02;
    public final C273418w A03 = C273318u.A01(this, 66203);
    public final AbstractC36456HTr A04 = new C51713Oyh(this, 0);

    @NeverInline
    public static final void A1A(E2EEXmaYoutubePlayerScreenActivity e2EEXmaYoutubePlayerScreenActivity) {
        C51413Osp c51413Osp = e2EEXmaYoutubePlayerScreenActivity.A01;
        if (c51413Osp != null) {
            if (e2EEXmaYoutubePlayerScreenActivity.A00 == null) {
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            c51413Osp.A00();
        }
        e2EEXmaYoutubePlayerScreenActivity.finish();
    }

    public static final void A1B(E2EEXmaYoutubePlayerScreenActivity e2EEXmaYoutubePlayerScreenActivity, Integer num, String str, boolean z, boolean z2) {
        C54194Qy3 c54194Qy3 = new C54194Qy3();
        c54194Qy3.A00 = e2EEXmaYoutubePlayerScreenActivity;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C51413Osp c51413Osp = (C51413Osp) new ViewModelProvider(e2EEXmaYoutubePlayerScreenActivity, c54194Qy3).get(C51413Osp.class);
        if (c51413Osp != null) {
            c51413Osp.A03(num, str, new C187108rC(e2EEXmaYoutubePlayerScreenActivity, 34), z, z2);
        } else {
            c51413Osp = null;
        }
        e2EEXmaYoutubePlayerScreenActivity.A01 = c51413Osp;
        int i = B4Z.A06;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("arg_video_id", str);
        B4Z b4z = new B4Z();
        b4z.setArguments(bundleA0G);
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(e2EEXmaYoutubePlayerScreenActivity);
        c0a7A0F.A0T(b4z, B4Z.__redex_internal_original_name, R.id._name_removed__res_0x7f0b08f6);
        c0a7A0F.A06();
    }

    public static final boolean A1C(E2EEXmaYoutubePlayerScreenActivity e2EEXmaYoutubePlayerScreenActivity) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        C51413Osp c51413Osp = e2EEXmaYoutubePlayerScreenActivity.A01;
        CKN ckn = (c51413Osp == null || (mutableLiveData2 = c51413Osp.A01) == null) ? null : (CKN) mutableLiveData2.getValue();
        C51413Osp c51413Osp2 = e2EEXmaYoutubePlayerScreenActivity.A01;
        boolean zEnterPictureInPictureMode = false;
        if ((c51413Osp2 != null && (mutableLiveData = c51413Osp2.A03) != null && C18O.A1Y(mutableLiveData.getValue(), true)) || !AbstractC53258Q9j.A00(ckn) || !e2EEXmaYoutubePlayerScreenActivity.getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            return false;
        }
        C51413Osp c51413Osp3 = e2EEXmaYoutubePlayerScreenActivity.A01;
        try {
            zEnterPictureInPictureMode = e2EEXmaYoutubePlayerScreenActivity.enterPictureInPictureMode(new PictureInPictureParams.Builder().setActions(ImmutableList.m410of()).setAspectRatio(c51413Osp3 != null && c51413Osp3.A09 ? new Rational(9, 16) : new Rational(16, 9)).build());
            return zEnterPictureInPictureMode;
        } catch (IllegalStateException e) {
            C18960nH.A0H("E2EEXmaYoutubePlayerScreenActivity", "Failed to enter PIP mode", e);
            return zEnterPictureInPictureMode;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        Integer numValueOf;
        super.A31(bundle);
        this.A00 = ((C19p) C272118f.A01(66011)).A03(this);
        if (this.A02) {
            return;
        }
        this.A02 = true;
        setContentView(C01932._name_removed__res_0x7f1e026e);
        Window window = getWindow();
        if (window != null) {
            if (!AbstractC41561rs.A01(this)) {
                C43411vV.A02(window, ((MigColorScheme) C273418w.A0D(this.A03)).Abf());
            }
            AbstractC43401vU.A03(window, ((MigColorScheme) C273418w.A0D(this.A03)).Abf());
        }
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("arg_video_id");
        if (stringExtra != null) {
            boolean z = false;
            boolean booleanExtra = intent.getBooleanExtra("arg_is_youtube_shorts", false);
            if (bundle != null) {
                z = true;
                numValueOf = Integer.valueOf(bundle.getInt("saved_arg_timestamp_secs"));
            } else {
                numValueOf = null;
            }
            A1B(this, numValueOf, stringExtra, booleanExtra, z);
        }
        A5G(this.A04);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        C24750yX.A0G(configuration, 1);
        if (!z && getLifecycle().getCurrentState() == Lifecycle.State.CREATED) {
            A1A(this);
        }
        super.onPictureInPictureModeChanged(z, configuration);
    }
}
