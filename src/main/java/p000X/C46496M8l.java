package p000X;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.safetynet.zzh;
import redex.C$StoreFenceHelper;

/* renamed from: X.M8l, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46496M8l extends AbstractC63342tl {
    public Context A00;

    @Override // p000X.C4LL
    public final /* bridge */ /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.safetynet.internal.ISafetyNetService");
        if (iInterfaceQueryLocalInterface instanceof zzh) {
            return iInterfaceQueryLocalInterface;
        }
        zzh zzhVar = new zzh();
        int iA03 = C0DX.A03(761763215);
        zzhVar.A00 = iBinder;
        C0DX.A09(219535784, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0DX.A09(-1280196759, C0DX.A03(810325078));
        return zzhVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.safetynet.internal.ISafetyNetService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.safetynet.service.START";
    }

    @Override // p000X.C4LL
    public final boolean A0A() {
        return true;
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final int B0S() {
        return 12200000;
    }
}
