package com.facebook.katana.app.mainactivity;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.window.OnBackInvokedCallback;
import com.facebook.katana.app.mainactivity.FbMainActivity;
import com.facebook.messenger.app.MessengerApplication;
import com.facebook.perf.background.BackgroundStartupDetector;
import java.lang.ref.WeakReference;
import p000X.AbstractC07660Bt;
import p000X.AbstractC08940Hq;
import p000X.C08420Fg;
import p000X.C0CI;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C16320gt;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class FbMainActivity extends Activity {
    public C08420Fg A00;
    public Intent A01;
    public Bundle A02;

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        if (this.A02 != null) {
            bundle.clear();
            bundle.putAll(this.A02);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Ff] */
    static {
        AbstractC07660Bt.A00 = new Object() { // from class: X.0Ff
        };
    }

    @Override // android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        super.onBackPressed();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        C08420Fg c08420Fg;
        int iA00 = C0DX.A00(60648454);
        Application application = getApplication();
        if (application == null) {
            C24750yX.A0K(application, "null cannot be cast to non-null type com.facebook.base.app.NonBlockingApplication");
            throw C0RU.createAndThrow();
        }
        this.A00 = new C08420Fg(this, (MessengerApplication) application);
        if (C16320gt.A01(this).A4m && (c08420Fg = this.A00) != null) {
            c08420Fg.A06.setRequestedOrientation(1);
        }
        this.A01 = getIntent();
        if (bundle != null) {
            this.A02 = bundle;
        }
        C0CI.A00.add(new WeakReference(this));
        if (Build.VERSION.SDK_INT > 35 && getApplicationInfo().targetSdkVersion > 35) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, new OnBackInvokedCallback() { // from class: X.0wY
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    FbMainActivity fbMainActivity = this.A00;
                    fbMainActivity.onBackPressed();
                    fbMainActivity.finish();
                }
            });
        }
        super.onCreate(null);
        C08420Fg c08420Fg2 = this.A00;
        if (c08420Fg2 != null) {
            c08420Fg2.A03();
        }
        BackgroundStartupDetector backgroundStartupDetector = BackgroundStartupDetector.backgroundStartupDetector;
        if (backgroundStartupDetector != null) {
            backgroundStartupDetector.activityLifecycleCallbacks.onActivityCreated(this, null);
        }
        C0DX.A07(634873428, iA00);
    }

    @Override // android.app.Activity
    public void onRestart() {
        int iA00 = C0DX.A00(-1201230994);
        AbstractC08940Hq.A02(this);
        super.onRestart();
        C0DX.A07(-870339960, iA00);
    }

    @Override // android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(1964188591);
        super.onStart();
        C0CI.A01.incrementAndGet();
        C0DX.A07(-1681412058, iA00);
    }

    @Override // android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(1973764619);
        super.onStop();
        C0CI.A01.decrementAndGet();
        C0DX.A07(-1920910454, iA00);
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        AbstractC08940Hq.A03(this);
        super.onUserLeaveHint();
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
    }
}
