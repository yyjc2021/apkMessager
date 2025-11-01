package p000X;

import android.text.TextUtils;
import com.facebook.payments.auth.dynamicdescriptor.params.DynamicDescriptorParams;

/* renamed from: X.Mfo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47301Mfo {
    public static DynamicDescriptorParams A00(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str12) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str) || TextUtils.isEmpty(str8) || TextUtils.isEmpty(str11) || TextUtils.isEmpty(str11) || TextUtils.isEmpty("actorId") || TextUtils.isEmpty(str7) || TextUtils.isEmpty(str14) || TextUtils.isEmpty(str13) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str10) || TextUtils.isEmpty(str9)) {
            return null;
        }
        DynamicDescriptorParams dynamicDescriptorParams = new DynamicDescriptorParams();
        dynamicDescriptorParams.A03 = str3;
        dynamicDescriptorParams.A04 = str4;
        dynamicDescriptorParams.A06 = str6;
        dynamicDescriptorParams.A0C = str12;
        dynamicDescriptorParams.A05 = str5;
        dynamicDescriptorParams.A01 = str;
        dynamicDescriptorParams.A08 = str8;
        dynamicDescriptorParams.A0B = str11;
        dynamicDescriptorParams.A00 = "actorId";
        dynamicDescriptorParams.A07 = str7;
        dynamicDescriptorParams.A0E = str14;
        dynamicDescriptorParams.A0D = str13;
        dynamicDescriptorParams.A02 = str2;
        dynamicDescriptorParams.A0A = str10;
        dynamicDescriptorParams.A09 = str9;
        return dynamicDescriptorParams;
    }
}
