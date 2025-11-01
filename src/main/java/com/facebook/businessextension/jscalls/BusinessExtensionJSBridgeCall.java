package com.facebook.businessextension.jscalls;

import android.content.Context;
import android.os.Bundle;
import com.facebook.browser.lite.ipc.BrowserLiteJSBridgeCall;
import p000X.C18N;
import p000X.C24750yX;
import p000X.MXV;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class BusinessExtensionJSBridgeCall extends BrowserLiteJSBridgeCall {
    public BusinessExtensionJSBridgeCall(Context context, Bundle bundle, Bundle bundle2, String str, String str2, String str3) {
        bundle = bundle == null ? C18N.A0G() : bundle;
        this.A00 = context;
        this.A04 = str;
        this.A01 = bundle;
        this.A05 = str2;
        this.A06 = str3;
        this.A02 = bundle2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static MXV A02(Bundle bundle, String str) {
        String string = bundle.getString("callbackID");
        if (string == null) {
            return null;
        }
        String string2 = bundle.getString("callback_result");
        C24750yX.A0G(str, 1);
        MXV mxv = new MXV();
        mxv.A03 = str;
        mxv.A00 = string;
        mxv.A01 = string2;
        mxv.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mxv;
    }
}
