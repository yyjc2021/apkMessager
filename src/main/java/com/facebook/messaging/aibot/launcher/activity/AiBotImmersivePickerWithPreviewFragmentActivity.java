package com.facebook.messaging.aibot.launcher.activity;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC29061Hl;
import p000X.AbstractC43401vU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C22367AkT;
import p000X.C273418w;
import p000X.C2ON;
import p000X.C41161r5;
import p000X.C43411vV;
import p000X.C4CF;
import p000X.EnumC28021Bz;
import p000X.InterfaceC83863v3;

/* loaded from: classes6.dex */
public final class AiBotImmersivePickerWithPreviewFragmentActivity extends FbFragmentActivity implements InterfaceC83863v3, C4CF {
    public C41161r5 A00;
    public ThreadKey A01;
    public final C273418w A02 = AbstractC22354AkF.A0G();
    public final C273418w A03;
    public final FbUserSession A04;

    public AiBotImmersivePickerWithPreviewFragmentActivity() {
        FbUserSession fbUserSessionA0K = C18P.A0K();
        this.A04 = fbUserSessionA0K;
        this.A03 = AbstractC29061Hl.A02(fbUserSessionA0K, 82613);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        c41161r5.A06();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = C41161r5.A03(AbstractC22357AkI.A0E(this), BH4(), null, false);
        String str = (String) getIntent().getSerializableExtra("AiBotImmersivePickerWithPreviewFragmentActivity.threadsource");
        boolean booleanExtra = getIntent().getBooleanExtra("AiBotImmersivePickerWithPreviewFragmentActivity.forceopeninactivevoicemode", false);
        long longExtra = getIntent().getLongExtra("AiBotImmersivePickerWithPreviewFragmentActivity.activityid", -1L);
        this.A01 = (ThreadKey) getIntent().getParcelableExtra("AiBotImmersivePickerWithPreviewFragmentActivity.threadkey");
        C2ON c2onA0G = AbstractC22356AkH.A0G(EnumC28021Bz.A2l, str);
        ThreadKey threadKey = this.A01;
        if (threadKey != null) {
            AbstractC22357AkI.A0O(this.A03).A0I(c2onA0G.toString(), AbstractC93734aB.A15(threadKey), AbstractC22357AkI.A0P(this.A02).A1I(this.A04, threadKey), false);
        }
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            C41161r5 c41161r5 = this.A00;
            if (c41161r5 == null) {
                AbstractC22352AkD.A16();
                throw C0RU.createAndThrow();
            }
            ThreadKey threadKey2 = this.A01;
            if (threadKey2 == null) {
                throw AnonymousClass001.A0O();
            }
            c22367AkTA0G.A0Q(c2onA0G, c41161r5, threadKey2, longExtra > 0 ? Long.valueOf(longExtra) : null, str, booleanExtra);
        }
    }

    @Override // p000X.C4CF
    public boolean ADe() {
        return false;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        ThreadKey threadKey = this.A01;
        return (threadKey == null || threadKey.A13()) ? "ugc_agent_thread" : "ugc_agent_group_activities_thread";
    }

    @Override // p000X.C4CF
    public ThreadKey Ai0() {
        return this.A01;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        C41161r5 c41161r5 = this.A00;
        if (c41161r5 == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        if (c41161r5.A07()) {
            finish();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        View decorView;
        int iA00 = C0DX.A00(-1374306632);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null && (decorView = window.getDecorView()) != null) {
            decorView.setBackgroundColor(-16777216);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            AbstractC43401vU.A03(window2, -16777216);
            C43411vV.A02(window2, -16777216);
        }
        C0DX.A07(-509640147, iA00);
    }
}
