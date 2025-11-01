package com.facebook.messaging.internalprefs.burner;

import com.facebook.messaging.internalprefs.MessengerInternalBasePreferenceActivity;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import p000X.AbstractC22354AkF;
import p000X.C0RG;
import p000X.C273418w;

/* loaded from: classes9.dex */
public abstract class MessengerInternalBurnerActivity extends MessengerInternalBasePreferenceActivity {
    public Integer A03;
    public String A04;
    public String A05;
    public final String[] A08;
    public final C273418w A07 = AbstractC22354AkF.A0C();
    public int A01 = 10;
    public int A02 = 1;
    public boolean A06 = true;
    public int A00 = 1;

    public MessengerInternalBurnerActivity() {
        Integer num = C0RG.A00;
        this.A03 = num;
        this.A05 = ConstantsKt.CAMERA_ID_FRONT;
        this.A04 = "114314139163194";
        this.A08 = new String[]{A09(num), A09(C0RG.A0C), A09(C0RG.A0N), A09(C0RG.A0Y), A09(C0RG.A0j), A09(C0RG.A01), A09(C0RG.A0u)};
    }

    public static String A09(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "TEXT";
            case 1:
                return "GIF";
            case 2:
                return "IMAGE";
            case 3:
                return "VIDEO";
            case 4:
                return "FILE";
            case 5:
                return "STICKER";
            default:
                return "XMA";
        }
    }
}
