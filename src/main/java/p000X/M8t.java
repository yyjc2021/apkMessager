package p000X;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.zzk;
import com.google.android.gms.internal.location.zzu;
import com.google.android.gms.internal.location.zzv;

/* loaded from: classes9.dex */
public final class M8t extends AbstractC63342tl {
    public C0SJ A00;
    public C0SJ A01;
    public C0SJ A02;
    public C0SJ A03;

    public static final boolean A02(Feature feature, M8t m8t) {
        zzk zzkVar = m8t.A0Q;
        Feature[] featureArr = zzkVar == null ? null : zzkVar.A03;
        if (featureArr == null) {
            return false;
        }
        for (Feature feature2 : featureArr) {
            if (feature.A02.equals(feature2.A02)) {
                return feature2.A00() >= feature.A00();
            }
        }
        return false;
    }

    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        if (iInterfaceQueryLocalInterface instanceof zzv) {
            return iInterfaceQueryLocalInterface;
        }
        zzu zzuVar = new zzu("com.google.android.gms.location.internal.IGoogleLocationManagerService", iBinder);
        C0DX.A09(-688127901, C0DX.A03(-2144053343));
        return zzuVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // p000X.C4LL
    public final void A09(int i) {
        super.A09(i);
        C0SJ c0sj = this.A00;
        synchronized (c0sj) {
            c0sj.clear();
        }
        C0SJ c0sj2 = this.A01;
        synchronized (c0sj2) {
            c0sj2.clear();
        }
        C0SJ c0sj3 = this.A02;
        synchronized (c0sj3) {
            c0sj3.clear();
        }
    }

    @Override // p000X.C4LL
    public final boolean A0A() {
        return true;
    }

    @Override // p000X.C4LL
    public final Feature[] A0B() {
        return AbstractC47630MlZ.A0F;
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final int B0S() {
        return 11717000;
    }
}
