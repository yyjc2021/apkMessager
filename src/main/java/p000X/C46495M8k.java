package p000X;

import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.zbs;

/* renamed from: X.M8k */
/* loaded from: classes9.dex */
public final class C46495M8k extends AbstractC63342tl {
    public GoogleSignInOptions A00;

    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        if (iInterfaceQueryLocalInterface instanceof zbs) {
            return iInterfaceQueryLocalInterface;
        }
        zbs zbsVar = new zbs("com.google.android.gms.auth.api.signin.internal.ISignInService", iBinder);
        C0DX.A09(-681929767, C0DX.A03(-1295379807));
        return zbsVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final Intent BEB() {
        return NKI.A00(this.A0F, this.A00);
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final boolean Cjk() {
        return true;
    }
}
