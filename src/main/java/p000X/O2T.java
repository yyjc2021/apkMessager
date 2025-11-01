package p000X;

import android.os.Parcel;
import com.google.android.gms.internal.p136authapi.zba;
import com.google.android.gms.internal.p136authapi.zbam;

/* loaded from: classes9.dex */
public final /* synthetic */ class O2T implements OVK {
    public /* synthetic */ M8B A00;

    @Override // p000X.OVK
    public final void accept(Object obj, Object obj2) {
        M8B m8b = this.A00;
        zbam zbamVar = new zbam((AnonymousClass415) obj2);
        zba zbaVar = (zba) ((C4LL) obj).A04();
        String str = m8b.A00;
        int iA03 = C0DX.A03(1043548848);
        Parcel parcelA00 = zbaVar.A00();
        AbstractC44810L6p.A18(zbamVar, parcelA00);
        parcelA00.writeString(str);
        zbaVar.A01(parcelA00, 2);
        C0DX.A09(-885429955, iA03);
    }
}
