package com.facebook.messaging.msys.thread.bubbles.activity;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.xapp.messaging.events.common.bubbles.OnBubbleCreated;
import com.facebook.xapp.messaging.events.common.bubbles.OnBubbleOpened;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165617oR;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C0RU;
import p000X.C122035or;
import p000X.C126565xc;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1CO;
import p000X.C1GO;
import p000X.C1OF;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C34251de;
import p000X.C461120t;
import p000X.C48202Ak;
import p000X.C5RF;
import p000X.C82163ra;
import p000X.ECF;
import p000X.GnJ;
import p000X.HMH;
import p000X.InterfaceC50542OXs;

/* loaded from: classes7.dex */
public final class StaxThreadViewBubblesActivity extends MsysThreadViewActivity implements InterfaceC50542OXs, HMH {
    public C48202Ak bubblesGating;
    public FbUserSession fbUserSession;
    public C126565xc threadViewActivityGatingUtil;
    public final C273418w bubblesStateManager$delegate = C273518x.A00(69035);
    public final C273418w authAppLockState$delegate = C273518x.A00(67647);
    public final C273418w messagingIntentUris$delegate = AbstractC93734aB.A0a();
    public final C273418w secureContextHelper$delegate = AbstractC22354AkF.A09();
    public final GnJ dismissibleFragmentDelegate = new GnJ(this);
    public final C273418w messagesBroadcaster$delegate = ECF.A0b();
    public final C273418w appStateManager$delegate = AbstractC93734aB.A0Y();
    public final C273418w unifiedBadgingGating$delegate = C273518x.A00(100190);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2z(Context context) {
        C24750yX.A0G(context, 0);
        this.bubblesGating = (C48202Ak) AbstractC272018e.A07(this, 67037);
        this.threadViewActivityGatingUtil = (C126565xc) AbstractC272018e.A05(100098);
    }

    @Override // com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity, com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) throws Resources.NotFoundException {
        View decorView;
        super.A31(bundle);
        this.fbUserSession = AbstractC22361AkM.A0B(this);
        C5RF c5rf = (C5RF) C273418w.A0D(this.bubblesStateManager$delegate);
        FbUserSession fbUserSession = this.fbUserSession;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c5rf.A09(fbUserSession, this);
        getIntent().getIntExtra("extra_from_bubble_notification_code", -1);
        OnBubbleCreated onBubbleCreated = new OnBubbleCreated();
        C34251de c34251deA3F = A3F();
        if (c34251deA3F != null) {
            c34251deA3F.A1Y(onBubbleCreated);
        }
        Window window = getWindow();
        if (window == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        AbstractC165617oR.A11(decorView, 0);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        String str;
        super.A34(bundle);
        C48202Ak c48202Ak = this.bubblesGating;
        if (c48202Ak == null) {
            str = "bubblesGating";
        } else {
            if (!c48202Ak.A01()) {
                finish();
            }
            ThreadKey threadKey = this.threadKey;
            if (threadKey == null) {
                return;
            }
            C126565xc c126565xc = this.threadViewActivityGatingUtil;
            if (c126565xc == null) {
                str = "threadViewActivityGatingUtil";
            } else {
                if (this.fbUserSession != null) {
                    if (C126565xc.A00(threadKey, c126565xc)) {
                        return;
                    }
                    C18960nH.A0P("StaxThreadViewBubblesActivity", "Uri called but bubbles not enabled for thread type %s, finishing", threadKey.A06);
                    finish();
                    return;
                }
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50542OXs
    public void CZa() {
        C34251de c34251deA3F = A3F();
        if (c34251deA3F == null || !c34251deA3F.isThreadOpen) {
            return;
        }
        C34251de.A03(c34251deA3F);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    @Override // p000X.InterfaceC50542OXs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CZn() {
        String str;
        if (!((C1GO) C273418w.A0D(this.appStateManager$delegate)).A0J()) {
            C273418w.A0G(this.unifiedBadgingGating$delegate);
            FbUserSession fbUserSession = this.fbUserSession;
            if (fbUserSession != null) {
                if (C82163ra.A00(fbUserSession)) {
                    ((C1OF) C273418w.A0D(this.messagesBroadcaster$delegate)).A0N(true);
                }
                if (this.bubblesGating != null) {
                    str = "bubblesGating";
                } else if (this.fbUserSession != null) {
                    if (C18N.A1X(C1CO.A08(), 36322585667652746L)) {
                        AbstractC93754aD.A0c(this.secureContextHelper$delegate).A0B(getBaseContext(), ((C122035or) C273418w.A0D(this.messagingIntentUris$delegate)).A03());
                        finish();
                    }
                    C34251de c34251deA3F = A3F();
                    if (c34251deA3F == null || c34251deA3F.isThreadOpen) {
                        return;
                    }
                    C34251de.A04(c34251deA3F);
                    return;
                }
            }
            str = "fbUserSession";
        } else if (this.bubblesGating != null) {
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC50542OXs
    public void CZy() {
        ((C461120t) C273418w.A0D(this.authAppLockState$delegate)).A07.set(true);
    }

    @Override // com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity, com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C34251de c34251deA3F = A3F();
        if (c34251deA3F == null || !c34251deA3F.Bqr()) {
            super.onBackPressed();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        String str;
        super.onPostResume();
        C48202Ak c48202Ak = this.bubblesGating;
        if (c48202Ak == null) {
            str = "bubblesGating";
        } else {
            if (!c48202Ak.A01()) {
                finish();
            }
            ThreadKey threadKey = this.threadKey;
            if (threadKey == null) {
                return;
            }
            C126565xc c126565xc = this.threadViewActivityGatingUtil;
            if (c126565xc == null) {
                str = "threadViewActivityGatingUtil";
            } else {
                if (this.fbUserSession != null) {
                    if (C126565xc.A00(threadKey, c126565xc)) {
                        return;
                    }
                    C18960nH.A0P("StaxThreadViewBubblesActivity", "Bubble activity resumed but bubbles not enabled for thread type %s, finishing", threadKey.A06);
                    finish();
                    return;
                }
                str = "fbUserSession";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            OnBubbleOpened onBubbleOpened = new OnBubbleOpened();
            C34251de c34251deA3F = A3F();
            if (c34251deA3F != null) {
                c34251deA3F.A1Y(onBubbleOpened);
            }
        }
    }
}
