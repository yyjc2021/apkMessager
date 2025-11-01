package p000X;

import android.os.Parcel;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.internal.base.zaa;

/* loaded from: classes9.dex */
public final /* synthetic */ class O2R implements OVK {
    public /* synthetic */ TelemetryData A00;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        AnonymousClass415 anonymousClass415 = (AnonymousClass415) obj2;
        zaa zaaVar = (zaa) ((C4LL) obj).A04();
        TelemetryData telemetryData = this.A00;
        int iA03 = C0DX.A03(-1746547611);
        Parcel parcelA00 = zaaVar.A00();
        if (telemetryData == null) {
            parcelA00.writeInt(0);
        } else {
            parcelA00.writeInt(1);
            telemetryData.writeToParcel(parcelA00, 0);
        }
        zaaVar.A01(parcelA00);
        C0DX.A09(-759865617, iA03);
        anonymousClass415.A02(null);
    }
}
