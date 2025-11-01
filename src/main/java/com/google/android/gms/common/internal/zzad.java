package com.google.android.gms.common.internal;

import android.os.IBinder;
import p000X.C0DX;

/* loaded from: classes2.dex */
public final class zzad implements IGmsServiceBroker {
    public final IBinder A00;

    public zzad(IBinder iBinder) {
        int iA03 = C0DX.A03(1056654617);
        this.A00 = iBinder;
        C0DX.A09(-428114195, iA03);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        int iA03 = C0DX.A03(-369549011);
        IBinder iBinder = this.A00;
        C0DX.A09(-2009736343, iA03);
        return iBinder;
    }
}
