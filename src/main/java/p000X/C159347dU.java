package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.List;

/* renamed from: X.7dU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159347dU implements InterfaceC30106E8s {
    @Override // p000X.InterfaceC30106E8s
    public List AnU(Context context) {
        PackageManager packageManager = context.getPackageManager();
        C24750yX.A0C(packageManager);
        return new C40880JWj(context, packageManager, false, false).A00();
    }
}
