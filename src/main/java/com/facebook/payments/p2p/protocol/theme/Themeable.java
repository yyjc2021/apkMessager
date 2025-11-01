package com.facebook.payments.p2p.protocol.theme;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C48759NRt;
import p000X.NQ3;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Themeable implements Parcelable {
    public static final Parcelable.Creator CREATOR = C48759NRt.A00(62);
    public List A01 = AnonymousClass001.A0t();
    public List A00 = AnonymousClass001.A0t();

    public Themeable() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        NQ3.A0A(parcel, this.A01);
        NQ3.A0A(parcel, this.A00);
    }
}
