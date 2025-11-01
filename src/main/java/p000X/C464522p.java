package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;

/* renamed from: X.22p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C464522p {
    public static final String A00(Integer num) {
        if (num == null) {
            return "Background";
        }
        int iIntValue = num.intValue();
        return iIntValue != 0 ? iIntValue != 1 ? iIntValue == 2 ? "ForNonUiThread" : "Background" : ServerW3CShippingAddressConstants.DEFAULT : "DefaultIdle";
    }
}
