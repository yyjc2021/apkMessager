package com.facebook.privacy.zone.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import kotlin.Deprecated;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C4M6;

/* loaded from: classes3.dex */
public final class ZonedValue implements Parcelable {
    public static final Parcelable.Creator CREATOR = new C4M6(22);
    public final ZonePolicy A00;
    public final Object A01;
    public final String A02;

    public ZonedValue(ZonePolicy zonePolicy, Object obj, String str) {
        C24750yX.A0G(zonePolicy, 2);
        C24750yX.A0G(str, 3);
        this.A01 = obj;
        this.A00 = zonePolicy;
        this.A02 = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C24750yX.A0G(parcel, 0);
        Object obj = this.A01;
        parcel.writeString(obj == null ? "NULL" : AnonymousClass001.A0Y(obj));
        parcel.writeValue(obj);
        parcel.writeParcelable(this.A00, i);
        parcel.writeString(this.A02);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @NeverInline
    @Deprecated(message = "Please use the constructor with Annotation Site ID")
    public ZonedValue(ZonePolicy zonePolicy, Object obj) {
        this(zonePolicy, obj, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
        C24750yX.A0G(zonePolicy, 2);
    }
}
