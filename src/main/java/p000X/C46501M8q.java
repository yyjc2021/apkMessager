package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.p136authapi.zbv;

/* renamed from: X.M8q, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46501M8q extends AbstractC63342tl {
    public Bundle A00;

    @Override // p000X.C4LL
    public final Bundle A03() {
        return this.A00;
    }

    @Override // p000X.C4LL
    public final boolean A05() {
        return true;
    }

    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        if (iInterfaceQueryLocalInterface instanceof zbv) {
            return iInterfaceQueryLocalInterface;
        }
        zbv zbvVar = new zbv("com.google.android.gms.auth.api.identity.internal.ISignInService", iBinder);
        C0DX.A09(591269525, C0DX.A03(-913999359));
        return zbvVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override // p000X.C4LL
    public final boolean A0A() {
        return true;
    }

    @Override // p000X.C4LL
    public final Feature[] A0B() {
        return AbstractC47629MlY.A0A;
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final int B0S() {
        return 17895000;
    }
}
