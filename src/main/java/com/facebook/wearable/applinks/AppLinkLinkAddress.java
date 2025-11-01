package com.facebook.wearable.applinks;

import android.os.Parcelable;
import com.oculus.applinks.LinkAddress;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.EnumC52270Pjc;
import p000X.LB8;

/* loaded from: classes10.dex */
public class AppLinkLinkAddress extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(AppLinkLinkAddress.class);

    @SafeParcelable.Field(2)
    public String address;

    @SafeParcelable.Field(1)
    public int addressType;

    public AppLinkLinkAddress(LinkAddress linkAddress) {
        this.address = linkAddress.data_.A04();
        EnumC52270Pjc enumC52270PjcForNumber = EnumC52270Pjc.forNumber(linkAddress.addressType_);
        this.addressType = (enumC52270PjcForNumber == null ? EnumC52270Pjc.UNRECOGNIZED : enumC52270PjcForNumber).getNumber();
    }

    public AppLinkLinkAddress() {
    }
}
