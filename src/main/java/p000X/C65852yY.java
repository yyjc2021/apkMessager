package p000X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;

/* renamed from: X.2yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65852yY extends BroadcastReceiver {
    public Context A00;
    public C3CR A01;

    public final synchronized void A00() {
        Context context = this.A00;
        if (context != null) {
            context.unregisterReceiver(this);
        }
        this.A00 = null;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i;
        int iA01 = C0DX.A01(-1153110321);
        Uri data = intent.getData();
        if (SignInWithGoogleFetchHelper.PROVIDER_PACKAGE.equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.A01.A00();
            A00();
            i = -63624013;
        } else {
            i = -241227437;
        }
        C0DX.A0D(i, iA01, intent);
    }
}
