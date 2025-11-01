package com.facebook.omnistore.logger;

import com.facebook.omnistore.OmnistoreErrorReporter;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C0NH;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes2.dex */
public final class FbOmnistoreErrorReporter implements OmnistoreErrorReporter {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(FbOmnistoreErrorReporter.class, "fbErrorReporter", "getFbErrorReporter()Lcom/facebook/common/errorreporting/FbErrorReporter;")};
    public final C273418w fbErrorReporter$delegate = C273518x.A00(65727);

    private final C0NH getFbErrorReporter() {
        return C273418w.A06(this.fbErrorReporter$delegate);
    }

    @Override // com.facebook.omnistore.OmnistoreErrorReporter
    public void reportError(String str, String str2, Throwable th) {
        C24750yX.A0I(str, str2);
        C24750yX.A0G(th, 2);
        C273418w.A06(this.fbErrorReporter$delegate).softReport(str, str2, th);
    }
}
