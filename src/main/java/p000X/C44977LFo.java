package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.service.zai;

/* renamed from: X.LFo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44977LFo extends AbstractC63342tl {
    public C44981LFv A00;

    @Override // p000X.C4LL
    public final Bundle A03() {
        C44981LFv c44981LFv = this.A00;
        Bundle bundleA0G = C18N.A0G();
        String str = c44981LFv.A00;
        if (str != null) {
            bundleA0G.putString("api", str);
        }
        return bundleA0G;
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
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (iInterfaceQueryLocalInterface instanceof zai) {
            return iInterfaceQueryLocalInterface;
        }
        zai zaiVar = new zai("com.google.android.gms.common.internal.service.IClientTelemetryService", iBinder);
        C0DX.A09(-459638206, C0DX.A03(-1403828755));
        return zaiVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // p000X.C4LL
    public final Feature[] A0B() {
        return AbstractC47597Ml1.A01;
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final int B0S() {
        return 203400000;
    }
}
