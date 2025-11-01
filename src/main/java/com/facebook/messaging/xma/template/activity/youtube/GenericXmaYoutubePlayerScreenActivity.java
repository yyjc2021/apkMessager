package com.facebook.messaging.xma.template.activity.youtube;

import android.app.PictureInPictureParams;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Rational;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC08260Ek;
import p000X.AbstractC22357AkI;
import p000X.AbstractC36456HTr;
import p000X.AbstractC41561rs;
import p000X.AbstractC43401vU;
import p000X.AbstractC53258Q9j;
import p000X.B4W;
import p000X.C0A7;
import p000X.C0C4;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C22377Akd;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C43411vV;
import p000X.C51413Osp;
import p000X.C51713Oyh;
import p000X.C54194Qy3;
import p000X.CKN;
import p000X.InterfaceC30050E6n;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class GenericXmaYoutubePlayerScreenActivity extends FbFragmentActivity implements InterfaceC30050E6n {
    public FbUserSession A00;
    public Message A01;
    public C51413Osp A02;
    public boolean A03;
    public final C273418w A04 = C273318u.A01(this, 66203);
    public final AbstractC36456HTr A05 = new C51713Oyh(this, 2);

    public static final void A1A(Intent intent, Bundle bundle, GenericXmaYoutubePlayerScreenActivity genericXmaYoutubePlayerScreenActivity) {
        Integer numValueOf;
        String stringExtra = intent.getStringExtra("arg_video_id");
        if (stringExtra != null) {
            boolean z = false;
            boolean booleanExtra = intent.getBooleanExtra("arg_is_youtube_shorts", false);
            Parcelable parcelableExtra = intent.getParcelableExtra("arg_message");
            Parcelable.Creator creator = Message.CREATOR;
            C24750yX.A0D(creator);
            genericXmaYoutubePlayerScreenActivity.A01 = (Message) AbstractC08260Ek.A01(creator, parcelableExtra, Message.class);
            if (bundle != null) {
                z = true;
                numValueOf = Integer.valueOf(bundle.getInt("saved_arg_timestamp_secs"));
            } else {
                numValueOf = null;
            }
            A1C(genericXmaYoutubePlayerScreenActivity, numValueOf, stringExtra, booleanExtra, z);
        }
    }

    public static final void A1B(GenericXmaYoutubePlayerScreenActivity genericXmaYoutubePlayerScreenActivity) {
        C51413Osp c51413Osp = genericXmaYoutubePlayerScreenActivity.A02;
        if (c51413Osp != null) {
            if (genericXmaYoutubePlayerScreenActivity.A00 == null) {
                C24750yX.A0O("fbUserSession");
                throw C0RU.createAndThrow();
            }
            c51413Osp.A00();
        }
        genericXmaYoutubePlayerScreenActivity.finish();
    }

    public static final void A1C(GenericXmaYoutubePlayerScreenActivity genericXmaYoutubePlayerScreenActivity, Integer num, String str, boolean z, boolean z2) {
        C54194Qy3 c54194Qy3 = new C54194Qy3();
        c54194Qy3.A00 = genericXmaYoutubePlayerScreenActivity;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C51413Osp c51413Osp = (C51413Osp) new ViewModelProvider(genericXmaYoutubePlayerScreenActivity, c54194Qy3).get(C51413Osp.class);
        if (c51413Osp != null) {
            c51413Osp.A03(num, str, new C22377Akd(genericXmaYoutubePlayerScreenActivity, 1), z, z2);
        } else {
            c51413Osp = null;
        }
        genericXmaYoutubePlayerScreenActivity.A02 = c51413Osp;
        int i = B4W.A07;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("arg_video_id", str);
        B4W b4w = new B4W();
        b4w.setArguments(bundleA0G);
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(genericXmaYoutubePlayerScreenActivity);
        c0a7A0F.A0T(b4w, B4W.__redex_internal_original_name, R.id._name_removed__res_0x7f0b08f6);
        c0a7A0F.A06();
    }

    public static final void A1D(Function1 function1) {
        final C22377Akd c22377Akd = new C22377Akd(function1, 2);
        C24750yX.A0C(((ScheduledExecutorService) C272118f.A01(16427)).schedule(new Runnable() { // from class: X.RMk
            public static final String __redex_internal_original_name = "GenericXmaYoutubePlayerScreenActivity$sam$java_lang_Runnable$0";

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                c22377Akd.invoke();
            }
        }, 0L, TimeUnit.MILLISECONDS));
    }

    public static final boolean A1E(GenericXmaYoutubePlayerScreenActivity genericXmaYoutubePlayerScreenActivity) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        C51413Osp c51413Osp = genericXmaYoutubePlayerScreenActivity.A02;
        CKN ckn = (c51413Osp == null || (mutableLiveData2 = c51413Osp.A01) == null) ? null : (CKN) mutableLiveData2.getValue();
        C51413Osp c51413Osp2 = genericXmaYoutubePlayerScreenActivity.A02;
        boolean zEnterPictureInPictureMode = false;
        if ((c51413Osp2 != null && (mutableLiveData = c51413Osp2.A03) != null && C18O.A1Y(mutableLiveData.getValue(), true)) || !AbstractC53258Q9j.A00(ckn) || !genericXmaYoutubePlayerScreenActivity.getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            return false;
        }
        C51413Osp c51413Osp3 = genericXmaYoutubePlayerScreenActivity.A02;
        try {
            zEnterPictureInPictureMode = genericXmaYoutubePlayerScreenActivity.enterPictureInPictureMode(new PictureInPictureParams.Builder().setActions(ImmutableList.m410of()).setAspectRatio(c51413Osp3 != null && c51413Osp3.A09 ? new Rational(9, 16) : new Rational(16, 9)).build());
            return zEnterPictureInPictureMode;
        } catch (IllegalStateException e) {
            C18960nH.A0H("GenericXmaYoutubePlayerScreenActivity", "Failed to enter PIP mode", e);
            return zEnterPictureInPictureMode;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String queryParameter;
        super.A31(bundle);
        this.A00 = ((C19p) C272118f.A01(66011)).A03(this);
        String stringExtra = getIntent().getStringExtra(C18M.A00(467));
        if (stringExtra != null) {
            Uri uriA04 = null;
            try {
                uriA04 = C0C4.A04(stringExtra);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            Boolean boolValueOf = null;
            getIntent().putExtra("arg_video_id", uriA04 != null ? uriA04.getQueryParameter(TraceFieldType.VideoId) : null);
            Intent intent = getIntent();
            if (uriA04 != null && (queryParameter = uriA04.getQueryParameter("is_shorts")) != null) {
                boolValueOf = Boolean.valueOf(Boolean.parseBoolean(queryParameter));
            }
            intent.putExtra("arg_is_youtube_shorts", boolValueOf);
        }
        if (this.A03) {
            return;
        }
        this.A03 = true;
        setContentView(C01932._name_removed__res_0x7f1e026e);
        Window window = getWindow();
        if (window != null) {
            if (!AbstractC41561rs.A01(this)) {
                C43411vV.A02(window, ((MigColorScheme) C273418w.A0D(this.A04)).Abf());
            }
            AbstractC43401vU.A03(window, ((MigColorScheme) C273418w.A0D(this.A04)).Abf());
        }
        A1A(getIntent(), bundle, this);
        A5G(this.A05);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        C24750yX.A0G(configuration, 1);
        if (!z && getLifecycle().getCurrentState() == Lifecycle.State.CREATED) {
            A1B(this);
        }
        super.onPictureInPictureModeChanged(z, configuration);
    }
}
