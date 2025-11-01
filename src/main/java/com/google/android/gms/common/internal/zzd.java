package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.internal.common.zzb;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C1ZW;
import p000X.C2HN;
import p000X.C2HR;
import p000X.C2HZ;
import p000X.C4LL;

/* loaded from: classes2.dex */
public final class zzd extends zzb implements IInterface {
    public C4LL A00;
    public final int A01;

    public zzd(C4LL c4ll, int i) {
        this();
        int iA03 = C0DX.A03(1789541247);
        this.A00 = c4ll;
        this.A01 = i;
        C0DX.A09(986536137, iA03);
    }

    private final void A03(Bundle bundle, IBinder iBinder, int i) {
        int iA03 = C0DX.A03(-2065250662);
        C4LL c4ll = this.A00;
        if (c4ll == null) {
            C1ZW.A03(c4ll, "onPostInitComplete can be called only once per call to getRemoteService");
            throw C0RU.createAndThrow();
        }
        int i2 = this.A01;
        C2HZ c2hz = new C2HZ(bundle, iBinder, c4ll, i);
        Handler handler = c4ll.A0G;
        handler.sendMessage(handler.obtainMessage(1, i2, -1, c2hz));
        this.A00 = null;
        C0DX.A09(1797520623, iA03);
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean A02(Parcel parcel, Parcel parcel2, int i) {
        int iA03;
        int i2;
        int iA032 = C0DX.A03(-2012596348);
        if (i != 1) {
            if (i == 2) {
                parcel.readInt();
                Parcelable.Creator creator = Bundle.CREATOR;
                if (parcel.readInt() != 0) {
                    creator.createFromParcel(parcel);
                }
                C2HN.A00(parcel);
                iA03 = C0DX.A03(1205045639);
                Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
                i2 = 1081273689;
            } else {
                if (i != 3) {
                    C0DX.A09(979806786, iA032);
                    return false;
                }
                int i3 = parcel.readInt();
                IBinder strongBinder = parcel.readStrongBinder();
                zzk zzkVar = (zzk) (parcel.readInt() == 0 ? null : (Parcelable) zzk.CREATOR.createFromParcel(parcel));
                C2HN.A00(parcel);
                iA03 = C0DX.A03(-282690142);
                C4LL c4ll = this.A00;
                C1ZW.A03(c4ll, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
                C1ZW.A02(zzkVar);
                c4ll.A0Q = zzkVar;
                if (c4ll.A0A()) {
                    ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzkVar.A02;
                    C2HR c2hrA00 = C2HR.A00();
                    RootTelemetryConfiguration rootTelemetryConfiguration = connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.A01;
                    synchronized (c2hrA00) {
                        if (rootTelemetryConfiguration == null) {
                            rootTelemetryConfiguration = C2HR.A02;
                        } else {
                            RootTelemetryConfiguration rootTelemetryConfiguration2 = c2hrA00.A00;
                            if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.A00 < rootTelemetryConfiguration.A00) {
                            }
                        }
                        c2hrA00.A00 = rootTelemetryConfiguration;
                    }
                }
                A03(zzkVar.A01, strongBinder, i3);
                i2 = -1455341776;
            }
            C0DX.A09(i2, iA03);
        } else {
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            Parcelable parcelable = parcel.readInt() == 0 ? null : (Parcelable) Bundle.CREATOR.createFromParcel(parcel);
            C2HN.A00(parcel);
            A03((Bundle) parcelable, strongBinder2, i4);
        }
        parcel2.writeNoException();
        C0DX.A09(-1834004981, iA032);
        return true;
    }

    public zzd() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
        C0DX.A09(-2092427052, C0DX.A03(-1315334273));
    }
}
