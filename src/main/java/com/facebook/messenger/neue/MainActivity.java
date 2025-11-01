package com.facebook.messenger.neue;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.DelegatingFbFragmentFrameworkActivity;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.classmarkers.ClassMarkerLoader;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.AnonymousClass070;
import p000X.C00F;
import p000X.C07L;
import p000X.C0KW;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1Z7;
import p000X.C1ZS;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C41361rQ;
import p000X.C44B;
import p000X.C44J;
import p000X.C4CF;
import p000X.C4CL;
import p000X.C4MP;
import p000X.G2W;
import p000X.InterfaceC75773db;
import p000X.InterfaceC83553uI;
import p000X.InterfaceC83873v4;

/* loaded from: classes2.dex */
public class MainActivity extends DelegatingFbFragmentFrameworkActivity implements C4CF, InterfaceC83873v4, C44B, InterfaceC75773db, C0KW, InterfaceC83553uI, CallerContextable, C44J {
    public C0M4 A00;
    public int A01;
    public C1ZS A02;
    public boolean A03;
    public boolean A04;
    public final C0M4 A05;

    public MainActivity() {
        AnonymousClass070 anonymousClass070 = new AnonymousClass070();
        super.A00 = anonymousClass070;
        anonymousClass070.A0Q(this, new C1Z7(this));
        this.A04 = false;
        this.A05 = new C271818c(66918);
    }

    @Override // com.facebook.base.activity.DelegatingFbFragmentFrameworkActivity, com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        ((MessagingPerformanceLogger) this.A05.get()).A0e = true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2q() {
        if (!this.A04) {
            this.A03 = true;
        }
        this.A04 = true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2z(Context context) throws ClassNotFoundException {
        ClassMarkerLoader.loadIsMessengerStartupBeginMarker();
        this.A00 = new C271918d(32769);
        FbUserSession fbUserSessionA03 = ((C19p) C272118f.A01(66011)).A03(this);
        AbstractC272018e.A0F((C4MP) AbstractC272018e.A05(16937));
        try {
            C1ZS c1zs = new C1ZS(fbUserSessionA03, this);
            AbstractC272018e.A0D();
            super.A00 = c1zs;
            c1zs.A0Q(this, new C1Z7(this));
            this.A02 = c1zs;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // com.facebook.base.activity.DelegatingFbFragmentFrameworkActivity, com.facebook.base.activity.FbFragmentActivity
    public void A30(Intent intent) {
        super.A30(intent);
        if (intent.getBooleanExtra("show_qr_code_error_dialog", false)) {
            new G2W(this, null, A2g()).A00.A03();
        }
    }

    @Override // com.facebook.base.activity.DelegatingFbFragmentFrameworkActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A01 = ((C41361rQ) C1C7.A04(((C19p) C272118f.A01(66011)).A03(this), 16697)).A00();
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.1rT
                @Override // android.view.View.AccessibilityDelegate
                public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
                    C0M4 c0m4 = this.A00.A00;
                    if (c0m4 != null) {
                        ((C77143i6) c0m4.get()).A00(accessibilityEvent);
                        return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
                    }
                    Preconditions.checkNotNull(c0m4);
                    throw C0RU.createAndThrow();
                }
            });
        }
        ((MessagingPerformanceLogger) this.A05.get()).A0i("MainActivity_onCreate_end");
    }

    @Override // com.facebook.base.activity.DelegatingFbFragmentFrameworkActivity, com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) this.A05.get();
        A2g();
        messagingPerformanceLogger.A0i("MainActivity_onCreate_begin");
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // p000X.C4CF
    public boolean ADe() {
        return this.A02.ADe();
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        Map mapAYu = this.A02.AYu();
        if (mapAYu == null) {
            mapAYu = new HashMap();
        }
        mapAYu.put("badge_number", Integer.valueOf(this.A01));
        return mapAYu;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return this.A02.AYw();
    }

    @Override // p000X.InterfaceC75773db
    public Integer AeP() {
        return C0RG.A00;
    }

    @Override // p000X.C4CF
    public ThreadKey Ai0() {
        return C1ZS.A01(this.A02).A08();
    }

    @Override // p000X.C44B
    public Map Ail() {
        Map mapAil;
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA00 = C07L.A00(BH4());
        while (itA00.hasNext()) {
            LifecycleOwner lifecycleOwner = (Fragment) itA00.next();
            if ((lifecycleOwner instanceof C4CL) && (mapAil = ((C44B) lifecycleOwner).Ail()) != null) {
                mapA0w.putAll(mapAil);
            }
        }
        return mapA0w;
    }

    @Override // p000X.C0KW
    public void BrR() {
        this.A02.A06 = true;
    }

    @Override // p000X.C0KW
    public void CVS(int i, int i2, int i3, int i4, boolean z) {
        this.A02.CVS(i, i2, i3, i4, z);
    }

    @Override // com.facebook.base.activity.DelegatingFbFragmentFrameworkActivity, com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!this.A03) {
            recreate();
        }
        this.A03 = false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z, Configuration configuration) {
    }

    @Override // com.facebook.base.activity.DelegatingFbFragmentFrameworkActivity, com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        C00F.A00(getApplicationContext());
    }
}
