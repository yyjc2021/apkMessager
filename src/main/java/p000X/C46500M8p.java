package p000X;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.auth.zzp;

/* renamed from: X.M8p, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46500M8p extends AbstractC63342tl {
    @Override // p000X.C4LL
    public final boolean A05() {
        return true;
    }

    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.account.data.IGoogleAuthService");
        if (iInterfaceQueryLocalInterface instanceof zzp) {
            return iInterfaceQueryLocalInterface;
        }
        zzp zzpVar = new zzp("com.google.android.gms.auth.account.data.IGoogleAuthService", iBinder);
        C0DX.A09(-1007404123, C0DX.A03(-715125604));
        return zzpVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.auth.account.data.IGoogleAuthService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.auth.account.authapi.START";
    }

    @Override // p000X.C4LL
    public final boolean A0A() {
        return true;
    }

    @Override // p000X.C4LL
    public final Feature[] A0B() {
        return new Feature[]{AbstractC47609MlE.A02, AbstractC47609MlE.A01, AbstractC47609MlE.A00};
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final void AOc(String str) {
        Log.w("GoogleAuthSvcClientImpl", "GoogleAuthServiceClientImpl disconnected with reason: ".concat(String.valueOf(str)));
        super.AOc(str);
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final int B0S() {
        return 17895000;
    }
}
