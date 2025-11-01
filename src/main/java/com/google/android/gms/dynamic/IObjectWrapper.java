package com.google.android.gms.dynamic;

import android.os.IBinder;
import android.os.IInterface;
import p000X.C0DX;

/* loaded from: classes3.dex */
public interface IObjectWrapper extends IInterface {

    public abstract class Stub extends com.google.android.gms.internal.common.zzb implements IObjectWrapper {
        public Stub() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
            C0DX.A09(315065025, C0DX.A03(369804989));
        }

        public static IObjectWrapper A01(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            if (iInterfaceQueryLocalInterface instanceof IObjectWrapper) {
                return (IObjectWrapper) iInterfaceQueryLocalInterface;
            }
            zzb zzbVar = new zzb("com.google.android.gms.dynamic.IObjectWrapper", iBinder);
            C0DX.A09(-187073898, C0DX.A03(1047145825));
            return zzbVar;
        }
    }
}
