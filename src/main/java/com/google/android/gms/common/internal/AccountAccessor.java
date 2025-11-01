package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.common.zzb;
import dalvik.annotation.optimization.NeverInline;
import p000X.C0DX;

/* loaded from: classes9.dex */
public abstract class AccountAccessor extends zzb implements IAccountAccessor {
    @NeverInline
    public static IAccountAccessor A00(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
        if (iInterfaceQueryLocalInterface instanceof IAccountAccessor) {
            return (IAccountAccessor) iInterfaceQueryLocalInterface;
        }
        zzw zzwVar = new zzw("com.google.android.gms.common.internal.IAccountAccessor", iBinder);
        C0DX.A09(1342352058, C0DX.A03(2075624599));
        return zzwVar;
    }
}
