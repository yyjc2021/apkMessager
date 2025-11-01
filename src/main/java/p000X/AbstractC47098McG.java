package p000X;

import android.net.Uri;
import com.facebook.businessextension.core.BusinessExtensionParameters;
import com.google.common.collect.ImmutableSet;
import java.util.Random;

/* renamed from: X.McG, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47098McG {
    public static final BusinessExtensionParameters A00() {
        C18170lm c18170lm = C18170lm.A00;
        Uri uri = Uri.EMPTY;
        boolean zA1Y = AbstractC22357AkI.A1Y(c18170lm);
        BusinessExtensionParameters businessExtensionParameters = new BusinessExtensionParameters();
        businessExtensionParameters.A00 = new Random().nextLong();
        businessExtensionParameters.A06 = zA1Y;
        businessExtensionParameters.A02 = ImmutableSet.A08(c18170lm);
        businessExtensionParameters.A04 = "";
        businessExtensionParameters.A05 = "";
        businessExtensionParameters.A03 = "";
        businessExtensionParameters.A01 = uri;
        return businessExtensionParameters;
    }
}
