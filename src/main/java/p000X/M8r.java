package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.p136authapi.zbj;

/* loaded from: classes9.dex */
public final class M8r extends AbstractC63342tl {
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
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.IAuthorizationService");
        if (iInterfaceQueryLocalInterface instanceof zbj) {
            return iInterfaceQueryLocalInterface;
        }
        zbj zbjVar = new zbj("com.google.android.gms.auth.api.identity.internal.IAuthorizationService", iBinder);
        C0DX.A09(-529144886, C0DX.A03(1318832420));
        return zbjVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.auth.api.identity.internal.IAuthorizationService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.auth.api.identity.service.authorization.START";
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
