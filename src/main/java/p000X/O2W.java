package p000X;

import android.os.Parcel;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import com.google.android.gms.common.moduleinstall.internal.zat;
import com.google.android.gms.internal.base.zaa;

/* loaded from: classes9.dex */
public final /* synthetic */ class O2W implements OVK {
    public /* synthetic */ ApiFeatureRequest A00;
    public /* synthetic */ M87 A01;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        zat zatVar = new zat((AnonymousClass415) obj2);
        zaa zaaVar = (zaa) ((C4LL) obj).A04();
        ApiFeatureRequest apiFeatureRequest = this.A00;
        int iA03 = C0DX.A03(1202200115);
        Parcel parcelA00 = zaaVar.A00();
        AbstractC44810L6p.A18(zatVar, parcelA00);
        if (apiFeatureRequest == null) {
            parcelA00.writeInt(0);
        } else {
            parcelA00.writeInt(1);
            apiFeatureRequest.writeToParcel(parcelA00, 0);
        }
        parcelA00.writeStrongBinder(null);
        zaaVar.A02(parcelA00, 2);
        C0DX.A09(-345240275, iA03);
    }
}
