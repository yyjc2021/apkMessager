package p000X;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.moduleinstall.internal.zaf;

/* renamed from: X.M8n, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46498M8n extends AbstractC63342tl {
    @Override // p000X.C4LL
    public final boolean A05() {
        return true;
    }

    @Override // p000X.C4LL
    public final /* synthetic */ IInterface A06(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
        if (iInterfaceQueryLocalInterface instanceof zaf) {
            return iInterfaceQueryLocalInterface;
        }
        zaf zafVar = new zaf("com.google.android.gms.common.moduleinstall.internal.IModuleInstallService", iBinder);
        C0DX.A09(-1130941166, C0DX.A03(1522827539));
        return zafVar;
    }

    @Override // p000X.C4LL
    public final String A07() {
        return "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService";
    }

    @Override // p000X.C4LL
    public final String A08() {
        return "com.google.android.gms.chimera.container.moduleinstall.ModuleInstallService.START";
    }

    @Override // p000X.C4LL
    public final boolean A0A() {
        return true;
    }

    @Override // p000X.C4LL
    public final Feature[] A0B() {
        return AbstractC47598Ml2.A01;
    }

    @Override // p000X.C4LL, p000X.InterfaceC880048b
    public final int B0S() {
        return 17895000;
    }
}
