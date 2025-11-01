package com.facebook.zero.internal;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbPreferenceActivity;
import p000X.C0M4;
import p000X.C271818c;
import p000X.ECG;
import p000X.LIj;

/* loaded from: classes9.dex */
public final class ZeroInternSettingsActivity extends FbPreferenceActivity {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public C0M4 A0I;
    public C0M4 A0J;
    public C0M4 A0K;
    public C0M4 A0L;
    public final C0M4 A0M = C271818c.A00(32773);

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C0M4 c0m4 = this.A0L;
        if (c0m4 == null || c0m4.get() == null) {
            return;
        }
        ((LIj) ECG.A0t(this.A0L)).A00.Cm1();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0M4 c0m4 = this.A0L;
        if (c0m4 == null || c0m4.get() == null) {
            return;
        }
        ((LIj) ECG.A0t(this.A0L)).A00.DGl();
    }
}
