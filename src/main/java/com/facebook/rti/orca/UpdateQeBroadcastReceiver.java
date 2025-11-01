package com.facebook.rti.orca;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C19p;
import p000X.C272118f;
import p000X.C3DC;

/* loaded from: classes.dex */
public class UpdateQeBroadcastReceiver extends BroadcastReceiver {
    public FbnsLiteInitializer A00;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-1871418952);
        C3DC.A00(context);
        this.A00 = (FbnsLiteInitializer) C272118f.A01(273);
        if (intent == null) {
            i = 1642406575;
        } else if (AnonymousClass001.A1W("android.intent.action.BOOT_COMPLETED", intent) || AnonymousClass001.A1W("android.intent.action.MY_PACKAGE_REPLACED", intent)) {
            FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
            FbnsLiteInitializer fbnsLiteInitializer = this.A00;
            Preconditions.checkNotNull(fbnsLiteInitializer);
            fbnsLiteInitializer.A08(fbUserSessionA02);
            i = 1717474013;
        } else {
            i = -1663257527;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
