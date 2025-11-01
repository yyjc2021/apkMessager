package p000X;

import com.facebook.smartcapture.flow.SelfieCaptureConfig;

/* loaded from: classes10.dex */
public abstract class Q7W {
    public static final boolean A00(SelfieCaptureConfig selfieCaptureConfig, C53398QFp c53398QFp) {
        C24750yX.A0G(c53398QFp, 1);
        Integer num = selfieCaptureConfig.A0O;
        if (num == null) {
            num = C0RG.A01;
        }
        if (selfieCaptureConfig.A08 != null) {
            num = C0RG.A00;
        }
        int iIntValue = num.intValue();
        return iIntValue != 2 && (iIntValue == 0 || !c53398QFp.A00.getBoolean("onboarding_has_seen", false));
    }
}
