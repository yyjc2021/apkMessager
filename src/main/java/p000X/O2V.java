package p000X;

import com.google.android.gms.internal.location.zzde;
import com.google.android.gms.internal.location.zzv;
import com.google.android.gms.location.LocationSettingsRequest;

/* loaded from: classes9.dex */
public final /* synthetic */ class O2V implements OVK {
    public /* synthetic */ LocationSettingsRequest A00;

    @Override // p000X.OVK
    public final /* synthetic */ void accept(Object obj, Object obj2) {
        LocationSettingsRequest locationSettingsRequest = this.A00;
        C1ZW.A08(AnonymousClass001.A1S(locationSettingsRequest), "locationSettingsRequest can't be null");
        ((zzv) ((C4LL) obj).A04()).DNH(new zzde((AnonymousClass415) obj2), locationSettingsRequest);
    }
}
