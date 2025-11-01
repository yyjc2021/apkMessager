package com.facebook.smartcapture.resources.stringoverride.bloks;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.smartcapture.resources.stringoverride.StringOverrideFactory;
import java.util.Map;
import p000X.C24750yX;
import p000X.C48758NRq;
import p000X.InterfaceC44338Kuz;
import p000X.O07;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class BloksStringOverrideFactory implements Parcelable, StringOverrideFactory {
    public static final C48758NRq CREATOR = new C48758NRq();
    public Map A00;

    @Override // com.facebook.smartcapture.resources.stringoverride.StringOverrideFactory
    public InterfaceC44338Kuz AJ0() {
        Map map = this.A00;
        C24750yX.A0G(map, 1);
        O07 o07 = new O07();
        o07.A00 = map;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return o07;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        parcel.writeMap(this.A00);
    }
}
