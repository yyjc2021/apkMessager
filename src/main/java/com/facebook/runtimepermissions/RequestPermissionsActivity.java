package com.facebook.runtimepermissions;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC272018e;
import p000X.AbstractC36434HSp;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.C186188pa;
import p000X.C272118f;
import p000X.C42658KGc;
import p000X.C51q;
import p000X.C6F3;
import p000X.InterfaceC75383cx;
import p000X.L77;

/* loaded from: classes9.dex */
public class RequestPermissionsActivity extends FbFragmentActivity implements InterfaceC75383cx {
    public C51q A00;
    public String[] A01;
    public C186188pa A02;
    public final L77 A03 = (L77) C272118f.A01(65777);

    public static void A1A(Integer num, Map map, String[] strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                map.put(str, num);
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        int length;
        super.A31(bundle);
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A05(135);
        this.A02 = c186188pa;
        Preconditions.checkNotNull(c186188pa);
        this.A00 = c186188pa.A0C(this);
        String[] stringArray = bundle != null ? bundle.getStringArray("key_permissions") : getIntent().getStringArrayExtra("extra_permissions");
        this.A01 = stringArray;
        if (stringArray == null || (length = stringArray.length) <= 0) {
            HashMap mapA0w = AnonymousClass001.A0w();
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra(AbstractC36434HSp.A00(106), mapA0w);
            setResult(-1, intentA03);
            finish();
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i = 0;
        do {
            String str = stringArray[i];
            if (!this.A03.A08(str)) {
                arrayListA0t.add(str);
            }
            i++;
        } while (i < length);
        String[] strArrA1b = AnonymousClass001.A1b(arrayListA0t);
        Intent intent = getIntent();
        RequestPermissionsConfig requestPermissionsConfig = (RequestPermissionsConfig) intent.getParcelableExtra("extra_permissions_request_config");
        if (requestPermissionsConfig == null) {
            boolean booleanExtra = intent.getBooleanExtra("extra_should_show_rationale", true);
            String stringExtra = intent.getStringExtra("extra_custom_title");
            String stringExtra2 = intent.getStringExtra("extra_custom_subtitle");
            C6F3 c6f3 = new C6F3();
            c6f3.A03 = stringExtra;
            c6f3.A00(stringExtra2);
            c6f3.A00 = Integer.valueOf(booleanExtra ? 2 : 0);
            requestPermissionsConfig = new RequestPermissionsConfig(c6f3);
        }
        this.A00.AHe(requestPermissionsConfig, new C42658KGc(this, 4), strArrA1b);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putStringArray("key_permissions", this.A01);
    }
}
