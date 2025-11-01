package com.facebook.zero.carriersignal;

import com.facebook.common.json.AutoGenJsonDeserializer;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

@AutoGenJsonDeserializer
/* loaded from: classes4.dex */
public class CarrierSignalPingURL {

    @JsonProperty("key")
    public String key = null;

    @JsonProperty("url")
    public String url = null;

    @JsonProperty("cooldown")
    public Long cooldown = null;

    public CarrierSignalPingURL() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        CarrierSignalPingURL carrierSignalPingURL;
        String str;
        String str2;
        String str3;
        String str4;
        Long l;
        Long l2;
        return this == obj || (obj != null && getClass() == obj.getClass() && (((str = this.key) == (str2 = (carrierSignalPingURL = (CarrierSignalPingURL) obj).key) || (str != null && str.equals(str2))) && (((str3 = this.url) == (str4 = carrierSignalPingURL.url) || (str3 != null && str3.equals(str4))) && ((l = this.cooldown) == (l2 = carrierSignalPingURL.cooldown) || (l != null && l.equals(l2))))));
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.key, this.url, this.cooldown});
    }
}
