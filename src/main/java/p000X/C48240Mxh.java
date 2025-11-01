package p000X;

import android.credentials.PrepareGetCredentialResponse;
import android.os.Build;

/* renamed from: X.Mxh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48240Mxh {
    public final PrepareGetCredentialResponse.PendingGetCredentialHandle A00;

    public C48240Mxh(PrepareGetCredentialResponse.PendingGetCredentialHandle pendingGetCredentialHandle) {
        this.A00 = pendingGetCredentialHandle;
        if (Build.VERSION.SDK_INT >= 34) {
            C24750yX.A0F(pendingGetCredentialHandle);
        }
    }

    public final PrepareGetCredentialResponse.PendingGetCredentialHandle A00() {
        return this.A00;
    }
}
