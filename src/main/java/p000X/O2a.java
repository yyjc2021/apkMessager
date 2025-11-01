package p000X;

import android.os.Parcel;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import com.google.android.gms.internal.p136authapi.zba;
import com.google.android.gms.internal.p136authapi.zbal;

/* loaded from: classes9.dex */
public final /* synthetic */ class O2a implements OVK {
    public /* synthetic */ BeginSignInRequest A00;
    public /* synthetic */ M8B A01;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zbal zbalVar = new zbal((AnonymousClass415) obj2);
        zba zbaVar = (zba) ((C4LL) obj).A04();
        BeginSignInRequest beginSignInRequest = this.A00;
        C1ZW.A02(beginSignInRequest);
        int iA03 = C0DX.A03(618772323);
        Parcel parcelA00 = zbaVar.A00();
        AbstractC44810L6p.A18(zbalVar, parcelA00);
        NNr.A02(parcelA00, beginSignInRequest);
        zbaVar.A01(parcelA00, 1);
        C0DX.A09(-508609620, iA03);
    }
}
