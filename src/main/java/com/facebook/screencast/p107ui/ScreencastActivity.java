package com.facebook.screencast.p107ui;

import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import androidx.activity.result.ActivityResult;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.screencast.ScreencastService;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC44811L6q;
import p000X.AnonymousClass001;
import p000X.C069708t;
import p000X.C071509p;
import p000X.C0M4;
import p000X.C18O;
import p000X.C19p;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48060Msu;
import p000X.C48852Nc9;
import p000X.ECG;
import p000X.ECH;
import p000X.Mv6;
import p000X.N0M;
import p000X.NHJ;
import p000X.NOJ;

/* loaded from: classes9.dex */
public final class ScreencastActivity extends FbFragmentActivity {
    public MediaProjectionManager A00;
    public final C273418w A03 = C273518x.A00(132742);
    public final C273418w A02 = C273518x.A00(132741);
    public final C273418w A01 = AbstractC22354AkF.A0C();
    public final C273418w A04 = ECG.A0O(this);
    public final C071509p A05 = AbstractC44811L6q.A0M().A08(new C48852Nc9(this, 4), this, new C069708t());
    public final C071509p A06 = AbstractC44811L6q.A0M().A08(new C48852Nc9(this, 5), this, new C069708t());

    public static final void A1A(MediaProjectionManager mediaProjectionManager, ActivityResult activityResult, ScreencastActivity screencastActivity) {
        int i = activityResult.A00;
        if (i != -1 || mediaProjectionManager == null) {
            ((N0M) C273418w.A0D(screencastActivity.A03)).A00();
            C273418w.A0G(screencastActivity.A02);
            NOJ.A01(screencastActivity);
        } else {
            Intent intent = activityResult.A01;
            if (intent == null) {
                NHJ.A02("ScreencastActivity", "Media Projection Result Data is null", null);
                ((N0M) C273418w.A0D(screencastActivity.A03)).A00();
                C273418w.A0G(screencastActivity.A02);
                NOJ.A01(screencastActivity);
            } else {
                if (Build.VERSION.SDK_INT >= 29 && screencastActivity.getApplicationInfo().targetSdkVersion >= 29) {
                    ScreencastService.A00.add(new C48060Msu(intent, mediaProjectionManager, screencastActivity));
                    ((C19p) C273418w.A0D(screencastActivity.A01)).A03(screencastActivity);
                    C273418w.A0G(screencastActivity.A02);
                    NOJ.A00(screencastActivity);
                    return;
                }
                MediaProjection mediaProjection = mediaProjectionManager.getMediaProjection(i, intent);
                if (mediaProjection == null) {
                    throw AnonymousClass001.A0O();
                }
                N0M n0m = (N0M) C273418w.A0D(screencastActivity.A03);
                n0m.A02 = true;
                n0m.A00 = mediaProjection;
                if (n0m.A01) {
                    n0m.A03.A05(mediaProjection);
                    n0m.A01 = false;
                    n0m.A02 = false;
                    n0m.A00 = null;
                }
            }
        }
        screencastActivity.finish();
    }

    public static final void A1B(MediaProjectionManager mediaProjectionManager, ScreencastActivity screencastActivity) {
        MediaProjection mediaProjection;
        boolean zCanDrawOverlays = Settings.canDrawOverlays(screencastActivity);
        C0M4 c0m4 = screencastActivity.A03.A00;
        N0M n0m = (N0M) c0m4.get();
        if (zCanDrawOverlays) {
            screencastActivity.A2g();
            n0m.A01 = true;
            if (n0m.A02 && (mediaProjection = n0m.A00) != null) {
                n0m.A03.A05(mediaProjection);
                n0m.A01 = false;
                n0m.A02 = false;
                n0m.A00 = null;
            }
            if (mediaProjectionManager != null) {
                screencastActivity.A06.A01(mediaProjectionManager.createScreenCaptureIntent());
                return;
            } else {
                ((N0M) c0m4.get()).A00();
                C273418w.A0G(screencastActivity.A02);
                NOJ.A01(screencastActivity);
            }
        } else {
            n0m.A01 = false;
            Mv6 mv6 = n0m.A03.A04;
            if (mv6 != null) {
                mv6.A03.A04 = null;
                mv6.A02.A00();
            }
            n0m.A01 = false;
            n0m.A02 = false;
            n0m.A00 = null;
        }
        screencastActivity.finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = (MediaProjectionManager) getSystemService(MediaProjectionManager.class);
        if (Settings.canDrawOverlays(this)) {
            A1B(this.A00, this);
        } else {
            AbstractC22355AkG.A1V(ECH.A0e(this.A04), C18O.A0f(this, getString(2132022450), 2132032635));
            this.A05.A01(AnonymousClass001.A08("android.settings.action.MANAGE_OVERLAY_PERMISSION"));
        }
    }
}
