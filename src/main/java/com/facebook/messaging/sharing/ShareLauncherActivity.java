package com.facebook.messaging.sharing;

import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Map;
import p000X.AbstractC10200Or;
import p000X.AbstractC272018e;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.C061604x;
import p000X.C18960nH;
import p000X.C32911Fee;
import p000X.ECE;
import p000X.InterfaceC83873v4;

/* loaded from: classes3.dex */
public final class ShareLauncherActivity extends FbFragmentActivity implements InterfaceC83873v4 {
    public static final void A1A(Intent intent, String str) {
        String stringExtra = intent.getStringExtra(str);
        if (stringExtra == null || stringExtra.length() == 0) {
            return;
        }
        try {
            intent.putExtra(str, URLDecoder.decode(stringExtra, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("URL decode a string fails. It should never happen", e);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        Intent intent = getIntent();
        if ("SAME_APP".equals(intent.getStringExtra("access_scope"))) {
            intent.putExtra("ShareType", "ShareType.facebookShare");
            intent.putExtra("share_fbid", intent.getStringExtra("fbid"));
            A1A(intent, "share_title");
            A1A(intent, "share_caption");
            A1A(intent, "share_media_url");
        }
        C32911Fee c32911Fee = (C32911Fee) AbstractC272018e.A07(this, 100013);
        boolean z = false;
        try {
            PackageManager packageManager = getPackageManager();
            if (packageManager == null) {
                C18960nH.A0E("ShareLauncherActivity", "Package manager is null.");
            } else {
                Bundle bundle2 = ((PackageItemInfo) packageManager.getActivityInfo(getComponentName(), 128)).metaData;
                if (bundle2 != null) {
                    z = bundle2.getBoolean("com.facebook.messenger.intents.launchInSameTask", false);
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
            C18960nH.A0H("ShareLauncherActivity", "Could not get activity info from package manager.", e);
        }
        Intent intentA00 = c32911Fee.A00(this, intent, A2g(), z);
        if (getIntent().getBooleanExtra("disable_transition", false)) {
            overridePendingTransition(0, 0);
        }
        Intent intent2 = getIntent();
        String strA00 = ECE.A00(156);
        if (intent2.getBooleanExtra(strA00, false)) {
            intentA00.addFlags(33554432);
            intentA00.putExtra(strA00, true);
        }
        C061604x c061604x = new C061604x();
        c061604x.A01();
        if (c061604x.A00().A04(this, intent, null)) {
            AbstractC76803hP.A0N(getIntent(), intentA00, "extra_private_group_id");
        }
        AbstractC10200Or.A09(this, intentA00);
        finish();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
    }

    @Override // p000X.InterfaceC83873v4
    public Map AYu() {
        return AnonymousClass001.A0w();
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "share_launcher";
    }
}
