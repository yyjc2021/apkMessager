package com.facebook.wearable.applinks;

import android.os.Parcelable;
import com.oculus.applinks.LinkAddress;
import com.oculus.applinks.LinkAppLinkInfoResponse;
import java.util.Iterator;
import java.util.List;
import org.microg.safeparcel.AutoSafeParcelable;
import org.microg.safeparcel.SafeParcelable;
import p000X.AnonymousClass001;
import p000X.InterfaceC56206RyA;
import p000X.LB8;

/* loaded from: classes10.dex */
public class AppLinkLinkInfoResponse extends AutoSafeParcelable {
    public static final Parcelable.Creator CREATOR = new LB8(AppLinkLinkInfoResponse.class);

    @SafeParcelable.Field(subClass = AppLinkLinkAddress.class, value = 1)
    public List addressList;

    @SafeParcelable.Field(7)
    public byte[] buildFlavor;

    @SafeParcelable.Field(5)
    public byte[] deviceImageAssetURI;

    @SafeParcelable.Field(6)
    public byte[] deviceModelName;

    @SafeParcelable.Field(8)
    public byte[] deviceName;

    @SafeParcelable.Field(4)
    public byte[] deviceSerial;

    @SafeParcelable.Field(3)
    public byte[] firmwareVersion;

    @SafeParcelable.Field(9)
    public byte[] hardwareType;

    @SafeParcelable.Field(11)
    public byte[] loggingName;

    @SafeParcelable.Field(10)
    public byte[] macAddress;

    public AppLinkLinkInfoResponse(LinkAppLinkInfoResponse linkAppLinkInfoResponse) {
        InterfaceC56206RyA interfaceC56206RyA = linkAppLinkInfoResponse.addresses_;
        this.addressList = AnonymousClass001.A0t();
        Iterator<E> it = interfaceC56206RyA.iterator();
        while (it.hasNext()) {
            this.addressList.add(new AppLinkLinkAddress((LinkAddress) it.next()));
        }
        this.firmwareVersion = linkAppLinkInfoResponse.firmwareVersion_.A05();
        this.deviceSerial = linkAppLinkInfoResponse.deviceSerial_.A05();
        this.deviceImageAssetURI = linkAppLinkInfoResponse.deviceImageAssetURI_.A05();
        this.deviceModelName = linkAppLinkInfoResponse.deviceModelName_.A05();
        this.buildFlavor = linkAppLinkInfoResponse.buildFlavor_.A05();
        this.deviceName = linkAppLinkInfoResponse.deviceName_.A05();
        this.hardwareType = linkAppLinkInfoResponse.hardwareType_.A05();
        this.macAddress = linkAppLinkInfoResponse.macAddress_.A05();
        this.loggingName = linkAppLinkInfoResponse.loggingName_.A05();
    }

    public AppLinkLinkInfoResponse() {
    }
}
