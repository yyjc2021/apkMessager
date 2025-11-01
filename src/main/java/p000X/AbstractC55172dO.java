package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import java.io.File;

/* renamed from: X.2dO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC55172dO {
    public static final String A00(File file) {
        String name = file.getName();
        C24750yX.A0C(name);
        if (name.endsWith(".apk")) {
            return "apk";
        }
        String name2 = file.getName();
        C24750yX.A0C(name2);
        return name2.endsWith(".zip") ? ServerW3CShippingAddressConstants.POSTAL_CODE : XplatRemoteAsset.UNKNOWN;
    }
}
