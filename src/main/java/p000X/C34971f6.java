package p000X;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.auth_blockstore.zzg;

/* renamed from: X.1f6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C34971f6 extends AbstractC63342tl {
    @Override // p000X.C4LL
    public final boolean A05() {
        return true;
    }

    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.blockstore.internal.IBlockstoreService");
        if (iInterfaceQueryLocalInterface instanceof zzg) {
            return iInterfaceQueryLocalInterface;
        }
        zzg zzgVar = new zzg(iBinder);
        C0DX.A09(-2074973510, C0DX.A03(941354882));
        return zzgVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.auth.blockstore.internal.IBlockstoreService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.auth.blockstore.service.START";
    }

    @Override // p000X.C4LL
    public final boolean A0A() {
        return true;
    }

    @Override // p000X.C4LL
    public final Feature[] A0B() {
        return AbstractC48682Co.A0B;
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final int B0S() {
        return 17895000;
    }
}
