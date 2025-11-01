package p000X;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.service.zal;

/* renamed from: X.M8i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46493M8i extends AbstractC63342tl {
    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.ICommonService");
        if (iInterfaceQueryLocalInterface instanceof zal) {
            return iInterfaceQueryLocalInterface;
        }
        zal zalVar = new zal("com.google.android.gms.common.internal.service.ICommonService", iBinder);
        C0DX.A09(-1997475903, C0DX.A03(-1165776236));
        return zalVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.common.internal.service.ICommonService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.common.service.START";
    }
}
