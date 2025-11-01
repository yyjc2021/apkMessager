package p000X;

import android.os.Parcel;
import com.google.android.gms.auth.api.identity.GetSignInIntentRequest;
import com.google.android.gms.internal.p136authapi.zba;
import com.google.android.gms.internal.p136authapi.zban;

/* renamed from: X.O2b, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final /* synthetic */ class C49874O2b implements OVK {
    public /* synthetic */ GetSignInIntentRequest A00;
    public /* synthetic */ M8B A01;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zban zbanVar = new zban((AnonymousClass415) obj2);
        zba zbaVar = (zba) ((C4LL) obj).A04();
        GetSignInIntentRequest getSignInIntentRequest = this.A00;
        C1ZW.A02(getSignInIntentRequest);
        int iA03 = C0DX.A03(-1541200457);
        Parcel parcelA00 = zbaVar.A00();
        AbstractC44810L6p.A18(zbanVar, parcelA00);
        NNr.A02(parcelA00, getSignInIntentRequest);
        zbaVar.A01(parcelA00, 3);
        C0DX.A09(1331878361, iA03);
    }
}
