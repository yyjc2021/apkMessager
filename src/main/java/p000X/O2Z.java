package p000X;

import android.os.Parcel;
import com.google.android.gms.auth.api.identity.SavePasswordRequest;
import com.google.android.gms.internal.p136authapi.zba;
import com.google.android.gms.internal.p136authapi.zbae;

/* loaded from: classes9.dex */
public final /* synthetic */ class O2Z implements OVK {
    public /* synthetic */ SavePasswordRequest A00;
    public /* synthetic */ M88 A01;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zbae zbaeVar = new zbae((AnonymousClass415) obj2);
        zba zbaVar = (zba) ((C4LL) obj).A04();
        SavePasswordRequest savePasswordRequest = this.A00;
        C1ZW.A02(savePasswordRequest);
        int iA03 = C0DX.A03(1490981034);
        Parcel parcelA00 = zbaVar.A00();
        AbstractC44810L6p.A18(zbaeVar, parcelA00);
        NNr.A02(parcelA00, savePasswordRequest);
        zbaVar.A01(parcelA00, 2);
        C0DX.A09(759767476, iA03);
    }
}
