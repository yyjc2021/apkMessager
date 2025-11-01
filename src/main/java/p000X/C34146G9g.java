package p000X;

import android.content.Context;
import android.content.Intent;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.G9g */
/* loaded from: classes7.dex */
public final class C34146G9g {
    public final C49Y A00;
    public final Context A01;

    public C34146G9g() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A00 = (C49Y) AbstractC93734aB.A12(contextA0D);
    }

    @NeverInline
    public final void A00() {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("com.facebook.rtc.fbwebrtc.CALL_LOG_UPDATED");
        this.A00.Cur(intentA03);
    }
}
