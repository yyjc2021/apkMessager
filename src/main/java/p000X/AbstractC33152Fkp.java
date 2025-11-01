package p000X;

import com.facebook.messaging.model.messages.GenericAdminMessageExtensibleData;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.google.common.base.Preconditions;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fkp, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33152Fkp {
    public static GenericAdminMessageInfo A00(GenericAdminMessageExtensibleData genericAdminMessageExtensibleData, GenericAdminMessageInfo.AdProperties adProperties, FLW flw, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, int i, int i2, int i3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Preconditions.checkNotNull(str);
        GenericAdminMessageInfo genericAdminMessageInfo = new GenericAdminMessageInfo();
        genericAdminMessageInfo.A09 = str;
        genericAdminMessageInfo.A01 = i3;
        genericAdminMessageInfo.A0O = z5;
        genericAdminMessageInfo.A0D = str5;
        genericAdminMessageInfo.A0I = str10;
        genericAdminMessageInfo.A0E = str6;
        genericAdminMessageInfo.A0H = str9;
        genericAdminMessageInfo.A02 = i2;
        genericAdminMessageInfo.A0F = str7;
        genericAdminMessageInfo.A0G = str8;
        genericAdminMessageInfo.A0M = z3;
        genericAdminMessageInfo.A04 = adProperties;
        genericAdminMessageInfo.A0C = str4;
        genericAdminMessageInfo.A00 = i;
        genericAdminMessageInfo.A0K = z;
        genericAdminMessageInfo.A05 = flw;
        genericAdminMessageInfo.A0L = z2;
        genericAdminMessageInfo.A03 = genericAdminMessageExtensibleData;
        genericAdminMessageInfo.A0N = z4;
        genericAdminMessageInfo.A0J = str11;
        genericAdminMessageInfo.A08 = num3;
        genericAdminMessageInfo.A0A = str2;
        genericAdminMessageInfo.A06 = num;
        genericAdminMessageInfo.A07 = num2;
        genericAdminMessageInfo.A0B = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return genericAdminMessageInfo;
    }
}
