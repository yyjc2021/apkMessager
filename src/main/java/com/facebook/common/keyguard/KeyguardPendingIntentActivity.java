package com.facebook.common.keyguard;

import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.keyguard.KeyguardPendingIntentActivity;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93744aC;
import p000X.C03Z;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C1CO;
import p000X.C28231Dh;
import p000X.C63012tB;
import p000X.InterfaceC75773db;
import p000X.LAW;
import p000X.ViewTreeObserverOnPreDrawListenerC11420Ug;
import p000X.ViewTreeObserverOnPreDrawListenerC27933DFg;

/* loaded from: classes9.dex */
public class KeyguardPendingIntentActivity extends FbFragmentActivity implements InterfaceC75773db {
    public PendingIntent A00;
    public Handler A01;
    public C63012tB A02;
    public KeyguardManager A03;
    public final C0M4 A05 = AbstractC93744aC.A0G();
    public final C0M4 A04 = AbstractC44811L6q.A0E();

    public static void A1A(final KeyguardPendingIntentActivity keyguardPendingIntentActivity) {
        C63012tB c63012tB = keyguardPendingIntentActivity.A02;
        if (c63012tB != null) {
            keyguardPendingIntentActivity.unregisterReceiver(c63012tB);
            keyguardPendingIntentActivity.A02 = null;
        }
        if (keyguardPendingIntentActivity.A03.inKeyguardRestrictedInputMode()) {
            C18N.A0I(keyguardPendingIntentActivity.A05).DBI("KeyguardPendingIntentActivity_inKeyguardRestrictedInputMode", "Keyguard should not be enabled");
            keyguardPendingIntentActivity.finish();
            return;
        }
        View decorView = keyguardPendingIntentActivity.getWindow().getDecorView();
        decorView.invalidate();
        keyguardPendingIntentActivity.A2g();
        if (C18N.A1X(C1CO.A03(), 72339605886404862L)) {
            ViewTreeObserverOnPreDrawListenerC11420Ug.A00(decorView, new Runnable() { // from class: X.O7e
                public static final String __redex_internal_original_name = "KeyguardPendingIntentActivity$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    KeyguardPendingIntentActivity keyguardPendingIntentActivity2 = this.A00;
                    keyguardPendingIntentActivity2.A01.postDelayed(new RunnableC49986O7g(keyguardPendingIntentActivity2), 400L);
                }
            });
        } else {
            decorView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC27933DFg(decorView, keyguardPendingIntentActivity, 2));
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C63012tB c63012tB = this.A02;
        if (c63012tB != null) {
            unregisterReceiver(c63012tB);
            this.A02 = null;
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        overridePendingTransition(0, 0);
        this.A03 = (KeyguardManager) C28231Dh.A01(this, 131201);
        this.A01 = new Handler();
        try {
            this.A00 = (PendingIntent) getIntent().getParcelableExtra("EXTRA_PENDING_INTENT");
        } catch (RuntimeException e) {
            C18N.A0I(this.A05).DBI("KeyguardPendingIntentActivity_getParcelableExtra_exception", e.getMessage());
            finish();
        }
        if (this.A00 == null) {
            finish();
        }
        if (!this.A03.inKeyguardRestrictedInputMode()) {
            A1A(this);
            return;
        }
        C63012tB c63012tB = new C63012tB(new LAW(this, 2), "android.intent.action.USER_PRESENT");
        this.A02 = c63012tB;
        C03Z.A00(c63012tB, this, new IntentFilter("android.intent.action.USER_PRESENT"));
    }

    @Override // p000X.InterfaceC75773db
    public Integer AeP() {
        return C0RG.A01;
    }
}
