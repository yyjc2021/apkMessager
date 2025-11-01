package com.facebook.common.jobscheduler.compatmodule;

import com.facebook.common.jobscheduler.compat.JobServiceCompat;
import p000X.AbstractC07770Ce;
import p000X.C0DX;

/* loaded from: classes3.dex */
public abstract class FbJobServiceCompat extends JobServiceCompat {
    public boolean A00;

    @Override // android.app.Service
    public void onCreate() {
        int i;
        int iA00 = AbstractC07770Ce.A00(this, -194531382);
        int iA04 = C0DX.A04(1857017816);
        super.onCreate();
        if (this.A00) {
            C0DX.A0A(-373923090, iA04);
            i = 438021206;
        } else {
            this.A00 = true;
            C0DX.A0A(-1224125329, iA04);
            i = -366789025;
        }
        AbstractC07770Ce.A02(i, iA00);
    }
}
