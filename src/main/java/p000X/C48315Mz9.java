package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.inject.FbInjector;

/* renamed from: X.Mz9, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48315Mz9 {
    public Context A00;
    public final C49Y A01;

    public C48315Mz9() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A01 = (C49Y) AbstractC93734aB.A12(contextA00);
    }

    public void A00() {
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.setAction("com.facebook.payments.auth.ACTION_AUTH_CANCEL");
        this.A01.Cur(intentA03);
    }
}
