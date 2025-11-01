package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QlV {
    public static final P1A A00(P1N p1n, String str, String str2, long j) {
        String str3;
        Integer num;
        C24750yX.A0G(p1n, 0);
        String strA04 = A04((Integer) p1n.A03);
        String strA01 = A01((Integer) p1n.A00);
        String strA03 = A03((Integer) p1n.A02);
        String strA02 = A02((Integer) p1n.A01);
        C51760P0w c51760P0w = (C51760P0w) p1n.A04;
        if (c51760P0w != null && (num = c51760P0w.A03) != null) {
            switch (num.intValue()) {
                case 1:
                    str3 = "FLUSH_APPEND";
                    break;
                case 2:
                    str3 = "DURATION_BASED";
                    break;
                default:
                    str3 = "APPEND";
                    break;
            }
        } else {
            str3 = null;
        }
        String strName = ((EnumC52199Pfh) p1n.A05).name();
        P1A p1a = new P1A();
        p1a.A05 = strA04;
        p1a.A02 = strA01;
        p1a.A04 = strA03;
        p1a.A03 = strA02;
        p1a.A06 = str3;
        p1a.A07 = strName;
        p1a.A08 = str;
        p1a.A00 = j;
        p1a.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return p1a;
    }

    public static final String A01(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                return "unspecified";
            }
            if (iIntValue == 1) {
                return "anticipation";
            }
            if (iIntValue == 2) {
                return "care";
            }
            if (iIntValue == 3) {
                return "confused";
            }
            if (iIntValue == 4) {
                return "laugh";
            }
            if (iIntValue == 5) {
                return "like";
            }
            if (iIntValue == 6) {
                return "look_up";
            }
            if (iIntValue == 7) {
                return "lookat_keyboard";
            }
            if (iIntValue == 8) {
                return "love";
            }
            if (iIntValue == 9) {
                return "neutral";
            }
            if (iIntValue == 10) {
                return "pensive";
            }
            if (iIntValue == 11) {
                return "puffing";
            }
            if (iIntValue == 12) {
                return "raise_eyebrows";
            }
            if (iIntValue == 13) {
                return "sad";
            }
            if (iIntValue == 14) {
                return "subtle_smile";
            }
            if (iIntValue == 15) {
                return "surprise";
            }
            if (iIntValue == 16) {
                return "upset";
            }
            if (iIntValue == 17) {
                return "waiting";
            }
            if (iIntValue == 18) {
                return "waiting_nod";
            }
        }
        return AnonymousClass001.A0Z(num, "botAction_", AnonymousClass001.A0k());
    }

    public static final String A02(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                return "unspecified";
            }
            if (iIntValue == 1) {
                return "high";
            }
            if (iIntValue == 2) {
                return SmartCaptureQpl.ANNOTATION_KEY_MEDIUM;
            }
            if (iIntValue == 3) {
                return "weak";
            }
        }
        return AnonymousClass001.A0Z(num, "intensity_", AnonymousClass001.A0k());
    }

    public static final String A03(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                return "unspecified";
            }
            if (iIntValue == 1) {
                return "affirmative";
            }
            if (iIntValue == 2) {
                return "angry";
            }
            if (iIntValue == 3) {
                return "annoyed";
            }
            if (iIntValue == 4) {
                return "bored";
            }
            if (iIntValue == 5) {
                return "confused";
            }
            if (iIntValue == 6) {
                return "content";
            }
            if (iIntValue == 7) {
                return "disagreeing";
            }
            if (iIntValue == 8) {
                return "disbelief";
            }
            if (iIntValue == 9) {
                return "disgusted";
            }
            if (iIntValue == 10) {
                return "empathic";
            }
            if (iIntValue == 11) {
                return "enthusiastic";
            }
            if (iIntValue == 12) {
                return "expectant";
            }
            if (iIntValue == 13) {
                return "fearful";
            }
            if (iIntValue == 14) {
                return "funny";
            }
            if (iIntValue == 15) {
                return "happy";
            }
            if (iIntValue == 16) {
                return "humored";
            }
            if (iIntValue == 17) {
                return "impatient";
            }
            if (iIntValue == 18) {
                return "interested";
            }
            if (iIntValue == 19) {
                return "irony";
            }
            if (iIntValue == 20) {
                return "neutral";
            }
            if (iIntValue == 21) {
                return "polite";
            }
            if (iIntValue == 22) {
                return "sad";
            }
            if (iIntValue == 23) {
                return "surprised";
            }
            if (iIntValue == 24) {
                return "sympathetic";
            }
            if (iIntValue == 25) {
                return "thinking";
            }
            if (iIntValue == 26) {
                return "tired";
            }
            if (iIntValue == 27) {
                return "upset";
            }
            if (iIntValue == 28) {
                return "wondering";
            }
        }
        return AnonymousClass001.A0Z(num, "sentiment_", AnonymousClass001.A0k());
    }

    public static final String A04(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                return XplatRemoteAsset.UNKNOWN;
            }
            if (iIntValue == 1) {
                return "ambient";
            }
            if (iIntValue == 2) {
                return "engaged";
            }
            if (iIntValue == 3) {
                return "responding";
            }
            if (iIntValue == 4) {
                return "thinking";
            }
        }
        return AnonymousClass001.A0Z(num, "state_", AnonymousClass001.A0k());
    }
}
