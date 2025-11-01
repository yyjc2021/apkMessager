package com.facebook.base.app;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import p000X.AbstractC08940Hq;
import p000X.C07A;
import p000X.C0DX;
import p000X.C24750yX;

/* loaded from: classes.dex */
public abstract class SplashScreenActivity extends Activity {
    public int A00;
    public long A01;
    public long A02;
    public boolean A03;
    public boolean A04;

    public static final void A00(final ViewTreeObserver viewTreeObserver, final SplashScreenActivity splashScreenActivity) {
        viewTreeObserver.addOnDrawListener(new ViewTreeObserver.OnDrawListener() { // from class: X.0dE
            public boolean A00;

            @Override // android.view.ViewTreeObserver.OnDrawListener
            public void onDraw() {
                if (!this.A00) {
                    splashScreenActivity.A03 = true;
                    Handler handlerA09 = AnonymousClass001.A09();
                    final ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                    handlerA09.post(new Runnable() { // from class: X.0dD
                        public static final String __redex_internal_original_name = "SplashScreenActivity$Api16Utils$arrangeDrawNotification$1$onDraw$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            viewTreeObserver2.removeOnDrawListener(this);
                        }
                    });
                }
                this.A00 = true;
            }
        });
    }

    @Override // android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        Context applicationContext = super.getApplicationContext().getApplicationContext();
        C24750yX.A0C(applicationContext);
        return applicationContext;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View decorView = getWindow().getDecorView();
        C24750yX.A0C(decorView);
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        C24750yX.A0C(viewTreeObserver);
        A00(viewTreeObserver, this);
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        setResult(1062849428);
        super.onBackPressed();
        C07A.A0Y.A01().A0Q = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0071, code lost:
    
        if (isFinishing() != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
    
        r10.A00 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        if (r1 != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (isFinishing() != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (getIntent() == null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0084, code lost:
    
        p000X.C24750yX.A0C(getIntent());
        setIntent(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x008e, code lost:
    
        p000X.C0DX.A07(2009630515, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0094, code lost:
    
        return;
     */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        boolean z;
        int iA00 = C0DX.A00(-1048628720);
        super.onCreate(null);
        Intent intent = getIntent();
        this.A02 = intent.getLongExtra("com.facebook.base.app.splashId", 0L);
        this.A01 = intent.getLongExtra("com.facebook.base.app.rhaId", 0L);
        C07A c07aA01 = C07A.A0Y.A01();
        C24750yX.A09(this);
        long j = this.A02;
        long j2 = this.A01;
        c07aA01.A0T.remove(Long.valueOf(j));
        Iterator it = c07aA01.A0V.iterator();
        C24750yX.A0C(it);
        while (true) {
            if (!it.hasNext()) {
                finish();
                overridePendingTransition(0, R.anim.fade_out);
                z = false;
                break;
            }
            Object next = it.next();
            C24750yX.A0C(next);
            if (((RedirectHackActivity) next).A00 == j2) {
                ArrayList arrayList = c07aA01.A0U;
                synchronized (arrayList) {
                    arrayList.add(this);
                }
                z = true;
                break;
            }
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        int iA00 = C0DX.A00(-1340489811);
        this.A00 = 0;
        C07A c07aA01 = C07A.A0Y.A01();
        C24750yX.A09(this);
        ArrayList arrayList = c07aA01.A0U;
        synchronized (arrayList) {
            arrayList.remove(this);
        }
        super.onDestroy();
        C0DX.A07(-147085439, iA00);
    }

    @Override // android.app.Activity
    public void onPause() {
        int iA00 = C0DX.A00(1688926624);
        this.A00 = 2;
        C07A c07aA01 = C07A.A0Y.A01();
        C24750yX.A0K(getApplication(), "null cannot be cast to non-null type com.facebook.base.app.SplashHacks.SplashHacksApplication");
        c07aA01.A0C++;
        super.onPause();
        C0DX.A07(675034844, iA00);
    }

    @Override // android.app.Activity
    public void onRestart() {
        int iA00 = C0DX.A00(58502865);
        AbstractC08940Hq.A02(this);
        super.onRestart();
        C07A.A0Y.A01().A0D++;
        C0DX.A07(-1502854444, iA00);
    }

    @Override // android.app.Activity
    public void onResume() {
        int iA00 = C0DX.A00(-1587993587);
        super.onResume();
        this.A00 = 3;
        C07A.A0Y.A01();
        C24750yX.A0K(getApplication(), "null cannot be cast to non-null type com.facebook.base.app.SplashHacks.SplashHacksApplication");
        C0DX.A07(-1562040553, iA00);
    }

    @Override // android.app.Activity
    public void onStart() {
        int iA00 = C0DX.A00(472043040);
        super.onStart();
        this.A00 = 2;
        C07A.A0Y.A01();
        C24750yX.A0K(getApplication(), "null cannot be cast to non-null type com.facebook.base.app.SplashHacks.SplashHacksApplication");
        C0DX.A07(-1758357729, iA00);
    }

    @Override // android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(-1540660584);
        this.A00 = 1;
        this.A04 = true;
        super.onStop();
        C07A c07aA01 = C07A.A0Y.A01();
        C24750yX.A0K(getApplication(), "null cannot be cast to non-null type com.facebook.base.app.SplashHacks.SplashHacksApplication");
        c07aA01.A0F++;
        C0DX.A07(-342889990, iA00);
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        AbstractC08940Hq.A03(this);
        super.onUserLeaveHint();
    }
}
