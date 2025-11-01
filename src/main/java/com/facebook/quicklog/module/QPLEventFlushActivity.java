package com.facebook.quicklog.module;

import android.app.Activity;
import android.os.Bundle;
import p000X.AbstractC165607oQ;
import p000X.AbstractC44815L6u;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C1MV;
import p000X.C271818c;

/* loaded from: classes9.dex */
public class QPLEventFlushActivity extends Activity {
    public static final String TAG = "QPLEventFlushActivity";
    public C0M4 mLogger;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        int i;
        int iA00 = C0DX.A00(1034148874);
        if (AbstractC44815L6u.A1T(this)) {
            super.onCreate(bundle);
            C271818c c271818cA00 = C271818c.A00(66303);
            this.mLogger = c271818cA00;
            C1MV c1mv = (C1MV) c271818cA00.get();
            getApplicationContext();
            toastResult(!c1mv.A09.Cv3(1) ? "Unable to schedule analytics upload" : "Events uploaded");
            finish();
            i = -758441869;
        } else {
            finish();
            i = -1159136977;
        }
        C0DX.A07(i, iA00);
    }

    public void toastResult(String str) {
        C18960nH.A0F(TAG, str);
        AbstractC165607oQ.A1G(this, str, 1);
    }
}
