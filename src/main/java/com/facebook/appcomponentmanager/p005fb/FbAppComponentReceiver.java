package com.facebook.appcomponentmanager.p005fb;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.appcomponentmanager.AppComponentManagerService;
import p000X.AnonymousClass001;
import p000X.AnonymousClass030;
import p000X.C0DX;
import p000X.C0T3;
import p000X.C18960nH;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class FbAppComponentReceiver extends BroadcastReceiver {
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        if (android.accounts.AccountManager.get(r5).getAccountsByType("com.facebook.messenger").length > 0) goto L11;
     */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-1383463471);
        intent.getAction();
        if (AnonymousClass001.A1W("android.intent.action.MY_PACKAGE_REPLACED", intent)) {
            String[] list = AnonymousClass030.A02(context).list();
            if (list == null || list.length == 0) {
                C24750yX.A0G(context, 0);
                context.getPackageName();
                try {
                } catch (RuntimeException e) {
                    C18960nH.A0H("FbAppComponentReceiver", "Unexpected error while getting accounts", e);
                }
            }
            C0T3.A00(context, AnonymousClass001.A08("com.facebook.appcomponentmanager.ACTION_ENABLE_COMPONENTS"), AppComponentManagerService.class, 137875812);
            i = -1079568247;
        } else {
            i = -1079568247;
        }
        C0DX.A0D(i, iA01, intent);
        i = -753553021;
        C0DX.A0D(i, iA01, intent);
    }

    public FbAppComponentReceiver(int i) {
    }

    public FbAppComponentReceiver() {
    }
}
