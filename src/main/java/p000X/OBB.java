package p000X;

import android.content.Intent;

/* loaded from: classes9.dex */
public final class OBB implements Runnable {
    public static final String __redex_internal_original_name = "AppCoordinator$1";
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ C95524de A01;

    public OBB(Intent intent, C95524de c95524de) {
        this.A01 = c95524de;
        this.A00 = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        C09a.A00().A0C().A0I(this.A01.A00, this.A00);
    }
}
