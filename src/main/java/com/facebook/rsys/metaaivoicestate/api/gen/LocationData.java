package com.facebook.rsys.metaaivoicestate.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.InterfaceC881448s;
import p000X.S1J;

/* loaded from: classes11.dex */
public class LocationData {
    public static InterfaceC881448s CONVERTER = S1J.A00(55);
    public static long sMcfTypeId;
    public final String cityName;
    public final String countryName;
    public final String latitude;
    public final String locale;
    public final String longitude;
    public final String regionName;
    public final String serializedAddress;
    public final String userCountry;
    public final String userTimezone;

    public LocationData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.locale = str;
        this.userTimezone = str2;
        this.latitude = str3;
        this.longitude = str4;
        this.serializedAddress = str5;
        this.cityName = str6;
        this.countryName = str7;
        this.regionName = str8;
        this.userCountry = str9;
    }

    public static native LocationData createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof LocationData) {
                LocationData locationData = (LocationData) obj;
                String str = this.locale;
                String str2 = locationData.locale;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.userTimezone;
                    String str4 = locationData.userTimezone;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    String str5 = this.latitude;
                    String str6 = locationData.latitude;
                    if (str5 == null) {
                        if (str6 != null) {
                            return false;
                        }
                    } else if (str5.equals(str6)) {
                    }
                    String str7 = this.longitude;
                    String str8 = locationData.longitude;
                    if (str7 == null) {
                        if (str8 != null) {
                            return false;
                        }
                    } else if (str7.equals(str8)) {
                    }
                    String str9 = this.serializedAddress;
                    String str10 = locationData.serializedAddress;
                    if (str9 == null) {
                        if (str10 != null) {
                            return false;
                        }
                    } else if (str9.equals(str10)) {
                    }
                    String str11 = this.cityName;
                    String str12 = locationData.cityName;
                    if (str11 == null) {
                        if (str12 != null) {
                            return false;
                        }
                    } else if (str11.equals(str12)) {
                    }
                    String str13 = this.countryName;
                    String str14 = locationData.countryName;
                    if (str13 == null) {
                        if (str14 != null) {
                            return false;
                        }
                    } else if (str13.equals(str14)) {
                    }
                    String str15 = this.regionName;
                    String str16 = locationData.regionName;
                    if (str15 == null) {
                        if (str16 != null) {
                            return false;
                        }
                    } else if (str15.equals(str16)) {
                    }
                    String str17 = this.userCountry;
                    String str18 = locationData.userCountry;
                    if (str17 == null) {
                        if (str18 != null) {
                            return false;
                        }
                    } else if (str17.equals(str18)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((527 + C18P.A05(this.locale)) * 31) + C18P.A05(this.userTimezone)) * 31) + C18P.A05(this.latitude)) * 31) + C18P.A05(this.longitude)) * 31) + C18P.A05(this.serializedAddress)) * 31) + C18P.A05(this.cityName)) * 31) + C18P.A05(this.countryName)) * 31) + C18P.A05(this.regionName)) * 31) + AbstractC93734aB.A04(this.userCountry);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LocationData{locale=");
        sbA0k.append(this.locale);
        sbA0k.append(",userTimezone=");
        sbA0k.append(this.userTimezone);
        sbA0k.append(",latitude=");
        sbA0k.append(this.latitude);
        sbA0k.append(",longitude=");
        sbA0k.append(this.longitude);
        sbA0k.append(",serializedAddress=");
        sbA0k.append(this.serializedAddress);
        sbA0k.append(",cityName=");
        sbA0k.append(this.cityName);
        sbA0k.append(",countryName=");
        sbA0k.append(this.countryName);
        sbA0k.append(",regionName=");
        sbA0k.append(this.regionName);
        sbA0k.append(",userCountry=");
        return AbstractC165647oU.A0b(this.userCountry, sbA0k);
    }
}
