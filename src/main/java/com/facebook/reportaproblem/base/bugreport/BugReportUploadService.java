package com.facebook.reportaproblem.base.bugreport;

import android.content.Intent;
import p000X.AnonymousClass001;
import p000X.C0T4;
import p000X.C47370Mh0;

/* loaded from: classes9.dex */
public class BugReportUploadService extends C0T4 {
    @Override // p000X.C0T3
    public void A05(Intent intent) {
        synchronized (C47370Mh0.class) {
            throw AnonymousClass001.A0P("Config Provider should be set in the app's onCreate");
        }
    }
}
