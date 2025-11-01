package p000X;

import android.os.Parcel;
import com.google.android.gms.auth.api.identity.AuthorizationRequest;
import com.google.android.gms.internal.p136authapi.zba;
import com.google.android.gms.internal.p136authapi.zby;

/* renamed from: X.O2c, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C49875O2c implements OVK {
    public /* synthetic */ AuthorizationRequest A00;
    public /* synthetic */ M89 A01;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zby zbyVar = new zby((AnonymousClass415) obj2);
        zba zbaVar = (zba) ((C4LL) obj).A04();
        AuthorizationRequest authorizationRequest = this.A00;
        C1ZW.A02(authorizationRequest);
        int iA03 = C0DX.A03(-1438996754);
        Parcel parcelA00 = zbaVar.A00();
        AbstractC44810L6p.A18(zbyVar, parcelA00);
        NNr.A02(parcelA00, authorizationRequest);
        zbaVar.A01(parcelA00, 1);
        C0DX.A09(1791798749, iA03);
    }
}
