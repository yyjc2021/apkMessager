package p000X;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import com.google.android.gms.internal.auth.zzbg;

/* renamed from: X.M8m, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46497M8m extends AbstractC63342tl {
    public Bundle A00;

    @Override // p000X.C4LL
    public final Bundle A03() {
        return this.A00;
    }

    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.internal.IAuthService");
        if (iInterfaceQueryLocalInterface instanceof zzbg) {
            return iInterfaceQueryLocalInterface;
        }
        zzbg zzbgVar = new zzbg("com.google.android.gms.auth.api.internal.IAuthService", iBinder);
        C0DX.A09(-1632163455, C0DX.A03(2135267712));
        return zzbgVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.auth.api.internal.IAuthService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.auth.service.START";
    }

    @Override // p000X.C4LL
    public final boolean A0A() {
        return true;
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final boolean Crm() {
        C34951f2 c34951f2 = ((AbstractC63342tl) this).A00;
        if (TextUtils.isEmpty(null)) {
            return false;
        }
        c34951f2.A03.get(AbstractC47619MlO.A02);
        return !c34951f2.A04.isEmpty();
    }
}
