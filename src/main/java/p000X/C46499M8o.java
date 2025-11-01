package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.fido.zzs;
import redex.C$StoreFenceHelper;

/* renamed from: X.M8o, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46499M8o extends AbstractC63342tl {
    @Override // p000X.C4LL
    public final Bundle A03() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("FIDO2_ACTION_START_SERVICE", "com.google.android.gms.fido.fido2.regular.START");
        return bundleA0G;
    }

    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
        if (iInterfaceQueryLocalInterface instanceof zzs) {
            return iInterfaceQueryLocalInterface;
        }
        zzs zzsVar = new zzs();
        int iA03 = C0DX.A03(1141805010);
        zzsVar.A00 = iBinder;
        zzsVar.A01 = "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService";
        C0DX.A09(332168626, iA03);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C0DX.A09(1495950521, C0DX.A03(730207251));
        return zzsVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.fido.fido2.regular.START";
    }

    @Override // p000X.C4LL
    public final boolean A0A() {
        return true;
    }

    @Override // p000X.C4LL
    public final Feature[] A0B() {
        return new Feature[]{AbstractC47635Mle.A0A, AbstractC47635Mle.A09};
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final int B0S() {
        return 13000000;
    }
}
